package com.healthfitness.tracker.ui.exercises;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.healthfitness.tracker.R;
import java.util.ArrayList;
import java.util.List;

public class ExerciseListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_list);

        String category = getIntent().getStringExtra("category");
        TextView tvTitle = findViewById(R.id.tvCategoryTitle);
        tvTitle.setText(category);

        RecyclerView rv = findViewById(R.id.rvExercises);
        List<ExerciseModel> exercises = getExercisesForCategory(category);
        rv.setAdapter(new ExerciseAdapter(exercises));
    }

    private List<ExerciseModel> getExercisesForCategory(String category) {
        List<ExerciseModel> list = new ArrayList<>();
        if ("Musculation".equals(category)) {
            list.add(new ExerciseModel("Pectoraux (Pompes)", "3 séries de 15 répétitions", "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4", R.drawable.ic_activities));
            list.add(new ExerciseModel("Biceps (Curl)", "3 séries de 12 répétitions", "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4", R.drawable.ic_activities));
        } else if ("Cardio".equals(category)) {
            list.add(new ExerciseModel("Course Rapide", "20 minutes d'intensité", "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4", R.drawable.ic_community));
        }
        return list;
    }

    class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ViewHolder> {
        private List<ExerciseModel> list;
        ExerciseAdapter(List<ExerciseModel> list) { this.list = list; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exercise, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ExerciseModel m = list.get(position);
            holder.tvName.setText(m.getName());
            holder.tvDesc.setText(m.getInstructions());
            holder.img.setImageResource(m.getIconResId());
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(ExerciseListActivity.this, ExerciseDetailActivity.class);
                intent.putExtra("exercise_name", m.getName());
                intent.putExtra("video_url", m.getVideoUrl());
                intent.putExtra("instructions", m.getInstructions());
                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return list.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvDesc;
            ImageView img;
            ViewHolder(View v) {
                super(v);
                tvName = v.findViewById(R.id.tvExerciseName);
                tvDesc = v.findViewById(R.id.tvExerciseInstructions);
                img = v.findViewById(R.id.imgExerciseIcon);
            }
        }
    }
}
