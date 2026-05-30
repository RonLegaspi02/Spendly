package com.spendly.app.ui.dashboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.spendly.app.R;
import com.spendly.app.data.model.Expense;

import java.util.ArrayList;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<Expense> expenses = new ArrayList<>();

    public void setExpenses(List<Expense> expenses) {
        this.expenses = expenses;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = expenses.get(position);
        holder.tvCategory.setText(expense.getCategory());
        holder.tvNote.setText(expense.getNote() != null && !expense.getNote().isEmpty()
                ? expense.getNote() : expense.getCategory());
        holder.tvAmount.setText(String.format("₱%.0f", expense.getAmount()));

        switch (expense.getCategory()) {
            case "Food":
                holder.ivIcon.setImageResource(R.drawable.ic_food);
                holder.ivIcon.setBackgroundResource(R.drawable.bg_icon_food);
                break;
            case "Transport":
                holder.ivIcon.setImageResource(R.drawable.ic_transport);
                holder.ivIcon.setBackgroundResource(R.drawable.bg_icon_transport);
                break;
            case "School":
                holder.ivIcon.setImageResource(R.drawable.ic_school);
                holder.ivIcon.setBackgroundResource(R.drawable.bg_icon_school);
                break;
            default:
                holder.ivIcon.setImageResource(R.drawable.ic_others);
                holder.ivIcon.setBackgroundResource(R.drawable.bg_icon_others);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return expenses.size();
    }

    static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvCategory, tvNote, tvAmount;

        ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.iv_expense_icon);
            tvCategory = itemView.findViewById(R.id.tv_expense_category);
            tvNote = itemView.findViewById(R.id.tv_expense_note);
            tvAmount = itemView.findViewById(R.id.tv_expense_amount);
        }
    }
}
