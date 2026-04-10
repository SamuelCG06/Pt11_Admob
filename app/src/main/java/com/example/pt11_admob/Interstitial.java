package com.example.pt11_admob;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class Interstitial extends AppCompatActivity {

    private InterstitialAd anunciIntersticial;
    private final String msg = "ActivitatIntersticial";
    private final String adID = "ca-app-pub-3940256099942544/1033173712";

    private TextView estatTxT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_interstitial);

        estatTxT = findViewById(R.id.tvInterstitial);

        carregarInterstitial();
    }

    private void carregarInterstitial() {
        AdRequest adRequest = new AdRequest.Builder().build();

        InterstitialAd.load(this, adID, adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        Log.d(msg, "L'anunci s'ha carregat.");
                        anunciIntersticial = interstitialAd;
                        estatTxT.setText("Anunci carregat. Mostrant...");

                        configurarAnunci();
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        Log.d(msg, loadAdError.getMessage());
                        anunciIntersticial = null;
                        estatTxT.setText("Error en carregar l'anunci.");
                        Toast.makeText(Interstitial.this, "Error de càrrega", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void configurarAnunci() {
        if (anunciIntersticial != null) {

            anunciIntersticial.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    Log.d(msg, "L'anunci s'ha tancat.");
                    anunciIntersticial = null;

                    finish();
                }

                @Override
                public void onAdFailedToShowFullScreenContent(AdError adError) {
                    Log.d(msg, "L'anunci ha fallat en mostrar-se.");
                    anunciIntersticial = null;
                }

                @Override
                public void onAdShowedFullScreenContent() {
                    Log.d(msg, "L'anunci s'ha mostrat.");
                }
            });

            anunciIntersticial.show(this);
        } else {
            Log.d(msg, "L'anunci interstitial encara s'està carregant.");
        }
    }
}