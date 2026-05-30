package com.spendly.app.ui.addexpense;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.spendly.app.R;
import com.spendly.app.data.db.SpendlyDatabase;
import com.spendly.app.data.model.Expense;
import com.spendly.app.data.repository.ExpenseRepository;
import com.spendly.app.databinding.ActivityAddExpenseBinding;
import com.spendly.app.util.WeekUtil;

import java.util.concurrent.Executors;

public class AddExpenseActivity extends AppCompatActivity {

    private ActivityAddExpenseBinding binding;
    private ExpenseRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddExpenseBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        repository = new ExpenseRepository(getApplication());

        setupCategorySpinner();

        // Pre-select category if passed from dashboard
        String preCategory = getIntent().getStringExtra("category");
        if (preCategory != null) {
            String[] categories = getResources().getStringArray(R.array.expense_categories);
            for (int i = 0; i < categories.length; i++) {
                if (categories[i].equals(preCategory)) {
                    binding.spinnerCategory.setSelection(i);
                    break;
                }
            }
        }

        binding.btnBack.setOnClickListener(v -> finish());

        binding.btnSaveExpense.setOnClickListener(v -> saveExpense());
    }

    private void setupCategorySpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.expense_categories,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(adapter);
    }

    private void saveExpense() {
        String amountStr = binding.etAmount.getText().toString().trim();
        String note = binding.etNote.getText().toString().trim();
        String category = binding.spinnerCategory.getSelectedItem().toString();

        if (amountStr.isEmpty()) {
            binding.etAmount.setError("Please enter an amount");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                binding.etAmount.setError("Amount must be greater than 0");
                return;
            }
        } catch (NumberFormatException e) {
            binding.etAmount.setError("Invalid amount");
            return;
        }

        long now = System.currentTimeMillis();
        String weekKey = WeekUtil.getCurrentWeekKey();

        Expense expense = new Expense(amount, category, note, now, weekKey);
        repository.insert(expense);

        Toast.makeText(this, "Expense saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
