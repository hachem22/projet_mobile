package com.healthfitness.tracker.ui.activities;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.healthfitness.tracker.R;
import com.healthfitness.tracker.database.entity.Activity;
import com.healthfitness.tracker.viewmodel.ActivityViewModel;

import java.util.List;

public class ActivitiesActivity extends AppCompatActivity {

    private ActivityViewModel viewModel;
    private RecyclerView recyclerView;
    private ActivityAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_activities);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.activities_title);
        }

        viewModel = new ViewModelProvider(this).get(ActivityViewModel.class);

        recyclerView = findViewById(R.id.recyclerViewActivities);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ActivityAdapter();
        recyclerView.setAdapter(adapter);

        viewModel.getAllActivities().observe(this, activities -> adapter.setActivities(activities));

        FloatingActionButton fab = findViewById(R.id.fabAddActivity);
        fab.setOnClickListener(v -> showAddActivityDialog());
    }

    private void showAddActivityDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_activity);

        final EditText etType = dialog.findViewById(R.id.etType);
        final EditText etDuration = dialog.findViewById(R.id.etDuration);
        final EditText etDistance = dialog.findViewById(R.id.etDistance);
        final EditText etCalories = dialog.findViewById(R.id.etCaloriesBurned);

        dialog.findViewById(R.id.btnSave).setOnClickListener(v -> {
            try {
                String type = etType.getText().toString();
                int duration = Integer.parseInt(etDuration.getText().toString());
                double distance = Double.parseDouble(etDistance.getText().toString());
                int calories = Integer.parseInt(etCalories.getText().toString());

                Activity activity = new Activity(type, duration, distance, calories, System.currentTimeMillis(), "");
                viewModel.insert(activity);

                Toast.makeText(ActivitiesActivity.this, R.string.success, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } catch (Exception e) {
                Toast.makeText(ActivitiesActivity.this, "Veuillez remplir tous les champs correctement", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.findViewById(R.id.btnCancel).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
