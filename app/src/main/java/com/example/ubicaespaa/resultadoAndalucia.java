package com.example.ubicaespaa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class resultadoAndalucia extends AppCompatActivity {

    TextView txtResultadoFinalAndalucia;
    Button btnVolverInicioAndalucia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado_andalucia);

        // Relacionar los elementos del XML con el código Java
        txtResultadoFinalAndalucia = findViewById(R.id.txtResultadoFinalAndalucia);
        btnVolverInicioAndalucia = findViewById(R.id.btnVolverInicioAndalucia);

        // Recoger los datos enviados desde el juego
        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            String nombre = extras.getString("EXTRA_NOMBRE");
            int aciertos = extras.getInt("EXTRA_ACIERTOS");

            // Mostrar el nombre del jugador y su puntuación final
            String mensaje = nombre + ", has acertado " + aciertos + " de 8 provincias.";
            txtResultadoFinalAndalucia.setText(mensaje);
        }

        // Configuración del botón para volver a la pantalla principal
        btnVolverInicioAndalucia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(resultadoAndalucia.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
