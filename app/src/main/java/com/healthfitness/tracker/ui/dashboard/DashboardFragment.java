package com.healthfitness.tracker.ui.dashboard;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.healthfitness.tracker.R;
import com.healthfitness.tracker.ui.activities.ActivitiesActivity;
import com.healthfitness.tracker.ui.exercises.ExercisesActivity;
import com.healthfitness.tracker.ui.nutrition.NutritionActivity;
import com.healthfitness.tracker.ui.health.HealthActivity;
import com.healthfitness.tracker.ui.community.CommunityActivity;
import com.healthfitness.tracker.utils.SessionManager;

import androidx.lifecycle.ViewModelProvider;
import com.healthfitness.tracker.viewmodel.DailyMetricViewModel;

public class DashboardFragment extends Fragment {

    private SessionManager sessionManager;
    private DailyMetricViewModel metricViewModel;
    private TextView tvSteps, tvWaterIntake;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        sessionManager = new SessionManager(requireContext());
        metricViewModel = new ViewModelProvider(this).get(DailyMetricViewModel.class);

        TextView tvWelcome = view.findViewById(R.id.tvWelcome);
        tvWelcome.setText("Bonjour, " + sessionManager.getUserName() + " !");

        tvSteps = view.findViewById(R.id.tvSteps);
        tvWaterIntake = view.findViewById(R.id.tvWaterIntake);

        metricViewModel.getTodayMetric().observe(getViewLifecycleOwner(), metric -> {
            if (metric != null && isAdded()) {
                tvSteps.setText(String.valueOf(metric.getSteps()));
                tvWaterIntake.setText(metric.getWaterIntake() + " / " + metric.getTargetWater() + " ml");
            }
        });

        view.findViewById(R.id.btnAddWater).setOnClickListener(v -> metricViewModel.addWater(250));

        view.findViewById(R.id.cardHeartRate).setOnClickListener(v -> 
            startActivity(new Intent(getActivity(), com.healthfitness.tracker.ui.health.HeartRateActivity.class)));

        setupClickListeners(view);

        return view;
    }

    private void setupClickListeners(View view) {
        CardView cardActivities = view.findViewById(R.id.cardActivities);
        CardView cardNutrition = view.findViewById(R.id.cardNutrition);
        CardView cardHealth = view.findViewById(R.id.cardHealth);
        CardView cardCommunity = view.findViewById(R.id.cardCommunity);

        cardActivities.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), ExercisesActivity.class));
        });
        cardNutrition.setOnClickListener(v -> startActivity(new Intent(getActivity(), NutritionActivity.class)));
        cardHealth.setOnClickListener(v -> startActivity(new Intent(getActivity(), HealthActivity.class)));
        cardCommunity.setOnClickListener(v -> startActivity(new Intent(getActivity(), CommunityActivity.class)));
        
        view.findViewById(R.id.cardStats).setOnClickListener(v -> {
            try {
                Toast.makeText(getActivity(), "Ouverture des Statistiques...", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getActivity(), com.healthfitness.tracker.ui.stats.StatisticsActivity.class));
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(getActivity(), "Erreur : Impossible d'ouvrir les stats", Toast.LENGTH_LONG).show();
            }
        });
    }
}
