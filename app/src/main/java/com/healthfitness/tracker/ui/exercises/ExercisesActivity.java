package com.healthfitness.tracker.ui.exercises;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.healthfitness.tracker.R;

public class ExercisesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercises);

        findViewById(R.id.cardMuscular).setOnClickListener(v -> {
            Intent intent = new Intent(this, ExerciseListActivity.class);
            intent.putExtra("category", "Musculation");
            startActivity(intent);
        });
        
        findViewById(R.id.cardCardio).setOnClickListener(v -> {
            Intent intent = new Intent(this, ExerciseListActivity.class);
            intent.putExtra("category", "Cardio");
            startActivity(intent);
        });
        
        findViewById(R.id.cardPhysical).setOnClickListener(v -> {
            Intent intent = new Intent(this, ExerciseListActivity.class);
            intent.putExtra("category", "Condition Physique");
            startActivity(intent);
        });
    }
}
