package com.spendly.app.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.spendly.app.data.model.Expense;

@Database(entities = {Expense.class}, version = 1, exportSchema = false)
public abstract class SpendlyDatabase extends RoomDatabase {

    private static SpendlyDatabase instance;

    public abstract ExpenseDao expenseDao();

    public static synchronized SpendlyDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    SpendlyDatabase.class,
                    "spendly_database"
            ).fallbackToDestructiveMigration().build();
        }
        return instance;
    }
}
