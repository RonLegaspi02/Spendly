package com.spendly.app.ui.welcome;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;

import androidx.appcompat.app.AppCompatActivity;

import com.spendly.app.databinding.ActivityWelcomeBinding;
import com.spendly.app.ui.dashboard.DashboardActivity;

public class WelcomeActivity extends AppCompatActivity {

    private ActivityWelcomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWelcomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) getSupportActionBar().hide();

        startCoinAnimations();

        binding.btnGetStarted.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });

        binding.btnLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
        });
    }

    private void startCoinAnimations() {
        animateCoin(binding.coin1, -30, -200, 0f, 1f, 1200);
        animateCoin(binding.coin2, 60, -150, 0f, 1f, 1500);
        animateCoin(binding.coin3, -80, -100, 0f, 1f, 1000);
        animateCoin(binding.coin4, 100, -250, 0f, 1f, 1800);
    }

    private void animateCoin(android.view.View view, float dx, float dy, float fromAlpha, float toAlpha, long duration) {
        AnimationSet set = new AnimationSet(true);

        TranslateAnimation translate = new TranslateAnimation(0, dx, 0, dy);
        translate.setDuration(duration);
        translate.setRepeatMode(Animation.REVERSE);
        translate.setRepeatCount(Animation.INFINITE);

        RotateAnimation rotate = new RotateAnimation(0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotate.setDuration(duration * 2);
        rotate.setRepeatCount(Animation.INFINITE);

        set.addAnimation(translate);
        set.addAnimation(rotate);
        view.startAnimation(set);
    }
}
