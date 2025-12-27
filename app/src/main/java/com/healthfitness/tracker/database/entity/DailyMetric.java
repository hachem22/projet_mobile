package com.healthfitness.tracker.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "daily_metrics")
public class DailyMetric {
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private String date; // YYYY-MM-DD
    private int steps;
    private int waterIntake; // in ml
    private int targetSteps;
    private int targetWater;
    private long lastUpdated;

    public DailyMetric(String date, int steps, int waterIntake, int targetSteps, int targetWater, long lastUpdated) {
        this.date = date;
        this.steps = steps;
        this.waterIntake = waterIntake;
        this.targetSteps = targetSteps;
        this.targetWater = targetWater;
        this.lastUpdated = lastUpdated;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public int getSteps() { return steps; }
    public void setSteps(int steps) { this.steps = steps; }
    public int getWaterIntake() { return waterIntake; }
    public void setWaterIntake(int waterIntake) { this.waterIntake = waterIntake; }
    public int getTargetSteps() { return targetSteps; }
    public void setTargetSteps(int targetSteps) { this.targetSteps = targetSteps; }
    public int getTargetWater() { return targetWater; }
    public void setTargetWater(int targetWater) { this.targetWater = targetWater; }
    public long getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(long lastUpdated) { this.lastUpdated = lastUpdated; }
}
