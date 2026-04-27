package com.example.amobileappforreportingandtrackingcampusissues;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TextView tvPhone = findViewById(R.id.tvSummaryPhone);
        TextView tvDesc = findViewById(R.id.tvSummaryDesc);
        TextView tvLocation = findViewById(R.id.tvSummaryLocation);
        ImageView ivPhoto = findViewById(R.id.ivSummaryPhoto);
        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnSubmit = findViewById(R.id.btnFinalSubmit);

        // Get data from Intent
        Intent intent = getIntent();
        String phone = intent.getStringExtra("phone");
        String desc = intent.getStringExtra("desc");
        String location = intent.getStringExtra("location");
        String photoUriString = intent.getStringExtra("photoUri");

        tvPhone.setText(phone);
        tvDesc.setText(desc);
        tvLocation.setText(location != null && !location.isEmpty() ? location : "Not specified");

        if (photoUriString != null) {
            ivPhoto.setImageURI(Uri.parse(photoUriString));
        }

        btnEdit.setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> {
            // Redirect to Activity 4: SuccessActivity
            Intent successIntent = new Intent(this, SuccessActivity.class);
            startActivity(successIntent);
        });
    }
}
