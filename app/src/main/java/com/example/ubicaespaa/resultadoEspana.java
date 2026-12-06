package com.example.ubicaespaa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ubicaespaa.MainActivity;
import com.example.ubicaespaa.R;

public class resultadoEspana extends AppCompatActivity {

    TextView txtResultadoFinalEspana;
    Button btnVolverInicioEspana;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado_espana);

        // Relacionar los elementos del XML con el código Java
        txtResultadoFinalEspana = findViewById(R.id.txtResultadoFinalEspana);
        btnVolverInicioEspana = findViewById(R.id.btnVolverInicioEspana);

        // Recoger los datos enviados desde el juego
        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            String nombre = extras.getString("EXTRA_NOMBRE");
            int aciertos = extras.getInt("EXTRA_ACIERTOS");

            // Mostrar el nombre del jugador y su puntuación final
            String mensaje = nombre + ", has acertado " + aciertos + " de 19 comunidades y ciudades autónomas.";
            txtResultadoFinalEspana.setText(mensaje);
        }

        // Configuración del botón para volver a la pantalla principal
        btnVolverInicioEspana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(resultadoEspana.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
