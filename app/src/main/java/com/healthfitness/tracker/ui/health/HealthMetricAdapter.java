package com.healthfitness.tracker.ui.health;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.healthfitness.tracker.R;
import com.healthfitness.tracker.database.entity.HealthMetric;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HealthMetricAdapter extends RecyclerView.Adapter<HealthMetricAdapter.HealthMetricViewHolder> {

    private List<HealthMetric> healthMetrics = new ArrayList<>();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    @NonNull
    @Override
    public HealthMetricViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        android.view.View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_health_metric, parent, false);
        return new HealthMetricViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HealthMetricViewHolder holder, int position) {
        HealthMetric metric = healthMetrics.get(position);
        holder.tvWeight.setText(String.format(Locale.getDefault(), "%.1f kg", metric.getWeight()));
        holder.tvBMI.setText(String.format(Locale.getDefault(), "BMI: %.1f", metric.getBmi()));
        holder.tvBP.setText(String.format("BP: %s", metric.getBloodPressure()));
        holder.tvHR.setText(String.format(Locale.getDefault(), "HR: %d bpm", metric.getHeartRate()));
        holder.tvDate.setText(dateFormat.format(new Date(metric.getTimestamp())));
    }

    @Override
    public int getItemCount() {
        return healthMetrics.size();
    }

    public void setHealthMetrics(List<HealthMetric> healthMetrics) {
        this.healthMetrics = healthMetrics;
        notifyDataSetChanged();
    }

    static class HealthMetricViewHolder extends RecyclerView.ViewHolder {
        TextView tvWeight, tvBMI, tvBP, tvHR, tvDate;

        public HealthMetricViewHolder(@NonNull android.view.View itemView) {
            super(itemView);
            tvWeight = itemView.findViewById(R.id.tvWeight);
            tvBMI = itemView.findViewById(R.id.tvBMI);
            tvBP = itemView.findViewById(R.id.tvBP);
            tvHR = itemView.findViewById(R.id.tvHR);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
