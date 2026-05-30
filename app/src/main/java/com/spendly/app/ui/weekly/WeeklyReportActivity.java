package com.spendly.app.ui.weekly;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.spendly.app.R;
import com.spendly.app.data.repository.ExpenseRepository;
import com.spendly.app.databinding.ActivityWeeklyReportBinding;
import com.spendly.app.ui.dashboard.ExpenseAdapter;
import com.spendly.app.util.WeekUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class WeeklyReportActivity extends AppCompatActivity {

    private ActivityWeeklyReportBinding binding;
    private WeeklyViewModel viewModel;
    private ExpenseAdapter adapter;

    private static final double WEEKLY_BUDGET = 460.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWeeklyReportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        viewModel = new ViewModelProvider(this,
                new WeeklyViewModelFactory(getApplication()))
                .get(WeeklyViewModel.class);

        setupRecyclerView();
        observeData();
        setupClickListeners();
    }

    private void setupRecyclerView() {
        adapter = new ExpenseAdapter();
        binding.rvAllExpenses.setLayoutManager(new LinearLayoutManager(this));
        binding.rvAllExpenses.setAdapter(adapter);
        binding.rvAllExpenses.setNestedScrollingEnabled(false);
    }

    private void observeData() {
        String currentWeek = WeekUtil.getCurrentWeekKey();

        // Total spent
        viewModel.getWeeklyTotal(currentWeek).observe(this, total -> {
            double spent = (total != null) ? total : 0.0;
            binding.tvTotalSpent.setText(String.format("₱%.0f", spent));
            double pct = (spent / WEEKLY_BUDGET) * 100;
            binding.tvBudgetPercent.setText(String.format("%.0f%% of budget", pct));
            binding.progressBudget.setProgress((int) Math.min(pct, 100));
        });

        // Category totals
        viewModel.getCategoryTotal(currentWeek, "Food").observe(this, t ->
                updateCategory(binding.tvFoodAmount, binding.progressFood, t));
        viewModel.getCategoryTotal(currentWeek, "Transport").observe(this, t ->
                updateCategory(binding.tvTransportAmount, binding.progressTransport, t));
        viewModel.getCategoryTotal(currentWeek, "School").observe(this, t ->
                updateCategory(binding.tvSchoolAmount, binding.progressSchool, t));
        viewModel.getCategoryTotal(currentWeek, "Others").observe(this, t ->
                updateCategory(binding.tvOthersAmount, binding.progressOthers, t));

        // All transactions
        viewModel.getWeeklyExpenses(currentWeek).observe(this, expenses -> {
            if (expenses != null) {
                adapter.setExpenses(expenses);
                loadBarChart(currentWeek);
            }
        });
    }

    private void updateCategory(android.widget.TextView tv,
                                 android.widget.ProgressBar pb, Double total) {
        double t = (total != null) ? total : 0;
        tv.setText(String.format("₱%.0f", t));
        pb.setProgress((int) Math.min((t / WEEKLY_BUDGET) * 100, 100));
    }

    private void loadBarChart(String weekKey) {
        ExpenseRepository repo = new ExpenseRepository(getApplication());
        String[] dayLabels = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};

        new Thread(() -> {
            Calendar cal = Calendar.getInstance();
            // Set to Monday of current week
            cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);

            List<BarEntry> entries = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                long start = cal.getTimeInMillis();
                cal.add(Calendar.DAY_OF_YEAR, 1);
                long end = cal.getTimeInMillis();
                Double dayTotal = repo.getDailyTotal(weekKey, start, end);
                entries.add(new BarEntry(i, dayTotal != null ? dayTotal.floatValue() : 0f));
            }

            runOnUiThread(() -> {
                BarDataSet dataSet = new BarDataSet(entries, "Daily Spending");
                dataSet.setColor(Color.parseColor("#5B8DEE"));
                dataSet.setDrawValues(false);

                BarData barData = new BarData(dataSet);
                barData.setBarWidth(0.5f);

                binding.barChart.setData(barData);
                binding.barChart.getDescription().setEnabled(false);
                binding.barChart.getLegend().setEnabled(false);
                binding.barChart.setFitBars(true);
                binding.barChart.animateY(1000);

                XAxis xAxis = binding.barChart.getXAxis();
                xAxis.setValueFormatter(new IndexAxisValueFormatter(dayLabels));
                xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                xAxis.setGranularity(1f);
                xAxis.setDrawGridLines(false);

                binding.barChart.getAxisLeft().setDrawGridLines(false);
                binding.barChart.getAxisRight().setEnabled(false);
                binding.barChart.invalidate();
            });
        }).start();
    }

    private void setupClickListeners() {
        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnViewAllTransactions.setOnClickListener(v -> {
            // Already showing all transactions below
        });
    }
}
