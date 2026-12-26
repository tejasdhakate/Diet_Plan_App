package com.adspace.dietplanapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan_days);
    }

    @Override
    protected void onResume() {
        super.onResume();
        PlanDaysHelper.render(this, DietPlanData.PLAN_GAIN);
    }
}
