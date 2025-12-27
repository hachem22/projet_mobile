package com.healthfitness.tracker.ui.activities;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.healthfitness.tracker.R;
import com.healthfitness.tracker.database.entity.Activity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ActivityAdapter extends RecyclerView.Adapter<ActivityAdapter.ActivityViewHolder> {

    private List<Activity> activities = new ArrayList<>();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    @NonNull
    @Override
    public ActivityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        android.view.View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_activity, parent, false);
        return new ActivityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActivityViewHolder holder, int position) {
        Activity activity = activities.get(position);
        holder.tvActivityType.setText(activity.getActivityType());
        holder.tvDuration.setText(String.format(Locale.getDefault(), "%d min", activity.getDuration()));
        holder.tvDistance.setText(String.format(Locale.getDefault(), "%.1f km", activity.getDistance()));
        holder.tvCalories.setText(String.format(Locale.getDefault(), "%.0f cal", activity.getCaloriesBurned()));
        holder.tvDate.setText(dateFormat.format(new Date(activity.getTimestamp())));
    }

    @Override
    public int getItemCount() {
        return activities.size();
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
        notifyDataSetChanged();
    }

    static class ActivityViewHolder extends RecyclerView.ViewHolder {
        TextView tvActivityType, tvDuration, tvDistance, tvCalories, tvDate;

        public ActivityViewHolder(@NonNull android.view.View itemView) {
            super(itemView);
            tvActivityType = itemView.findViewById(R.id.tvActivityType);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvDistance = itemView.findViewById(R.id.tvDistance);
            tvCalories = itemView.findViewById(R.id.tvCalories);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
