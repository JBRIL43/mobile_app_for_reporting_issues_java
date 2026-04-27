package com.example.amobileappforreportingandtrackingcampusissues;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.Map;

public class ReportActivity extends AppCompatActivity {

    private EditText phone, description;
    private Button addPhotoBtn, gpsBtn, submitBtn;
    private String selectedLocation = "";
    private Uri selectedPhotoUri = null;

    private FusedLocationProviderClient fusedLocationClient;

    // Permission Launchers
    private final ActivityResultLauncher<String[]> locationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
                Boolean fineLocation = result.get(Manifest.permission.ACCESS_FINE_LOCATION);
                if (fineLocation != null && fineLocation) {
                    fetchLocation();
                } else {
                    Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
                }
            });

    private final ActivityResultLauncher<String> cameraPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    openCamera();
                } else {
                    Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
                }
            });

    // Activity Result Launchers
    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Toast.makeText(this, "Photo captured!", Toast.LENGTH_SHORT).show();
                }
            });

    private final ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedPhotoUri = uri;
                    Toast.makeText(this, "Photo selected!", Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        phone = findViewById(R.id.phone);
        description = findViewById(R.id.description);
        addPhotoBtn = findViewById(R.id.addPhotoBtn);
        gpsBtn = findViewById(R.id.gpsBtn);
        submitBtn = findViewById(R.id.submitBtn);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        addPhotoBtn.setOnClickListener(v -> showPhotoOptions());
        gpsBtn.setOnClickListener(v -> checkLocationPermissions());

        submitBtn.setOnClickListener(v -> {
            String phoneText = phone.getText().toString();
            String descText = description.getText().toString();

            if (phoneText.isEmpty() || descText.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(this, SummaryActivity.class);
                intent.putExtra("phone", phoneText);
                intent.putExtra("desc", descText);
                intent.putExtra("location", selectedLocation);
                if (selectedPhotoUri != null) {
                    intent.putExtra("photoUri", selectedPhotoUri.toString());
                }
                startActivity(intent);
            }
        });
    }

    private void showPhotoOptions() {
        String[] options = {"Take Photo", "Choose from Gallery"};
        new AlertDialog.Builder(this)
                .setTitle("Add Photo")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        checkCameraPermission();
                    } else {
                        galleryLauncher.launch("image/*");
                    }
                }).show();
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(takePictureIntent);
    }

    private void checkLocationPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fetchLocation();
        } else {
            locationPermissionLauncher.launch(new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            });
        }
    }

    private void fetchLocation() {
        try {
            fusedLocationClient.getLastLocation()
                    .addOnSuccessListener(this, location -> {
                        if (location != null) {
                            selectedLocation = "Lat: " + location.getLatitude() + ", Lng: " + location.getLongitude();
                            Toast.makeText(this, "Location detected!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Unable to find location. Is GPS on?", Toast.LENGTH_SHORT).show();
                        }
                    });
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }
}
