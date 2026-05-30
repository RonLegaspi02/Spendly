package com.spendly.app.ui.weekly;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.spendly.app.data.model.Expense;
import com.spendly.app.data.repository.ExpenseRepository;

import java.util.List;

public class WeeklyViewModel extends AndroidViewModel {

    private final ExpenseRepository repository;

    public WeeklyViewModel(Application application) {
        super(application);
        repository = new ExpenseRepository(application);
    }

    public LiveData<Double> getWeeklyTotal(String weekKey) {
        return repository.getTotalByWeek(weekKey);
    }

    public LiveData<Double> getCategoryTotal(String weekKey, String category) {
        return repository.getTotalByWeekAndCategory(weekKey, category);
    }

    public LiveData<List<Expense>> getWeeklyExpenses(String weekKey) {
        return repository.getExpensesByWeek(weekKey);
    }
}
