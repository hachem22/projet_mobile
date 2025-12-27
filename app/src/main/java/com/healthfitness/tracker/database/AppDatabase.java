package com.healthfitness.tracker.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.healthfitness.tracker.database.dao.*;
import com.healthfitness.tracker.database.entity.*;

@Database(entities = {User.class, Meal.class, Activity.class, HealthMetric.class, Goal.class, Notification.class, DailyMetric.class}, version = 3, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    
    private static AppDatabase instance;
    
    public abstract UserDao userDao();
    public abstract MealDao mealDao();
    public abstract ActivityDao activityDao();
    public abstract HealthMetricDao healthMetricDao();
    public abstract GoalDao goalDao();
    public abstract NotificationDao notificationDao();
    public abstract DailyMetricDao dailyMetricDao();
    
    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    AppDatabase.class, "health_fitness_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
