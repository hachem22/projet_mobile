package com.healthfitness.tracker.ui.exercises;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import com.healthfitness.tracker.R;

public class ExerciseDetailActivity extends AppCompatActivity {

    private VideoView videoView;
    private ProgressBar progressBar;
    private ImageView btnPlay;
    private String videoUrl = "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4"; // Sample URL

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_detail);

        videoView = findViewById(R.id.videoView);
        progressBar = findViewById(R.id.videoProgressBar);
        btnPlay = findViewById(R.id.btnPlayVideo);
        TextView tvName = findViewById(R.id.tvExerciseName);
        TextView tvInstructions = findViewById(R.id.tvInstructions);

        String name = getIntent().getStringExtra("exercise_name");
        String instructions = getIntent().getStringExtra("instructions");
        String url = getIntent().getStringExtra("video_url");
        
        tvName.setText(name != null ? name : "Exercice");
        tvInstructions.setText(instructions != null ? instructions : "Aucune instruction disponible.");

        // Dynamic video setup
        if (url != null && !url.isEmpty()) {
            Uri uri = Uri.parse(url);
            videoView.setVideoURI(uri);
        } else {
            Uri uri = Uri.parse(videoUrl); // Fallback to sample
            videoView.setVideoURI(uri);
        }

        btnPlay.setOnClickListener(v -> {
            btnPlay.setVisibility(View.GONE);
            videoView.start();
        });

        videoView.setOnCompletionListener(mp -> btnPlay.setVisibility(View.VISIBLE));
        
        findViewById(R.id.btnFinish).setOnClickListener(v -> finish());
    }
}
