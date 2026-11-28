package com.ciro.juann_ciro;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Pantalla que muestra una página web dentro de la app con un WebView.
public class PaginaWeb extends AppCompatActivity {

    WebView wvPagina;
    WebSettings webSettings;

    // SetJavaScriptEnabled se silencia porque la página necesita JavaScript para funcionar.
    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Dibuja el contenido detrás de la barra de estado y la de navegación.
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pagina_web);

        // Suma un padding del tamaño de las barras del sistema para que no tapen la página.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        // Busca el WebView del layout y toma su configuración.
        wvPagina = findViewById(R.id.wvPagina);
        webSettings = wvPagina.getSettings();

        // JavaScript y DomStorage hacen falta para que páginas como GitHub carguen completas.
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        wvPagina.loadUrl("https://github.com/MultyPower23/Tecnica");

        // WebViewClient hace que los enlaces se abran dentro de la app y no en el navegador.
        wvPagina.setWebViewClient(new WebViewClient());
    }

    // El botón atrás navega hacia atrás en la página antes de cerrar la pantalla.
    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        if (wvPagina.canGoBack()) {
            wvPagina.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
