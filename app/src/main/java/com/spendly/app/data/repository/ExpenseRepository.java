package com.spendly.app.data.repository;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import com.spendly.app.data.db.ExpenseDao;
import com.spendly.app.data.db.SpendlyDatabase;
import com.spendly.app.data.model.Expense;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExpenseRepository {

    private final ExpenseDao expenseDao;
    private final ExecutorService executorService;

    public ExpenseRepository(Application application) {
        SpendlyDatabase db = SpendlyDatabase.getInstance(application);
        expenseDao = db.expenseDao();
        executorService = Executors.newFixedThreadPool(2);
    }

    public void insert(Expense expense) {
        executorService.execute(() -> expenseDao.insert(expense));
    }

    public void delete(Expense expense) {
        executorService.execute(() -> expenseDao.delete(expense));
    }

    public LiveData<List<Expense>> getAllExpenses() {
        return expenseDao.getAllExpenses();
    }

    public LiveData<List<Expense>> getRecentExpenses() {
        return expenseDao.getRecentExpenses();
    }

    public LiveData<List<Expense>> getExpensesByWeek(String weekKey) {
        return expenseDao.getExpensesByWeek(weekKey);
    }

    public LiveData<Double> getTotalByWeek(String weekKey) {
        return expenseDao.getTotalByWeek(weekKey);
    }

    public LiveData<Double> getTotalByWeekAndCategory(String weekKey, String category) {
        return expenseDao.getTotalByWeekAndCategory(weekKey, category);
    }

    public Double getDailyTotal(String weekKey, long dayStart, long dayEnd) {
        try {
            return executorService.submit(() ->
                expenseDao.getDailyTotal(weekKey, dayStart, dayEnd)
            ).get();
        } catch (Exception e) {
            return 0.0;
        }
    }
}
