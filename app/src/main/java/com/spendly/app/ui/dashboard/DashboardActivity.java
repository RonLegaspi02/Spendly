package com.spendly.app.ui.dashboard;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.spendly.app.R;
import com.spendly.app.databinding.ActivityDashboardBinding;
import com.spendly.app.ui.addexpense.AddExpenseActivity;
import com.spendly.app.ui.weekly.WeeklyReportActivity;
import com.spendly.app.util.WeekUtil;

public class DashboardActivity extends AppCompatActivity {

    private ActivityDashboardBinding binding;
    private DashboardViewModel viewModel;
    private ExpenseAdapter adapter;

    private static final double WEEKLY_BUDGET = 460.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        viewModel = new ViewModelProvider(this,
                new DashboardViewModelFactory(getApplication()))
                .get(DashboardViewModel.class);

        setupRecyclerView();
        observeData();
        setupClickListeners();
    }

    private void setupRecyclerView() {
        adapter = new ExpenseAdapter();
        binding.rvRecentExpenses.setLayoutManager(new LinearLayoutManager(this));
        binding.rvRecentExpenses.setAdapter(adapter);
        binding.rvRecentExpenses.setNestedScrollingEnabled(false);
    }

    private void observeData() {
        String currentWeek = WeekUtil.getCurrentWeekKey();

        viewModel.getRecentExpenses().observe(this, expenses -> {
            if (expenses != null) {
                adapter.setExpenses(expenses);
            }
        });

        viewModel.getWeeklyTotal(currentWeek).observe(this, total -> {
            double spent = (total != null) ? total : 0.0;
            double remaining = WEEKLY_BUDGET - spent;
            binding.tvRemainingAmount.setText(String.format("₱%.0f", remaining));
        });
    }

    private void setupClickListeners() {
        binding.btnAddExpense.setOnClickListener(v ->
                startActivity(new Intent(this, AddExpenseActivity.class)));

        binding.tvViewAll.setOnClickListener(v ->
                startActivity(new Intent(this, WeeklyReportActivity.class)));

        binding.categoryFood.setOnClickListener(v -> {
            Intent i = new Intent(this, AddExpenseActivity.class);
            i.putExtra("category", "Food");
            startActivity(i);
        });

        binding.categoryTransport.setOnClickListener(v -> {
            Intent i = new Intent(this, AddExpenseActivity.class);
            i.putExtra("category", "Transport");
            startActivity(i);
        });

        binding.categorySchool.setOnClickListener(v -> {
            Intent i = new Intent(this, AddExpenseActivity.class);
            i.putExtra("category", "School");
            startActivity(i);
        });

        binding.categoryOthers.setOnClickListener(v -> {
            Intent i = new Intent(this, AddExpenseActivity.class);
            i.putExtra("category", "Others");
            startActivity(i);
        });

        binding.btnWeeklyReport.setOnClickListener(v ->
                startActivity(new Intent(this, WeeklyReportActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data when returning from AddExpense
        viewModel.refresh();
    }
}
