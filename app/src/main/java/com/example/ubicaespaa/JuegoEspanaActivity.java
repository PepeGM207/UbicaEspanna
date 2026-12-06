package com.example.ubicaespaa;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ubicaespaa.R;

import java.util.ArrayList;
import java.util.Collections;

public class JuegoEspanaActivity extends AppCompatActivity {

    // Declaración de los elementos de la pantalla
    TextView txtJugadorEspana, txtProgresoEspana, txtPreguntaEspana, txtResultadoEspana;
    ImageView imgComunidadEspana;

    // Declaración de los botones de las comunidades y del himno
    Button btnGalicia, btnAsturias, btnCantabria, btnPaisVasco, btnNavarra;
    Button btnLaRioja, btnAragon, btnCataluna, btnCastillaLeon, btnMadrid;
    Button btnExtremadura, btnCastillaMancha, btnValencia, btnMurcia, btnAndaluciaEsp;
    Button btnCeuta, btnMelilla, btnBaleares, btnCanarias, btnHimnoEspana;

    // Lista de comunidades y ciudades autónomas
    String[] comunidades = {"Galicia", "Asturias", "Cantabria", "País Vasco", "Navarra", "La Rioja", "Aragón", "Cataluña", "Castilla y León", "Madrid", "Extremadura", "Castilla-La Mancha", "Comunidad Valenciana", "Murcia", "Andalucía", "Ceuta", "Melilla", "Islas Baleares", "Canarias"};

    // Descripciones que aparecen en cada pregunta
    String[] descripciones = {
            "Situada en el noroeste de España, destaca por sus paisajes verdes, sus rías y el Camino de Santiago.",
            "Conocida por sus montañas, sus playas y los Picos de Europa.",
            "Comunidad costera del norte famosa por sus paisajes verdes y sus cuevas prehistóricas.",
            "Situada en el norte, destaca por su cultura, su gastronomía y ciudades como Bilbao y San Sebastián.",
            "Comunidad del norte conocida por sus fiestas de San Fermín y su capital, Pamplona.",
            "Pequeña comunidad del norte famosa por sus viñedos y sus vinos.",
            "Comunidad del noreste cuya capital es Zaragoza y donde se encuentra la basílica del Pilar.",
            "Famosa por Barcelona, la Sagrada Familia y su cultura propia.",
            "La comunidad más extensa de España, conocida por sus castillos y ciudades históricas.",
            "Comunidad uniprovincial cuya capital es lleva el mismo nombre, donde se encuentra la capital de España.",
            "Situada al oeste, destaca por sus dehesas y ciudades históricas como Mérida y Cáceres.",
            "Comunidad del centro de España conocida por sus molinos de viento y la obra de Don Quijote.",
            "Situada en la costa mediterránea, destaca por sus playas y las Fallas.",
            "Comunidad del sureste famosa por su huerta y por la ciudad de Cartagena.",
            "Comunidad del sur conocida por sus playas, el flamenco y ciudades como Sevilla y Granada.",
            "Ciudad autónoma situada en el norte de África, conocida por sus murallas reales.",
            "Ciudad autónoma situada en el norte de África, conocida por su patrimonio modernista.",
            "Archipiélago del mar Mediterráneo famoso por sus playas y su turismo.",
            "Archipiélago del océano Atlántico conocido por su clima suave y sus paisajes volcánicos."
    };

    // Imágenes correspondientes a cada comunidad
    int[] imagenes = {
            R.drawable.comunidad_galicia, R.drawable.comunidad_asturias, R.drawable.comunidad_cantabria,
            R.drawable.comunidad_paisvasco, R.drawable.comunidad_navarra, R.drawable.comunidad_larioja,
            R.drawable.comunidad_aragon, R.drawable.comunidad_cataluna, R.drawable.comunidad_castillaleon,
            R.drawable.comunidad_madrid, R.drawable.comunidad_extremadura, R.drawable.comunidad_castillalamancha,
            R.drawable.comunidad_valencia, R.drawable.comunidad_murcia, R.drawable.comunidad_andalucia,
            R.drawable.comunidad_ceuta, R.drawable.comunidad_melilla, R.drawable.comunidad_baleares,
            R.drawable.comunidad_canarias
    };

    // Audios de los himnos correspondientes a cada comunidad
    int[] himnos = {
            R.raw.himno_galicia, R.raw.himno_asturias, R.raw.himno_cantabria, R.raw.himno_paisvasco,
            R.raw.himno_navarra, R.raw.himno_larioja, R.raw.himno_aragon, R.raw.himno_cataluna,
            R.raw.himno_castillaleon, R.raw.himno_madrid, R.raw.himno_extremadura, R.raw.himno_castillalamancha,
            R.raw.himno_valencia, R.raw.himno_murcia, R.raw.himno_andalucia, R.raw.himno_ceuta,
            R.raw.himno_melilla, R.raw.himno_baleares, R.raw.himno_canarias
    };

