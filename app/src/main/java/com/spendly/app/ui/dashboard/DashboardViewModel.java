package com.spendly.app.ui.dashboard;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.spendly.app.data.model.Expense;
import com.spendly.app.data.repository.ExpenseRepository;

import java.util.List;

public class DashboardViewModel extends AndroidViewModel {

    private final ExpenseRepository repository;
    private LiveData<List<Expense>> recentExpenses;

    public DashboardViewModel(Application application) {
        super(application);
        repository = new ExpenseRepository(application);
        recentExpenses = repository.getRecentExpenses();
    }

    public LiveData<List<Expense>> getRecentExpenses() {
        return recentExpenses;
    }

    public LiveData<Double> getWeeklyTotal(String weekKey) {
        return repository.getTotalByWeek(weekKey);
    }

    public void refresh() {
        recentExpenses = repository.getRecentExpenses();
    }
}
