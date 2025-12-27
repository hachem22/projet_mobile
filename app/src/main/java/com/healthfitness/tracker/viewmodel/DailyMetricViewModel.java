package com.healthfitness.tracker.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.entity.DailyMetric;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DailyMetricViewModel extends AndroidViewModel {
    private final AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final String todayDate;

    public DailyMetricViewModel(@NonNull Application application) {
        super(application);
        database = AppDatabase.getInstance(application);
        todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }

    public LiveData<DailyMetric> getTodayMetric() {
        return database.dailyMetricDao().getMetricByDateLive(todayDate);
    }

    public void addWater(int amountMl) {
        executor.execute(() -> {
            DailyMetric metric = database.dailyMetricDao().getMetricByDate(todayDate);
            if (metric == null) {
                metric = new DailyMetric(todayDate, 0, amountMl, 10000, 2000, System.currentTimeMillis());
                database.dailyMetricDao().insert(metric);
            } else {
                metric.setWaterIntake(metric.getWaterIntake() + amountMl);
                metric.setLastUpdated(System.currentTimeMillis());
                database.dailyMetricDao().update(metric);
            }
        });
    }

    public void resetSteps() {
        executor.execute(() -> {
            DailyMetric metric = database.dailyMetricDao().getMetricByDate(todayDate);
            if (metric != null) {
                metric.setSteps(0);
                database.dailyMetricDao().update(metric);
            }
        });
    }
}
