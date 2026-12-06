
package com.example.ubicaespaa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class JuegoAndaluciaActivity extends AppCompatActivity {

    // Declaración de los elementos de la pantalla
    TextView txtJugadorAndalucia, txtProgresoAndalucia;
    TextView txtPreguntaAndalucia, txtResultadoAndalucia;
    ImageView imgCapitalAndalucia;

    // Declaración de los botones de las ocho provincias
    Button btnHuelva, btnSevilla, btnCadiz, btnCordoba;
    Button btnMalaga, btnJaen, btnGranada, btnAlmeria;

    // Lista de las provincias de Andalucía
    String[] provincias = {
            "Huelva", "Sevilla", "Cádiz", "Córdoba",
            "Málaga", "Jaén", "Granada", "Almería"
    };

    // Descripciones que aparecen en cada pregunta
    String[] descripciones = {
            "Provincia costera situada al oeste de Andalucía, conocida por el Parque Nacional de Doñana, El Rocío y la Gruta de las Maravillas.",
            "Provincia que alberga la capital de Andalucía, conocida por la Giralda, la Torre del Oro y la Plaza de España.",
            "Provincia famosa por sus playas, sus pueblos blancos y su carnaval.",
            "Provincia conocida por su Mezquita-Catedral y su casco histórico.",
            "Provincia costera reconocida por sus playas, la Costa del Sol y su gastronomía.",
            "Provincia conocida por sus extensos campos de olivos y sus castillos.",
            "Provincia famosa por la Alhambra, el Generalife y Sierra Nevada.",
            "Provincia situada al este de Andalucía, conocida por sus playas, el Parque Natural de Cabo de Gata y el desierto de Tabernas."
    };

    // Imágenes correspondientes a las capitales de cada provincia
    int[] imagenes = {
            R.drawable.capital_huelva,
            R.drawable.capital_sevilla,
            R.drawable.capital_cadiz,
            R.drawable.capital_cordoba,
            R.drawable.capital_malaga,
            R.drawable.capital_jaen,
            R.drawable.capital_granada,
            R.drawable.capital_almeria
    };

    // Variables para controlar las preguntas y la puntuación
    ArrayList<Integer> orden;
    int indice = 0;
    int puntos = 0;
    String nombre;
    boolean bloqueado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_andalucia);

        // Relacionar los elementos del XML con el código Java
        txtJugadorAndalucia = findViewById(R.id.txtJugadorAndalucia);
        txtProgresoAndalucia = findViewById(R.id.txtProgresoAndalucia);
        txtPreguntaAndalucia = findViewById(R.id.txtPreguntaAndalucia);
        txtResultadoAndalucia = findViewById(R.id.txtResultadoAndalucia);
        imgCapitalAndalucia = findViewById(R.id.imgCapitalAndalucia);

        // Relacionar los botones del mapa con el código Java
        btnHuelva = findViewById(R.id.btnHuelva);
        btnSevilla = findViewById(R.id.btnSevilla);
        btnCadiz = findViewById(R.id.btnCadiz);
        btnCordoba = findViewById(R.id.btnCordoba);
        btnMalaga = findViewById(R.id.btnMalaga);
        btnJaen = findViewById(R.id.btnJaen);
        btnGranada = findViewById(R.id.btnGranada);
        btnAlmeria = findViewById(R.id.btnAlmeria);

        // Recoger el nombre del jugador enviado desde la pantalla principal
        nombre = getIntent().getStringExtra("nombreUsuario");

        if (nombre != null) {
            txtJugadorAndalucia.setText("Jugador: " + nombre);
        }

        // Crear y mezclar el orden de las preguntas
        orden = new ArrayList<>();

        for (int i = 0; i < provincias.length; i++) {
            orden.add(i);
        }

        Collections.shuffle(orden);

        cargarPregunta();

        // Configuración de los botones para seleccionar cada provincia
        btnHuelva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(0);
            }
        });

        btnSevilla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(1);
            }
        });

        btnCadiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(2);
            }
        });

        btnCordoba.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(3);
            }
        });

        btnMalaga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(4);
            }
        });

        btnJaen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(5);
            }
        });

        btnGranada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(6);
            }
        });

        btnAlmeria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(7);
            }
        });
    }

    // Método para cargar la pregunta y mostrar su información
    public void cargarPregunta() {
        bloqueado = false;

        int pos = orden.get(indice);

        txtProgresoAndalucia.setText(
                "Pregunta " + (indice + 1) + "/8       Puntos: " + puntos
        );

        txtPreguntaAndalucia.setText(descripciones[pos]);
        imgCapitalAndalucia.setImageResource(imagenes[pos]);
        txtResultadoAndalucia.setText("Selecciona una provincia en el mapa");
    }

    // Método para comprobar la respuesta y actualizar la puntuación
    public void comprobar(int seleccion) {

        if (bloqueado) return;

        bloqueado = true;

        int correcta = orden.get(indice);

        if (seleccion == correcta) {
            puntos++;
            txtResultadoAndalucia.setText("¡Correcto! Es " + provincias[correcta]);

            Toast.makeText(
                    this,
                    "¡Correcto! Es " + provincias[correcta],
                    Toast.LENGTH_SHORT
            ).show();

        } else {
            txtResultadoAndalucia.setText("Incorrecto. Era " + provincias[correcta]);

            Toast.makeText(
                    this,
                    "Error. Era " + provincias[correcta],
                    Toast.LENGTH_SHORT
            ).show();
        }

        indice++;

        // Pasar a la siguiente pregunta o mostrar el resultado final
        if (indice < provincias.length) {
            cargarPregunta();

        } else {
            Intent intent = new Intent(
                    JuegoAndaluciaActivity.this,
                    resultadoAndalucia.class
            );

            intent.putExtra("EXTRA_NOMBRE", nombre);
            intent.putExtra("EXTRA_ACIERTOS", puntos);

            startActivity(intent);
            finish();
        }
    }
}
