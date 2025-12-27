package com.healthfitness.tracker.ui.nutrition;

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
import com.healthfitness.tracker.database.entity.Meal;
import com.healthfitness.tracker.viewmodel.NutritionViewModel;

public class NutritionActivity extends AppCompatActivity {

    private NutritionViewModel viewModel;
    private RecyclerView recyclerView;
    private MealAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutrition);

        // Setup toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.nutrition_title);
        }

        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(NutritionViewModel.class);

        // Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerViewMeals);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MealAdapter();
        recyclerView.setAdapter(adapter);

        // Observe meals
        viewModel.getAllMeals().observe(this, new androidx.lifecycle.Observer<java.util.List<com.healthfitness.tracker.database.entity.Meal>>() {
            @Override
            public void onChanged(java.util.List<com.healthfitness.tracker.database.entity.Meal> meals) {
                adapter.setMeals(meals);
            }
        });

        // Setup FAB
        FloatingActionButton fab = findViewById(R.id.fabAddMeal);
        fab.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                showAddMealDialog();
            }
        });
    }

    private void showAddMealDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_add_meal);

        final EditText etName = dialog.findViewById(R.id.etMealName);
        final EditText etCalories = dialog.findViewById(R.id.etCalories);
        final EditText etProtein = dialog.findViewById(R.id.etProtein);
        final EditText etCarbs = dialog.findViewById(R.id.etCarbs);
        final EditText etFats = dialog.findViewById(R.id.etFats);

        dialog.findViewById(R.id.btnSave).setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                try {
                    String name = etName.getText().toString();
                    double calories = Double.parseDouble(etCalories.getText().toString());
                    double protein = Double.parseDouble(etProtein.getText().toString());
                    double carbs = Double.parseDouble(etCarbs.getText().toString());
                    double fats = Double.parseDouble(etFats.getText().toString());

                    Meal meal = new Meal(name, calories, protein, carbs, fats, System.currentTimeMillis(), "lunch");
                    viewModel.insert(meal);

                    Toast.makeText(NutritionActivity.this, R.string.success, Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                } catch (Exception e) {
                    Toast.makeText(NutritionActivity.this, "Veuillez remplir correctement tous les champs", Toast.LENGTH_SHORT).show();
                }
            }
        });

        dialog.findViewById(R.id.btnCancel).setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
