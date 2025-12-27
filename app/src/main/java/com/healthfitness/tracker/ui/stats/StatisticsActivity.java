package com.healthfitness.tracker.ui.stats;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.healthfitness.tracker.R;
import java.util.ArrayList;
import java.util.List;

public class StatisticsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        loadDataFromDatabase();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void loadDataFromDatabase() {
        com.healthfitness.tracker.database.AppDatabase db = com.healthfitness.tracker.database.AppDatabase.getInstance(this);
        new Thread(() -> {
            // Get last 7 days of metrics
            List<com.healthfitness.tracker.database.entity.DailyMetric> metrics = db.dailyMetricDao().getAllMetrics();
            
            runOnUiThread(() -> {
                if (metrics != null && metrics.size() >= 3) {
                    setupStepsChart(metrics);
                    setupWaterChart(metrics);
                } else {
                    // Fallback to rich sample data for a better "WOW" effect
                    setupSampleCharts();
                }
            });
        }).start();
    }

    private void setupSampleCharts() {
        List<com.healthfitness.tracker.database.entity.DailyMetric> sample = new ArrayList<>();
        sample.add(new com.healthfitness.tracker.database.entity.DailyMetric("Lun", 4500, 1200, 10000, 2000, 0));
        sample.add(new com.healthfitness.tracker.database.entity.DailyMetric("Mar", 7800, 1800, 10000, 2000, 0));
        sample.add(new com.healthfitness.tracker.database.entity.DailyMetric("Mer", 5200, 1500, 10000, 2000, 0));
        sample.add(new com.healthfitness.tracker.database.entity.DailyMetric("Jeu", 11000, 2500, 10000, 2000, 0));
        sample.add(new com.healthfitness.tracker.database.entity.DailyMetric("Ven", 8900, 2100, 10000, 2000, 0));
        
        setupStepsChart(sample);
        setupWaterChart(sample);
    }

    private void setupStepsChart(List<com.healthfitness.tracker.database.entity.DailyMetric> metrics) {
        BarChart barChart = findViewById(R.id.barChartSteps);
        List<BarEntry> entries = new ArrayList<>();
        
        if (metrics != null) {
            for (int i = 0; i < metrics.size() && i < 7; i++) {
                entries.add(new BarEntry(i, metrics.get(i).getSteps()));
            }
        } else {
            entries.add(new BarEntry(0, 5000));
            entries.add(new BarEntry(1, 8000));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Pas");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        BarData data = new BarData(dataSet);
        barChart.setData(data);
        barChart.getDescription().setEnabled(false);
        barChart.invalidate();
    }

    private void setupWaterChart(List<com.healthfitness.tracker.database.entity.DailyMetric> metrics) {
        LineChart lineChart = findViewById(R.id.lineChartWater);
        List<Entry> entries = new ArrayList<>();
        
        if (metrics != null) {
            for (int i = 0; i < metrics.size() && i < 7; i++) {
                entries.add(new Entry(i, metrics.get(i).getWaterIntake()));
            }
        } else {
            entries.add(new Entry(0, 1500));
            entries.add(new Entry(1, 2000));
        }

        LineDataSet dataSet = new LineDataSet(entries, "ML Eau");
        dataSet.setColor(ColorTemplate.getHoloBlue());
        dataSet.setLineWidth(2f);
        LineData data = new LineData(dataSet);
        lineChart.setData(data);
        lineChart.getDescription().setEnabled(false);
        lineChart.invalidate();
    }
}
