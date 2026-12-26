package com.adspace.dietplanapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.Locale;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        View cardGain = findViewById(R.id.BR);
        View cardLoss = findViewById(R.id.BR2);
        View btnEditProfile = findViewById(R.id.btn_edit_profile);

        cardGain.setOnClickListener(v ->
                startActivity(new Intent(MainActivity3.this, MainActivity4.class)));

        cardLoss.setOnClickListener(v ->
                startActivity(new Intent(MainActivity3.this, MainActivity5.class)));

        btnEditProfile.setOnClickListener(v ->
                startActivity(new Intent(MainActivity3.this, Login1.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshDashboard();
    }

    private void refreshDashboard() {
        TextView tvGreeting = findViewById(R.id.tv_greeting);
        TextView tvBmiVal = findViewById(R.id.tv_bmi_value);
        TextView tvBmiStatus = findViewById(R.id.tv_bmi_status);
        TextView tvWeight = findViewById(R.id.tv_metric_weight);
        TextView tvHeight = findViewById(R.id.tv_metric_height);
        TextView tvAge = findViewById(R.id.tv_metric_age);

        String name = UserPrefs.getFirstName(this);
        if (!name.isEmpty()) {
            tvGreeting.setText("Hi, " + name + "!");
        } else {
            tvGreeting.setText("Welcome back!");
        }

        float weight = UserPrefs.getWeightKg(this);
        float height = UserPrefs.getHeightCm(this);
        int age = UserPrefs.getAge(this);
        float bmi = UserPrefs.calculateBmi(height, weight);

        if (bmi > 0f) {
            tvBmiVal.setText(String.format(Locale.US, "%.1f", bmi));
            tvBmiStatus.setText(UserPrefs.getBmiCategory(bmi));
        } else {
            tvBmiVal.setText("--");
            tvBmiStatus.setText("Set metrics");
        }

        tvWeight.setText(weight > 0f ? trimFloat(weight) + " kg" : "-- kg");
        tvHeight.setText(height > 0f ? trimFloat(height) + " cm" : "-- cm");
        tvAge.setText(age > 0 ? age + " yrs" : "-- yrs");

        int gainDone = UserPrefs.getCompletedDaysCount(this, DietPlanData.PLAN_GAIN);
        int lossDone = UserPrefs.getCompletedDaysCount(this, DietPlanData.PLAN_LOSS);

        LinearProgressIndicator pGain = findViewById(R.id.progress_gain_hub);
        TextView tvGainProgress = findViewById(R.id.tv_gain_progress);
        pGain.setProgress(gainDone, true);
        tvGainProgress.setText(gainDone + "/7 days");

        LinearProgressIndicator pLoss = findViewById(R.id.progress_loss_hub);
        TextView tvLossProgress = findViewById(R.id.tv_loss_progress);
        pLoss.setProgress(lossDone, true);
        tvLossProgress.setText(lossDone + "/7 days");
    }

    private static String trimFloat(float v) {
        return (v == Math.floor(v)) ? String.valueOf((int) v) : String.format(Locale.US, "%.1f", v);
    }
}
