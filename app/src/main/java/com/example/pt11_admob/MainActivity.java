package com.example.pt11_admob;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.MobileAds;

public class MainActivity extends AppCompatActivity {

    private Button btnBanner, btnInterstitial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBanner = findViewById(R.id.btnBanner);
        btnInterstitial = findViewById(R.id.btnInterstitial);

        new Thread(() -> {
            MobileAds.initialize(this, initializationStatus -> {});
        }).start();

        btnBanner.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Banner.class)));
        btnInterstitial.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Interstitial.class)));
    }
}