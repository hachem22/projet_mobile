package com.healthfitness.tracker.ui.goals;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.healthfitness.tracker.R;
import com.healthfitness.tracker.database.entity.Goal;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class GoalAdapter extends RecyclerView.Adapter<GoalAdapter.GoalViewHolder> {

    private List<Goal> goals = new ArrayList<>();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    @NonNull
    @Override
    public GoalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        android.view.View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_goal, parent, false);
        return new GoalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GoalViewHolder holder, int position) {
        Goal goal = goals.get(position);
        holder.tvGoalTitle.setText(goal.getTitle());
        holder.tvGoalDescription.setText(goal.getDescription());
        holder.tvProgress.setText(String.format(Locale.getDefault(), "%.1f / %.1f %s",
                goal.getCurrentValue(), goal.getTargetValue(), goal.getUnit()));
        holder.tvDeadline.setText(String.format("Deadline: %s", dateFormat.format(new Date(goal.getDeadline()))));
        holder.progressBar.setProgress(goal.getProgressPercentage());
        holder.tvPercentage.setText(String.format(Locale.getDefault(), "%d%%", goal.getProgressPercentage()));
    }

    @Override
    public int getItemCount() {
        return goals.size();
    }

    public void setGoals(List<Goal> goals) {
        this.goals = goals;
        notifyDataSetChanged();
    }

    static class GoalViewHolder extends RecyclerView.ViewHolder {
        TextView tvGoalTitle, tvGoalDescription, tvProgress, tvDeadline, tvPercentage;
        ProgressBar progressBar;

        public GoalViewHolder(@NonNull android.view.View itemView) {
            super(itemView);
            tvGoalTitle = itemView.findViewById(R.id.tvGoalTitle);
            tvGoalDescription = itemView.findViewById(R.id.tvGoalDescription);
            tvProgress = itemView.findViewById(R.id.tvProgress);
            tvDeadline = itemView.findViewById(R.id.tvDeadline);
            tvPercentage = itemView.findViewById(R.id.tvPercentage);
            progressBar = itemView.findViewById(R.id.progressBar);
        }
    }
}
