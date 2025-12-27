package com.healthfitness.tracker.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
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

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegisterActivity extends AppCompatActivity {
    
    private TextInputEditText etName, etEmail, etPassword, etConfirmPassword;
    private Button btnRegister;
    private TextView tvLogin;
    private SessionManager sessionManager;
    private AppDatabase database;
    private ExecutorService executorService;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        
        sessionManager = new SessionManager(this);
        database = AppDatabase.getInstance(this);
        executorService = Executors.newSingleThreadExecutor();
        
        initViews();
        setupListeners();
    }
    
    private void initViews() {
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);
    }
    
    private void setupListeners() {
        btnRegister.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                attemptRegister();
            }
        });
        
        tvLogin.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });
    }
    
    private void attemptRegister() {
        final String name = etName.getText().toString().trim();
        final String email = etEmail.getText().toString().trim();
        final String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();
        
        if (TextUtils.isEmpty(name)) {
            etName.setError("Nom requis");
            etName.requestFocus();
            return;
        }
        
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email requis");
            etEmail.requestFocus();
            return;
        }
        
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email invalide");
            etEmail.requestFocus();
            return;
        }
        
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Mot de passe requis");
            etPassword.requestFocus();
            return;
        }
        
        if (password.length() < 6) {
            etPassword.setError("Le mot de passe doit contenir au moins 6 caractères");
            etPassword.requestFocus();
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Les mots de passe ne correspondent pas");
            etConfirmPassword.requestFocus();
            return;
        }
        
        btnRegister.setEnabled(false);
        btnRegister.setText("Inscription...");
        
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                final int emailExists = database.userDao().checkEmailExists(email);
                
                if (emailExists > 0) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            btnRegister.setEnabled(true);
                            btnRegister.setText(R.string.register);
                            Toast.makeText(RegisterActivity.this, "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show();
                        }
                    });
                    return;
                }
                
                final User newUser = new User(name, email, password);
                final long userId = database.userDao().insert(newUser);
                newUser.setId((int) userId);
                
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        btnRegister.setEnabled(true);
                        btnRegister.setText(R.string.register);
                        
                        if (userId > 0) {
                            sessionManager.createLoginSession((int) userId, name, email);
                            Toast.makeText(RegisterActivity.this, "Inscription réussie! Bienvenue " + name, Toast.LENGTH_SHORT).show();
                            navigateToMain();
                        } else {
                            Toast.makeText(RegisterActivity.this, "Erreur lors de l'inscription", Toast.LENGTH_SHORT).show();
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
