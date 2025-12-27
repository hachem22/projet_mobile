package com.healthfitness.tracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.healthfitness.tracker.ui.activities.ActivitiesActivity;
import com.healthfitness.tracker.ui.community.CommunityActivity;
import com.healthfitness.tracker.ui.dashboard.DashboardFragment;
import com.healthfitness.tracker.ui.goals.GoalsActivity;
import com.healthfitness.tracker.ui.health.HealthActivity;
import com.healthfitness.tracker.ui.nutrition.NutritionActivity;

import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.healthfitness.tracker.service.StepCounterService;

import com.healthfitness.tracker.utils.SessionManager;
import com.healthfitness.tracker.ui.auth.LoginActivity;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_ACTIVITY = 100;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            
            sessionManager = new SessionManager(this);
            if (!sessionManager.isLoggedIn()) {
                startActivity(new Intent(this, LoginActivity.class));
                finish();
                return;
            }

            setContentView(R.layout.activity_main);
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("MainActivity", "Critical failure during onCreate", e);
            // Fallback: restart Login if something is broken in Main
            sessionManager = new SessionManager(this);
            sessionManager.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        requestActivityPermission();
        startStepCounterService();

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.navigation_nutrition) {
                    startActivity(new Intent(MainActivity.this, NutritionActivity.class));
                    return true;
                } else if (id == R.id.navigation_activities) {
                    startActivity(new Intent(MainActivity.this, ActivitiesActivity.class));
                    return true;
                } else if (id == R.id.navigation_health) {
                    startActivity(new Intent(MainActivity.this, HealthActivity.class));
                    return true;
                } else if (id == R.id.navigation_goals) {
                    startActivity(new Intent(MainActivity.this, GoalsActivity.class));
                    return true;
                } else if (id == R.id.navigation_profile) {
                    getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new com.healthfitness.tracker.ui.profile.ProfileFragment())
                        .commit();
                    return true;
                }
                return false;
            }
        });

        // Load default fragment
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new DashboardFragment())
                    .commit();
        }
    }

    private void requestActivityPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACTIVITY_RECOGNITION}, PERMISSION_REQUEST_ACTIVITY);
            }
        }
    }

    private void startStepCounterService() {
        if (isFinishing() || (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.JELLY_BEAN_MR1 && isDestroyed())) return;
        
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION) == PackageManager.PERMISSION_GRANTED) {
                Intent serviceIntent = new Intent(this, StepCounterService.class);
                ContextCompat.startForegroundService(this, serviceIntent);
            }
        } else {
            Intent serviceIntent = new Intent(this, StepCounterService.class);
            startService(serviceIntent);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_ACTIVITY) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startStepCounterService();
            }
        }
    }
}
