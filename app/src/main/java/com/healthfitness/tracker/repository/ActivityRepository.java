package com.healthfitness.tracker.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.dao.ActivityDao;
import com.healthfitness.tracker.database.entity.Activity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivityRepository {

    private ActivityDao activityDao;
    private LiveData<List<Activity>> allActivities;
    private ExecutorService executorService;

    public ActivityRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        activityDao = database.activityDao();
        allActivities = activityDao.getAllActivities();
        executorService = Executors.newFixedThreadPool(2);
    }

    public void insert(Activity activity) {
        executorService.execute(() -> activityDao.insert(activity));
    }

    public void update(Activity activity) {
        executorService.execute(() -> activityDao.update(activity));
    }

    public void delete(Activity activity) {
        executorService.execute(() -> activityDao.delete(activity));
    }

    public LiveData<List<Activity>> getAllActivities() {
        return allActivities;
    }

    public LiveData<List<Activity>> getActivitiesForDay(long startOfDay, long endOfDay) {
        return activityDao.getActivitiesForDay(startOfDay, endOfDay);
    }

    public LiveData<Double> getTotalCaloriesBurnedForDay(long startOfDay, long endOfDay) {
        return activityDao.getTotalCaloriesBurnedForDay(startOfDay, endOfDay);
    }
}
