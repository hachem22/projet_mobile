package com.healthfitness.tracker.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.healthfitness.tracker.database.entity.Meal;

import java.util.List;

@Dao
public interface MealDao {
    @Insert
    long insert(Meal meal);

    @Update
    void update(Meal meal);

    @Delete
    void delete(Meal meal);

    @Query("SELECT * FROM meals ORDER BY timestamp DESC")
    LiveData<List<Meal>> getAllMeals();

    @Query("SELECT * FROM meals WHERE timestamp >= :startOfDay AND timestamp < :endOfDay ORDER BY timestamp DESC")
    LiveData<List<Meal>> getMealsForDay(long startOfDay, long endOfDay);

    @Query("SELECT SUM(calories) FROM meals WHERE timestamp >= :startOfDay AND timestamp < :endOfDay")
    LiveData<Double> getTotalCaloriesForDay(long startOfDay, long endOfDay);

    @Query("SELECT * FROM meals WHERE id = :mealId")
    LiveData<Meal> getMealById(int mealId);

    @Query("DELETE FROM meals")
    void deleteAll();
}
