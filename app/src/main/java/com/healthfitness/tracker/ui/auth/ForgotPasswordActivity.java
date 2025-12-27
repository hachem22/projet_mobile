package com.healthfitness.tracker.ui.auth;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.healthfitness.tracker.R;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        TextInputEditText etEmail = findViewById(R.id.etEmail);
        Button btnReset = findViewById(R.id.btnReset);
        com.healthfitness.tracker.database.AppDatabase db = com.healthfitness.tracker.database.AppDatabase.getInstance(this);

        btnReset.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            if (TextUtils.isEmpty(email)) {
                etEmail.setError("Email requis");
                return;
            }
            
            new Thread(() -> {
                final com.healthfitness.tracker.database.entity.User user = db.userDao().getUserByEmail(email);
                runOnUiThread(() -> {
                    if (user != null) {
                        String newPass = "HF" + (int)(Math.random() * 9000 + 1000); // Random temp pass
                        
                        // Send via Intent
                        Intent intent = new Intent(Intent.ACTION_SENDTO);
                        intent.setData(Uri.parse("mailto:" + email));
                        intent.putExtra(Intent.EXTRA_SUBJECT, "Réinitialisation de votre mot de passe HealthTracker");
                        intent.putExtra(Intent.EXTRA_TEXT, "Bonjour " + user.getName() + ",\n\n" +
                                "Votre nouveau mot de passe temporaire est : " + newPass + "\n\n" +
                                "Veuillez vous connecter et le changer rapidement.");
                        
                        try {
                            startActivity(Intent.createChooser(intent, "Envoyer le nouveau mot de passe..."));
                            Toast.makeText(this, "Ouverture de votre boîte mail...", Toast.LENGTH_SHORT).show();
                            finish();
                        } catch (android.content.ActivityNotFoundException ex) {
                            Toast.makeText(this, "Aucune application mail trouvée.", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        etEmail.setError("Cet email n'existe pas dans notre base");
                    }
                });
            }).start();
        });
    }
}
