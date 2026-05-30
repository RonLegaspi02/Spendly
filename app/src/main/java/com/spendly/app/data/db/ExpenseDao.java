package com.spendly.app.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;

import com.spendly.app.data.model.Expense;

import java.util.List;

@Dao
public interface ExpenseDao {

    @Insert
    void insert(Expense expense);

    @Delete
    void delete(Expense expense);

    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    LiveData<List<Expense>> getAllExpenses();

    @Query("SELECT * FROM expenses ORDER BY timestamp DESC LIMIT 10")
    LiveData<List<Expense>> getRecentExpenses();

    @Query("SELECT * FROM expenses WHERE weekKey = :weekKey ORDER BY timestamp DESC")
    LiveData<List<Expense>> getExpensesByWeek(String weekKey);

    @Query("SELECT SUM(amount) FROM expenses WHERE weekKey = :weekKey")
    LiveData<Double> getTotalByWeek(String weekKey);

    @Query("SELECT SUM(amount) FROM expenses WHERE weekKey = :weekKey AND category = :category")
    LiveData<Double> getTotalByWeekAndCategory(String weekKey, String category);

    @Query("SELECT SUM(amount) FROM expenses WHERE weekKey = :weekKey AND timestamp >= :dayStart AND timestamp < :dayEnd")
    Double getDailyTotal(String weekKey, long dayStart, long dayEnd);
}
