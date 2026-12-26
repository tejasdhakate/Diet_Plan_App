package com.adspace.dietplanapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class DAYY4 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DayDetailHelper.bind(this, DietPlanData.PLAN_LOSS, 4);
    }
}
