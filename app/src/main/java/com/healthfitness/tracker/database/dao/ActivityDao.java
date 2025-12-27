package com.healthfitness.tracker.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.healthfitness.tracker.database.entity.Activity;

import java.util.List;

@Dao
public interface ActivityDao {
    @Insert
    long insert(Activity activity);

    @Update
    void update(Activity activity);

    @Delete
    void delete(Activity activity);

    @Query("SELECT * FROM activities ORDER BY timestamp DESC")
    LiveData<List<Activity>> getAllActivities();

    @Query("SELECT * FROM activities WHERE timestamp >= :startOfDay AND timestamp < :endOfDay ORDER BY timestamp DESC")
    LiveData<List<Activity>> getActivitiesForDay(long startOfDay, long endOfDay);

    @Query("SELECT SUM(caloriesBurned) FROM activities WHERE timestamp >= :startOfDay AND timestamp < :endOfDay")
    LiveData<Double> getTotalCaloriesBurnedForDay(long startOfDay, long endOfDay);

    @Query("SELECT * FROM activities WHERE id = :activityId")
    LiveData<Activity> getActivityById(int activityId);

    @Query("DELETE FROM activities")
    void deleteAll();
}
