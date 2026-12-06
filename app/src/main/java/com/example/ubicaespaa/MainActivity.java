package com.example.ubicaespaa;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declaración de los elementos y las preferencias del usuario
    private EditText etNombreUsu;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Relacionar los elementos del XML con el código Java
        etNombreUsu = findViewById(R.id.etNombre);
        prefs = getSharedPreferences("UbicaPrefs", Context.MODE_PRIVATE);

        // Recuperar el nombre guardado anteriormente
        recuperarDatos();
    }

    // Método para recuperar los datos guardados del usuario
    private void recuperarDatos() {
        String guardadoNombre = prefs.getString("nombre", "");
        etNombreUsu.setText(guardadoNombre);
    }

    // Comprobar que el usuario ha introducido un nombre y guardarlo
    public boolean comprobarNombre() {
        String nombre = etNombreUsu.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Introduce tu nombre para jugar", Toast.LENGTH_SHORT).show();
            return false;
        }

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("nombre", nombre);
        editor.apply();

        return true;
    }

    // Acceder al modo de juego de España
    public void irModoEspanna(View view) {
        if (comprobarNombre()) {
            Intent intent = new Intent(this, com.example.ubicaespaa.JuegoEspanaActivity.class);
            intent.putExtra("nombreUsuario", etNombreUsu.getText().toString().trim());
            startActivity(intent);
        }
    }

    // Acceder al modo de juego de Andalucía
    public void irModoAndalucia(View view) {
        if (comprobarNombre()) {
            Intent intent = new Intent(this, JuegoAndaluciaActivity.class);
            intent.putExtra("nombreUsuario", etNombreUsu.getText().toString().trim());
            startActivity(intent);
        }
    }
}
