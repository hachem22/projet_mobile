package com.healthfitness.tracker.ui.health;

import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.healthfitness.tracker.R;

import java.util.Random;

public class HeartRateActivity extends AppCompatActivity {

    private TextView tvBPM, tvStatus;
    private ImageView imgPulse;
    private Button btnStart;
    private boolean isMeasuring = false;
    private final Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_heart_rate);

        tvBPM = findViewById(R.id.tvBPM);
        tvStatus = findViewById(R.id.tvStatus);
        imgPulse = findViewById(R.id.imgPulse);
        btnStart = findViewById(R.id.btnStartMeasure);

        btnStart.setOnClickListener(v -> {
            if (!isMeasuring) {
                startMeasurement();
            } else {
                stopMeasurement();
            }
        });
    }

    private void startMeasurement() {
        isMeasuring = true;
        btnStart.setText("Arrêter");
        tvStatus.setText("Mesure en cours...");
        
        // Pulse animation
        AlphaAnimation anim = new AlphaAnimation(1.0f, 0.3f);
        anim.setDuration(600);
        anim.setRepeatCount(Animation.INFINITE);
        anim.setRepeatMode(Animation.REVERSE);
        imgPulse.startAnimation(anim);
        
        simulateMeasurement();
    }

    private void simulateMeasurement() {
        if (!isMeasuring) return;
        
        handler.postDelayed(() -> {
            if (!isMeasuring) return;
            Random r = new Random();
            int bpm = 65 + r.nextInt(15);
            tvBPM.setText(String.valueOf(bpm));
            simulateMeasurement();
        }, 1200);
    }

    private void stopMeasurement() {
        isMeasuring = false;
        btnStart.setText("Recommencer");
        tvStatus.setText("Mesure terminée");
        imgPulse.clearAnimation();
        handler.removeCallbacksAndMessages(null);
    }
}
