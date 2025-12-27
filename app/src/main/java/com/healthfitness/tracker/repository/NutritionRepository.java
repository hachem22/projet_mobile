package com.healthfitness.tracker.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.dao.MealDao;
import com.healthfitness.tracker.database.entity.Meal;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NutritionRepository {

    private MealDao mealDao;
    private LiveData<List<Meal>> allMeals;
    private ExecutorService executorService;

    public NutritionRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        mealDao = database.mealDao();
        allMeals = mealDao.getAllMeals();
        executorService = Executors.newFixedThreadPool(2);
    }

    public void insert(Meal meal) {
        executorService.execute(() -> mealDao.insert(meal));
    }

    public void update(Meal meal) {
        executorService.execute(() -> mealDao.update(meal));
    }

    public void delete(Meal meal) {
        executorService.execute(() -> mealDao.delete(meal));
    }

    public LiveData<List<Meal>> getAllMeals() {
        return allMeals;
    }

    public LiveData<List<Meal>> getMealsForDay(long startOfDay, long endOfDay) {
        return mealDao.getMealsForDay(startOfDay, endOfDay);
    }

    public LiveData<Double> getTotalCaloriesForDay(long startOfDay, long endOfDay) {
        return mealDao.getTotalCaloriesForDay(startOfDay, endOfDay);
    }

    public LiveData<Meal> getMealById(int mealId) {
        return mealDao.getMealById(mealId);
    }
}
