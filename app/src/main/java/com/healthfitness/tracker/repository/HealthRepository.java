package com.healthfitness.tracker.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.dao.HealthMetricDao;
import com.healthfitness.tracker.database.entity.HealthMetric;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HealthRepository {

    private HealthMetricDao healthMetricDao;
    private LiveData<List<HealthMetric>> allHealthMetrics;
    private ExecutorService executorService;

    public HealthRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        healthMetricDao = database.healthMetricDao();
        allHealthMetrics = healthMetricDao.getAllHealthMetrics();
        executorService = Executors.newFixedThreadPool(2);
    }

    public void insert(HealthMetric healthMetric) {
        executorService.execute(() -> healthMetricDao.insert(healthMetric));
    }

    public void update(HealthMetric healthMetric) {
        executorService.execute(() -> healthMetricDao.update(healthMetric));
    }

    public void delete(HealthMetric healthMetric) {
        executorService.execute(() -> healthMetricDao.delete(healthMetric));
    }

    public LiveData<List<HealthMetric>> getAllHealthMetrics() {
        return allHealthMetrics;
    }

    public LiveData<List<HealthMetric>> getHealthMetricsInRange(long startTime, long endTime) {
        return healthMetricDao.getHealthMetricsInRange(startTime, endTime);
    }

    public LiveData<HealthMetric> getLatestHealthMetric() {
        return healthMetricDao.getLatestHealthMetric();
    }
}
