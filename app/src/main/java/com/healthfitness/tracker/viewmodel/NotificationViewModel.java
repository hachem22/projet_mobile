package com.healthfitness.tracker.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.healthfitness.tracker.database.entity.Notification;
import com.healthfitness.tracker.repository.NotificationRepository;

import java.util.List;

public class NotificationViewModel extends AndroidViewModel {

    private NotificationRepository repository;
    private LiveData<List<Notification>> allNotifications;

    public NotificationViewModel(@NonNull Application application) {
        super(application);
        repository = new NotificationRepository(application);
        allNotifications = repository.getAllNotifications();
    }

    public void insert(Notification notification) {
        repository.insert(notification);
    }

    public void update(Notification notification) {
        repository.update(notification);
    }

    public void delete(Notification notification) {
        repository.delete(notification);
    }

    public LiveData<List<Notification>> getAllNotifications() {
        return allNotifications;
    }

    public LiveData<List<Notification>> getUnreadNotifications() {
        return repository.getUnreadNotifications();
    }

    public LiveData<Integer> getUnreadCount() {
        return repository.getUnreadCount();
    }

    public void markAsRead(int notificationId) {
        repository.markAsRead(notificationId);
    }

    public void markAllAsRead() {
        repository.markAllAsRead();
    }
}
