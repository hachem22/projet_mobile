package com.healthfitness.tracker.ui.health;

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
import com.healthfitness.tracker.database.entity.HealthMetric;
import com.healthfitness.tracker.viewmodel.HealthViewModel;

public class HealthActivity extends AppCompatActivity {

    private HealthViewModel viewModel;
    private RecyclerView recyclerView;
    private HealthMetricAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.health_title);
        }

        viewModel = new ViewModelProvider(this).get(HealthViewModel.class);

        recyclerView = findViewById(R.id.recyclerViewHealth);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HealthMetricAdapter();
        recyclerView.setAdapter(adapter);

        viewModel.getAllHealthMetrics().observe(this, metrics -> adapter.setHealthMetrics(metrics));

        FloatingActionButton fab = findViewById(R.id.fabAddMetric);
        fab.setOnClickListener(v -> showAddHealthDialog());
    }

    private void showAddHealthDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_health_metric);

        final EditText etWeight = dialog.findViewById(R.id.etWeight);
        final EditText etBloodPressure = dialog.findViewById(R.id.etBloodPressure);
        final EditText etHeartRate = dialog.findViewById(R.id.etHeartRate);
        final EditText etBmi = dialog.findViewById(R.id.etBmi);

        dialog.findViewById(R.id.btnSave).setOnClickListener(v -> {
            try {
                double weight = Double.parseDouble(etWeight.getText().toString());
                String bp = etBloodPressure.getText().toString();
                int hr = Integer.parseInt(etHeartRate.getText().toString());
                double bmi = Double.parseDouble(etBmi.getText().toString());

                HealthMetric metric = new HealthMetric(weight, bp, hr, bmi, System.currentTimeMillis(), "");
                viewModel.insert(metric);

                Toast.makeText(HealthActivity.this, R.string.success, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } catch (Exception e) {
                Toast.makeText(HealthActivity.this, "Veuillez remplir tous les champs correctement", Toast.LENGTH_SHORT).show();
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
