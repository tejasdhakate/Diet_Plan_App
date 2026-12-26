package com.adspace.dietplanapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class Log2 extends AppCompatActivity {

    private TextInputEditText etAge;
    private TextInputEditText etHeight;
    private TextInputEditText etWeight;
    private TextInputEditText etPhone;
    private TextView tvBmiValue;
    private TextView tvBmiStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log2);

        View btnBack = findViewById(R.id.btn_back_log2);
        btnBack.setOnClickListener(v -> finish());

        etAge = findViewById(R.id.et_age);
        etHeight = findViewById(R.id.et_height);
        etWeight = findViewById(R.id.et_weight);
        etPhone = findViewById(R.id.editTextPhone);
        tvBmiValue = findViewById(R.id.tv_bmi_preview_value);
        tvBmiStatus = findViewById(R.id.tv_bmi_preview_status);
        View btnRegister = findViewById(R.id.bsw2);

        // Pre-fill existing values
        int savedAge = UserPrefs.getAge(this);
        float savedHeight = UserPrefs.getHeightCm(this);
        float savedWeight = UserPrefs.getWeightKg(this);
        String savedPhone = UserPrefs.getPhone(this);
        if (savedAge > 0) etAge.setText(String.valueOf(savedAge));
        if (savedHeight > 0f) etHeight.setText(trimFloat(savedHeight));
        if (savedWeight > 0f) etWeight.setText(trimFloat(savedWeight));
        if (!savedPhone.isEmpty()) etPhone.setText(savedPhone);

        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) { updateBmiPreview(); }
        };
        etHeight.addTextChangedListener(watcher);
        etWeight.addTextChangedListener(watcher);
        updateBmiPreview();

        btnRegister.setOnClickListener(v -> {
            int age = parseInt(etAge);
            float height = parseFloat(etHeight);
            float weight = parseFloat(etWeight);
            String phone = etPhone.getText() != null ? etPhone.getText().toString().trim() : "";

            if (age <= 0 || age > 120) {
                etAge.setError("Enter a valid age");
                etAge.requestFocus();
                return;
            }
            if (height < 50f || height > 260f) {
                etHeight.setError("Enter height in cm (e.g. 170)");
                etHeight.requestFocus();
                return;
            }
            if (weight < 15f || weight > 300f) {
                etWeight.setError("Enter weight in kg (e.g. 65)");
                etWeight.requestFocus();
                return;
            }

            UserPrefs.saveMetrics(this, age, height, weight, phone);
            Intent intent = new Intent(this, MainActivity3.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void updateBmiPreview() {
        float h = parseFloat(etHeight);
        float w = parseFloat(etWeight);
        float bmi = UserPrefs.calculateBmi(h, w);
        if (bmi > 0f) {
            tvBmiValue.setText(String.format(Locale.US, "%.1f", bmi));
            tvBmiStatus.setText("Category: " + UserPrefs.getBmiCategory(bmi));
        } else {
            tvBmiValue.setText("--");
            tvBmiStatus.setText("Enter height & weight");
        }
    }

    private static int parseInt(TextInputEditText et) {
        try {
            String s = et.getText() != null ? et.getText().toString().trim() : "";
            return s.isEmpty() ? 0 : Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static float parseFloat(TextInputEditText et) {
        try {
            String s = et.getText() != null ? et.getText().toString().trim() : "";
            return s.isEmpty() ? 0f : Float.parseFloat(s);
        } catch (NumberFormatException e) {
            return 0f;
        }
    }

    private static String trimFloat(float v) {
        return (v == Math.floor(v)) ? String.valueOf((int) v) : String.format(Locale.US, "%.1f", v);
    }
}
