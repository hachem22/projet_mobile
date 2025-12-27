package com.healthfitness.tracker.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.healthfitness.tracker.database.entity.HealthMetric;

import java.util.List;

@Dao
public interface HealthMetricDao {
    @Insert
    long insert(HealthMetric healthMetric);

    @Update
    void update(HealthMetric healthMetric);

    @Delete
    void delete(HealthMetric healthMetric);

    @Query("SELECT * FROM health_metrics ORDER BY timestamp DESC")
    LiveData<List<HealthMetric>> getAllHealthMetrics();

    @Query("SELECT * FROM health_metrics WHERE timestamp >= :startTime AND timestamp < :endTime ORDER BY timestamp DESC")
    LiveData<List<HealthMetric>> getHealthMetricsInRange(long startTime, long endTime);

    @Query("SELECT * FROM health_metrics WHERE id = :metricId")
    LiveData<HealthMetric> getHealthMetricById(int metricId);

    @Query("SELECT * FROM health_metrics ORDER BY timestamp DESC LIMIT 1")
    LiveData<HealthMetric> getLatestHealthMetric();

    @Query("DELETE FROM health_metrics")
    void deleteAll();
}
