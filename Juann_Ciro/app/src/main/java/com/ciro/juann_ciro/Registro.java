package com.ciro.juann_ciro;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

// Pantalla de registro de usuario: formulario de datos y enlace de vuelta al login.
public class Registro extends AppCompatActivity {

    Button btnRegistrar;

    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Dibuja el contenido detrás de la barra de estado y la de navegación.
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_registro);

        // Suma un padding del tamaño de las barras del sistema para que no tapen el formulario.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        // Conecta las variables con las vistas del layout por su id.
        btnRegistrar = findViewById(R.id.btnRegistrar);
        tvLogin = findViewById(R.id.tvIrLogin);

        // Toast muestra un mensaje corto que desaparece solo.
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(Registro.this, "Registro Exitoso", Toast.LENGTH_SHORT).show();
            }
        });

        // finish cierra esta pantalla y deja ver la que estaba debajo, que es el login.
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
