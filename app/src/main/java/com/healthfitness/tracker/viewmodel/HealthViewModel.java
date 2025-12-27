package com.healthfitness.tracker.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.entity.HealthMetric;
import com.healthfitness.tracker.repository.HealthRepository;

import java.util.List;

public class HealthViewModel extends AndroidViewModel {

    private HealthRepository repository;
    private LiveData<List<HealthMetric>> allHealthMetrics;

    public HealthViewModel(@NonNull Application application) {
        super(application);
        repository = new HealthRepository(application);
        allHealthMetrics = repository.getAllHealthMetrics();
    }

    public void insert(HealthMetric healthMetric) {
        repository.insert(healthMetric);
    }

    public void update(HealthMetric healthMetric) {
        repository.update(healthMetric);
    }

    public void delete(HealthMetric healthMetric) {
        repository.delete(healthMetric);
    }

    public LiveData<List<HealthMetric>> getAllHealthMetrics() {
        return allHealthMetrics;
    }

    public LiveData<List<HealthMetric>> getHealthMetricsInRange(long startTime, long endTime) {
        return repository.getHealthMetricsInRange(startTime, endTime);
    }

    public LiveData<HealthMetric> getLatestHealthMetric() {
        return repository.getLatestHealthMetric();
    }
}
