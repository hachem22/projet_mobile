package com.healthfitness.tracker.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.healthfitness.tracker.database.entity.Goal;

import java.util.List;

@Dao
public interface GoalDao {
    @Insert
    long insert(Goal goal);

    @Update
    void update(Goal goal);

    @Delete
    void delete(Goal goal);

    @Query("SELECT * FROM goals ORDER BY deadline ASC")
    LiveData<List<Goal>> getAllGoals();

    @Query("SELECT * FROM goals WHERE isCompleted = 0 ORDER BY deadline ASC")
    LiveData<List<Goal>> getActiveGoals();

    @Query("SELECT * FROM goals WHERE isCompleted = 1 ORDER BY deadline DESC")
    LiveData<List<Goal>> getCompletedGoals();

    @Query("SELECT * FROM goals WHERE goalType = :type ORDER BY deadline ASC")
    LiveData<List<Goal>> getGoalsByType(String type);

    @Query("SELECT * FROM goals WHERE id = :goalId")
    LiveData<Goal> getGoalById(int goalId);

    @Query("DELETE FROM goals")
    void deleteAll();
}
