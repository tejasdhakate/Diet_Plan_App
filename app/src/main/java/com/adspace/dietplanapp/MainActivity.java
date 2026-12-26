package com.adspace.dietplanapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View btnStart = findViewById(R.id.button);
        View btnSkip = findViewById(R.id.btn_skip_to_plans);

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, Login1.class);
            startActivity(intent);
        });

        if (UserPrefs.isRegistered(this)) {
            btnSkip.setVisibility(View.VISIBLE);
            btnSkip.setOnClickListener(v -> {
                Intent intent = new Intent(this, MainActivity3.class);
                startActivity(intent);
            });
        }
    }
}
