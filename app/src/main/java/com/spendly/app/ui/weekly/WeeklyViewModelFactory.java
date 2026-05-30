package com.spendly.app.ui.weekly;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class WeeklyViewModelFactory implements ViewModelProvider.Factory {

    private final Application application;

    public WeeklyViewModelFactory(Application application) {
        this.application = application;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(WeeklyViewModel.class)) {
            return (T) new WeeklyViewModel(application);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
