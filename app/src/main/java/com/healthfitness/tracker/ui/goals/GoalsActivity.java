package com.healthfitness.tracker.ui.goals;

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
import com.healthfitness.tracker.database.entity.Goal;
import com.healthfitness.tracker.viewmodel.GoalViewModel;

public class GoalsActivity extends AppCompatActivity {

    private GoalViewModel viewModel;
    private RecyclerView recyclerView;
    private GoalAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goals);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.goals_title);
        }

        viewModel = new ViewModelProvider(this).get(GoalViewModel.class);

        recyclerView = findViewById(R.id.recyclerViewGoals);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new GoalAdapter();
        recyclerView.setAdapter(adapter);

        viewModel.getActiveGoals().observe(this, goals -> adapter.setGoals(goals));

        FloatingActionButton fab = findViewById(R.id.fabAddGoal);
        fab.setOnClickListener(v -> showAddGoalDialog());
    }

    private void showAddGoalDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_goal);

        final EditText etTitle = dialog.findViewById(R.id.etTitle);
        final EditText etTargetValue = dialog.findViewById(R.id.etTargetValue);
        final EditText etCurrentValue = dialog.findViewById(R.id.etCurrentValue);
        final EditText etUnit = dialog.findViewById(R.id.etUnit);

        dialog.findViewById(R.id.btnSave).setOnClickListener(v -> {
            try {
                String title = etTitle.getText().toString();
                double target = Double.parseDouble(etTargetValue.getText().toString());
                double current = Double.parseDouble(etCurrentValue.getText().toString());
                String unit = etUnit.getText().toString();

                Goal goal = new Goal("custom", title, "", target, current, unit, 
                        System.currentTimeMillis() + (30L * 24 * 60 * 60 * 1000), false, System.currentTimeMillis());
                viewModel.insert(goal);

                Toast.makeText(GoalsActivity.this, R.string.success, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } catch (Exception e) {
                Toast.makeText(GoalsActivity.this, "Veuillez remplir tous les champs correctement", Toast.LENGTH_SHORT).show();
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
