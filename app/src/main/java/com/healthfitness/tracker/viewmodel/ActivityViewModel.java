package com.healthfitness.tracker.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.entity.Activity;
import com.healthfitness.tracker.repository.ActivityRepository;

import java.util.List;

public class ActivityViewModel extends AndroidViewModel {

    private ActivityRepository repository;
    private LiveData<List<Activity>> allActivities;

    public ActivityViewModel(@NonNull Application application) {
        super(application);
        repository = new ActivityRepository(application);
        allActivities = repository.getAllActivities();
    }

    public void insert(Activity activity) {
        repository.insert(activity);
    }

    public void update(Activity activity) {
        repository.update(activity);
    }

    public void delete(Activity activity) {
        repository.delete(activity);
    }

    public LiveData<List<Activity>> getAllActivities() {
        return allActivities;
    }

    public LiveData<List<Activity>> getActivitiesForDay(long startOfDay, long endOfDay) {
        return repository.getActivitiesForDay(startOfDay, endOfDay);
    }

    public LiveData<Double> getTotalCaloriesBurnedForDay(long startOfDay, long endOfDay) {
        return repository.getTotalCaloriesBurnedForDay(startOfDay, endOfDay);
    }
}
