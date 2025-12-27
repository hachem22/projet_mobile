package com.healthfitness.tracker.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.IBinder;
import android.content.pm.ServiceInfo;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.healthfitness.tracker.R;
import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.entity.DailyMetric;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StepCounterService extends Service implements SensorEventListener {

    private static final String CHANNEL_ID = "StepCounterChannel";
    private SensorManager sensorManager;
    private Sensor stepSensor;
    private Sensor detectorSensor;
    private AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private String todayDate;

    @Override
    public void onCreate() {
        super.onCreate();
        try {
            database = AppDatabase.getInstance(this);
        } catch (Exception e) {
            e.printStackTrace();
            stopSelf();
            return;
        }
        todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        detectorSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR);

        if (detectorSensor != null) {
            sensorManager.registerListener(this, detectorSensor, SensorManager.SENSOR_DELAY_UI);
        }

        createNotificationChannel();
        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                startForeground(1, getNotification("Suivi de vos mouvements actif"), ServiceInfo.FOREGROUND_SERVICE_TYPE_HEALTH);
            } else {
                startForeground(1, getNotification("Suivi de vos mouvements actif"));
            }
        } catch (SecurityException e) {
            e.printStackTrace();
            // Fallback: stop the service if we can't show notification
            stopSelf();
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_STEP_DETECTOR) {
            // Step detector returns 1.0 when a step is detected
            if (event.values[0] == 1.0f) {
                incrementStepsInDatabase();
            }
        }
    }

    private void incrementStepsInDatabase() {
        executor.execute(() -> {
            DailyMetric metric = database.dailyMetricDao().getMetricByDate(todayDate);
            if (metric == null) {
                metric = new DailyMetric(todayDate, 1, 0, 10000, 2000, System.currentTimeMillis());
                database.dailyMetricDao().insert(metric);
            } else {
                metric.setSteps(metric.getSteps() + 1);
                metric.setLastUpdated(System.currentTimeMillis());
                database.dailyMetricDao().update(metric);
            }
        });
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void createNotificationChannel() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "Trackeur de Santé", NotificationManager.IMPORTANCE_LOW);
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private Notification getNotification(String contentText) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Health Fitness Tracker")
                .setContentText(contentText)
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .setOngoing(true);
                
        return builder.build();
    }
}
