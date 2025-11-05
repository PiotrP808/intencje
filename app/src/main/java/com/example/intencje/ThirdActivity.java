package com.example.intencje;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {

    private Button btnStart, btnStop;
    private TextView tvSzer, tvDlug;
    private LocationManager locManager;
    private LocationListener listener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        tvSzer = findViewById(R.id.tvSzer);
        tvDlug = findViewById(R.id.tvDlug);

        locManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        listener = new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                String szer = String.valueOf(location.getLatitude());
                String dlug = String.valueOf(location.getLongitude());

                tvSzer.setText("Szerokość: " + szer);
                tvDlug.setText("Długość: " + dlug);
            }
        };


        btnStart.setOnClickListener(v -> {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED &&
                    ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                            != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
                return;
            }
            locManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 2000, 1, listener);
            btnStart.setEnabled(false);
            btnStop.setEnabled(true);
        });


        btnStop.setOnClickListener(v -> {
            locManager.removeUpdates(listener);
            btnStart.setEnabled(true);
            btnStop.setEnabled(false);
        });


        btnStop.setEnabled(false);
    }
}
