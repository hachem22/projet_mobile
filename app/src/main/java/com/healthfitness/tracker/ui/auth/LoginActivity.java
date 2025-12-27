package com.healthfitness.tracker.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.healthfitness.tracker.MainActivity;
import com.healthfitness.tracker.R;
import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.entity.User;
import com.healthfitness.tracker.utils.SessionManager;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {
    
    private TextInputEditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvRegister;
    private SessionManager sessionManager;
    private AppDatabase database;
    private ExecutorService executorService;
    private GoogleSignInClient mGoogleSignInClient;
    private static final int RC_SIGN_IN = 9001;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        
        sessionManager = new SessionManager(this);
        // Initialize later to avoid crash on onCreate
        // database = AppDatabase.getInstance(this);
        executorService = Executors.newSingleThreadExecutor();
        
        // Check if already logged in
        if (sessionManager.isLoggedIn()) {
            navigateToMain();
            return;
        }
        
        initViews();
        setupListeners();
        
        // Safe database initialization
        try {
            database = AppDatabase.getInstance(this);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erreur de base de données", Toast.LENGTH_LONG).show();
        }

        // Configure Google Sign-In
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);
    }
    
    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
    }
    
    private void setupListeners() {
        btnLogin.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                attemptLogin();
            }
        });
        
        tvRegister.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });

        findViewById(R.id.tvForgotPassword).setOnClickListener(v -> 
            startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class)));

        findViewById(R.id.btnGoogleLogin).setOnClickListener(v -> {
            Intent signInIntent = mGoogleSignInClient.getSignInIntent();
            startActivityForResult(signInIntent, RC_SIGN_IN);
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == RC_SIGN_IN) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            handleSignInResult(task);
        }
    }

    private void handleSignInResult(Task<GoogleSignInAccount> completedTask) {
        try {
            GoogleSignInAccount account = completedTask.getResult(ApiException.class);
            if (account != null) {
                String email = account.getEmail();
                String displayName = account.getDisplayName();
                String id = account.getId();
                
                sessionManager.createLoginSession(id != null ? id.hashCode() : 999, 
                    displayName != null ? displayName : "Utilisateur Google", 
                    email != null ? email : "");
                
                Toast.makeText(this, "Bienvenue " + displayName, Toast.LENGTH_SHORT).show();
                navigateToMain();
            }
        } catch (ApiException e) {
            int code = e.getStatusCode();
            android.util.Log.e("LoginActivity", "signInResult:failed code=" + code);
            String message = "Erreur Google (" + code + ")";
            if (code == 10) {
                message = "Erreur 10 : SHA-1 non enregistré dans Google Console.";
            } else if (code == 12500) {
                message = "Erreur 12500 : Google Play Services non à jour.";
            }
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        }
    }
    
    private void attemptLogin() {
        final String email = etEmail.getText().toString().trim();
        final String password = etPassword.getText().toString().trim();
        
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email requis");
            etEmail.requestFocus();
            return;
        }
        
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Mot de passe requis");
            etPassword.requestFocus();
            return;
        }
        
        btnLogin.setEnabled(false);
        btnLogin.setText("Connexion...");
        
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                final User user = database.userDao().login(email, password);
                
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.JELLY_BEAN_MR1 && isDestroyed())) return;
                        
                        btnLogin.setEnabled(true);
                        btnLogin.setText(R.string.login);
                        
                        if (user != null) {
                            sessionManager.createLoginSession(user.getId(), user.getName(), user.getEmail());
                            Toast.makeText(LoginActivity.this, "Bienvenue " + user.getName(), Toast.LENGTH_SHORT).show();
                            navigateToMain();
                        } else {
                            Toast.makeText(LoginActivity.this, "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });
    }
    
    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdown();
        }
    }
}