    // Variables para controlar el orden de las preguntas, los puntos y el reproductor
    ArrayList<Integer> orden;
    int indice = 0;
    int puntos = 0;
    String nombre;
    boolean bloqueado = false;
    MediaPlayer reproductor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_espana);

        // Relacionar los elementos del XML con el código
        txtJugadorEspana = findViewById(R.id.txtJugadorEspana);
        txtProgresoEspana = findViewById(R.id.txtProgresoEspana);
        txtPreguntaEspana = findViewById(R.id.txtPreguntaEspana);
        txtResultadoEspana = findViewById(R.id.txtResultadoEspana);
        imgComunidadEspana = findViewById(R.id.imgComunidadEspana);

        // Relacionar los botones del mapa con el código
        btnGalicia = findViewById(R.id.btnGalicia);
        btnAsturias = findViewById(R.id.btnAsturias);
        btnCantabria = findViewById(R.id.btnCantabria);
        btnPaisVasco = findViewById(R.id.btnPaisVasco);
        btnNavarra = findViewById(R.id.btnNavarra);
        btnLaRioja = findViewById(R.id.btnLaRioja);
        btnAragon = findViewById(R.id.btnAragon);
        btnCataluna = findViewById(R.id.btnCataluna);
        btnCastillaLeon = findViewById(R.id.btnCastillaLeon);
        btnMadrid = findViewById(R.id.btnMadrid);
        btnExtremadura = findViewById(R.id.btnExtremadura);
        btnCastillaMancha = findViewById(R.id.btnCastillaMancha);
        btnValencia = findViewById(R.id.btnValencia);
        btnMurcia = findViewById(R.id.btnMurcia);
        btnAndaluciaEsp = findViewById(R.id.btnAndaluciaEsp);
        btnCeuta = findViewById(R.id.btnCeuta);
        btnMelilla = findViewById(R.id.btnMelilla);
        btnBaleares = findViewById(R.id.btnBaleares);
        btnCanarias = findViewById(R.id.btnCanarias);
        btnHimnoEspana = findViewById(R.id.btnHimnoEspana);

        // Recoger el nombre del jugador enviado desde la pantalla principal
        nombre = getIntent().getStringExtra("nombreUsuario");

        if (nombre != null) {
            txtJugadorEspana.setText("Jugador: " + nombre);
        }

        // Crear y mezclar el orden de las preguntas
        orden = new ArrayList<>();

        for (int i = 0; i < comunidades.length; i++) {
            orden.add(i);
        }

        Collections.shuffle(orden);

        cargarPregunta();

        // Configuración de los botones para seleccionar cada comunidad
        btnGalicia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(0);
            }
        });

        btnAsturias.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(1);
            }
        });

        btnCantabria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(2);
            }
        });

        btnPaisVasco.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(3);
            }
        });

        btnNavarra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(4);
            }
        });

        btnLaRioja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(5);
            }
        });

        btnAragon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(6);
            }
        });

        btnCataluna.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(7);
            }
        });

        btnCastillaLeon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(8);
            }
        });

        btnMadrid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(9);
            }
        });

        btnExtremadura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(10);
            }
        });

        btnCastillaMancha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(11);
            }
        });

        btnValencia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(12);
            }
        });

        btnMurcia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(13);
            }
        });

        btnAndaluciaEsp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(14);
            }
        });

        btnCeuta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(15);
            }
        });

        btnMelilla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(16);
            }
        });

        btnBaleares.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(17);
            }
        });

        btnCanarias.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                comprobar(18);
            }
        });

        // Configuración del botón para reproducir el himno de la pregunta actual
        btnHimnoEspana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reproducirHimno();
            }
        });
    }

    // Método para cargar la pregunta y mostrar su información
    public void cargarPregunta() {
        bloqueado = false;

        int pos = orden.get(indice);

        txtProgresoEspana.setText("Pregunta " + (indice + 1) + "/19       Puntos: " + puntos);
        txtPreguntaEspana.setText(descripciones[pos]);
        imgComunidadEspana.setImageResource(imagenes[pos]);
        txtResultadoEspana.setText("Selecciona una comunidad en el mapa");
    }

    // Método para reproducir el himno de la comunidad de la pregunta actual
    public void reproducirHimno() {
        if (reproductor != null) {
            reproductor.stop();
            reproductor.release();
            reproductor = null;
        }

        int posicion = orden.get(indice);

        reproductor = MediaPlayer.create(this, himnos[posicion]);

        if (reproductor != null) {
            reproductor.start();
        } else {
            Toast.makeText(this, "No se pudo reproducir el himno", Toast.LENGTH_SHORT).show();
        }
    }

    // Método para comprobar la respuesta y actualizar la puntuación
    public void comprobar(int seleccion) {
        if (bloqueado) return;

        bloqueado = true;

        int correcta = orden.get(indice);

        if (seleccion == correcta) {
            puntos++;
            Toast.makeText(this, "¡Correcto! Es " + comunidades[correcta], Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error. Era " + comunidades[correcta], Toast.LENGTH_SHORT).show();
        }

        // Detener y liberar el audio antes de pasar a la siguiente pregunta
        if (reproductor != null) {
            reproductor.stop();
            reproductor.release();
            reproductor = null;
        }

        indice++;

        // Pasar a la siguiente pregunta o mostrar el resultado final
        if (indice < comunidades.length) {
            cargarPregunta();
        } else {
            Intent intent = new Intent(JuegoEspanaActivity.this, resultadoEspana.class);
            intent.putExtra("EXTRA_NOMBRE", nombre);
            intent.putExtra("EXTRA_ACIERTOS", puntos);
            startActivity(intent);
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Liberar el reproductor al cerrar la pantalla
        if (reproductor != null) {
            reproductor.release();
            reproductor = null;
        }
    }
}
