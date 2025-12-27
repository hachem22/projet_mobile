package com.healthfitness.tracker.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.dao.GoalDao;
import com.healthfitness.tracker.database.entity.Goal;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GoalRepository {

    private GoalDao goalDao;
    private LiveData<List<Goal>> allGoals;
    private ExecutorService executorService;

    public GoalRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        goalDao = database.goalDao();
        allGoals = goalDao.getAllGoals();
        executorService = Executors.newFixedThreadPool(2);
    }

    public void insert(Goal goal) {
        executorService.execute(() -> goalDao.insert(goal));
    }

    public void update(Goal goal) {
        executorService.execute(() -> goalDao.update(goal));
    }

    public void delete(Goal goal) {
        executorService.execute(() -> goalDao.delete(goal));
    }

    public LiveData<List<Goal>> getAllGoals() {
        return allGoals;
    }

    public LiveData<List<Goal>> getActiveGoals() {
        return goalDao.getActiveGoals();
    }

    public LiveData<List<Goal>> getCompletedGoals() {
        return goalDao.getCompletedGoals();
    }

    public LiveData<List<Goal>> getGoalsByType(String type) {
        return goalDao.getGoalsByType(type);
    }
}
