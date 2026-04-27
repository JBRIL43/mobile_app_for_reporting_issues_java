package com.example.amobileappforreportingandtrackingcampusissues;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStartReport = findViewById(R.id.btnStartReport);
        Button btnEn = findViewById(R.id.btnEn);
        Button btnAm = findViewById(R.id.btnAm);

        btnStartReport.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ReportActivity.class);
            startActivity(intent);
        });

        btnEn.setOnClickListener(v -> {
            LocaleListCompat appLocales = LocaleListCompat.forLanguageTags("en");
            AppCompatDelegate.setApplicationLocales(appLocales);
        });

        btnAm.setOnClickListener(v -> {
            LocaleListCompat appLocales = LocaleListCompat.forLanguageTags("am");
            AppCompatDelegate.setApplicationLocales(appLocales);
        });
    }
}
