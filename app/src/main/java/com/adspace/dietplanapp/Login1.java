package com.adspace.dietplanapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class Login1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login1);

        View btnBack = findViewById(R.id.btn_back_login1);
        btnBack.setOnClickListener(v -> finish());

        TextInputEditText etFirst = findViewById(R.id.editTextText3);
        TextInputEditText etLast = findViewById(R.id.editTextText6);
        RadioGroup rgGender = findViewById(R.id.rg_gender);
        View btnNext = findViewById(R.id.bt1);

        // Pre-fill saved profile data if returning to edit
        String savedFirst = UserPrefs.getFirstName(this);
        String savedLast = UserPrefs.getLastName(this);
        String savedGender = UserPrefs.getGender(this);
        if (!savedFirst.isEmpty()) etFirst.setText(savedFirst);
        if (!savedLast.isEmpty()) etLast.setText(savedLast);
        if ("Female".equalsIgnoreCase(savedGender)) {
            ((RadioButton) findViewById(R.id.radioButton2)).setChecked(true);
        } else if ("Other".equalsIgnoreCase(savedGender)) {
            ((RadioButton) findViewById(R.id.radioButtonOther)).setChecked(true);
        } else {
            ((RadioButton) findViewById(R.id.radioButton3)).setChecked(true);
        }

        btnNext.setOnClickListener(v -> {
            String first = etFirst.getText() != null ? etFirst.getText().toString().trim() : "";
            String last = etLast.getText() != null ? etLast.getText().toString().trim() : "";

            if (TextUtils.isEmpty(first)) {
                etFirst.setError("Please enter your first name");
                etFirst.requestFocus();
                return;
            }

            String gender = "Male";
            int checkedId = rgGender.getCheckedRadioButtonId();
            if (checkedId == R.id.radioButton2) {
                gender = "Female";
            } else if (checkedId == R.id.radioButtonOther) {
                gender = "Other";
            }

            UserPrefs.saveIdentity(this, first, last, gender);
            startActivity(new Intent(this, Log2.class));
        });
    }
}
