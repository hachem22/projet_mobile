package com.healthfitness.tracker.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.entity.Meal;
import com.healthfitness.tracker.repository.NutritionRepository;

import java.util.List;

public class NutritionViewModel extends AndroidViewModel {

    private NutritionRepository repository;
    private LiveData<List<Meal>> allMeals;

    public NutritionViewModel(@NonNull Application application) {
        super(application);
        repository = new NutritionRepository(application);
        allMeals = repository.getAllMeals();
    }

    public void insert(Meal meal) {
        repository.insert(meal);
    }

    public void update(Meal meal) {
        repository.update(meal);
    }

    public void delete(Meal meal) {
        repository.delete(meal);
    }

    public LiveData<List<Meal>> getAllMeals() {
        return allMeals;
    }

    public LiveData<List<Meal>> getMealsForDay(long startOfDay, long endOfDay) {
        return repository.getMealsForDay(startOfDay, endOfDay);
    }

    public LiveData<Double> getTotalCaloriesForDay(long startOfDay, long endOfDay) {
        return repository.getTotalCaloriesForDay(startOfDay, endOfDay);
    }
}
