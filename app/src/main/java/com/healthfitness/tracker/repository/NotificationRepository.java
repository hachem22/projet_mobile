package com.healthfitness.tracker.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.AppDatabase;
import com.healthfitness.tracker.database.dao.NotificationDao;
import com.healthfitness.tracker.database.entity.Notification;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NotificationRepository {

    private NotificationDao notificationDao;
    private LiveData<List<Notification>> allNotifications;
    private ExecutorService executorService;

    public NotificationRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        notificationDao = database.notificationDao();
        allNotifications = notificationDao.getAllNotifications();
        executorService = Executors.newFixedThreadPool(2);
    }

    public void insert(Notification notification) {
        executorService.execute(() -> notificationDao.insert(notification));
    }

    public void update(Notification notification) {
        executorService.execute(() -> notificationDao.update(notification));
    }

    public void delete(Notification notification) {
        executorService.execute(() -> notificationDao.delete(notification));
    }

    public LiveData<List<Notification>> getAllNotifications() {
        return allNotifications;
    }

    public LiveData<List<Notification>> getUnreadNotifications() {
        return notificationDao.getUnreadNotifications();
    }

    public LiveData<Integer> getUnreadCount() {
        return notificationDao.getUnreadCount();
    }

    public void markAsRead(int notificationId) {
        executorService.execute(() -> notificationDao.markAsRead(notificationId));
    }

    public void markAllAsRead() {
        executorService.execute(() -> notificationDao.markAllAsRead());
    }
}
