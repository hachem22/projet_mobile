package com.healthfitness.tracker.ui.community;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.healthfitness.tracker.R;
import com.healthfitness.tracker.viewmodel.NotificationViewModel;

public class CommunityActivity extends AppCompatActivity {

    private NotificationViewModel viewModel;
    private RecyclerView recyclerView;
    private NotificationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_community);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.community_title);
        }

        viewModel = new ViewModelProvider(this).get(NotificationViewModel.class);

        recyclerView = findViewById(R.id.recyclerViewNotifications);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotificationAdapter(new NotificationAdapter.OnNotificationClickListener() {
            @Override
            public void onNotificationClick(com.healthfitness.tracker.database.entity.Notification notification) {
                viewModel.markAsRead(notification.getId());
            }
        });
        recyclerView.setAdapter(adapter);

        viewModel.getAllNotifications().observe(this, new androidx.lifecycle.Observer<java.util.List<com.healthfitness.tracker.database.entity.Notification>>() {
            @Override
            public void onChanged(java.util.List<com.healthfitness.tracker.database.entity.Notification> notifications) {
                adapter.setNotifications(notifications);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
