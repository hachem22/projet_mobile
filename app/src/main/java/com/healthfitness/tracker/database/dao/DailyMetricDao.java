package com.healthfitness.tracker.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.healthfitness.tracker.database.entity.DailyMetric;

import java.util.List;

@Dao
public interface DailyMetricDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(DailyMetric metric);

    @Update
    void update(DailyMetric metric);

    @Query("SELECT * FROM daily_metrics WHERE date = :date LIMIT 1")
    DailyMetric getMetricByDate(String date);

    @Query("SELECT * FROM daily_metrics WHERE date = :date LIMIT 1")
    LiveData<DailyMetric> getMetricByDateLive(String date);

    @Query("SELECT * FROM daily_metrics ORDER BY date DESC")
    LiveData<List<DailyMetric>> getAllMetricsLive();

    @Query("SELECT * FROM daily_metrics ORDER BY date DESC LIMIT 7")
    List<DailyMetric> getAllMetrics();
}
