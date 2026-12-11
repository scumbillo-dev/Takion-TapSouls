package com.takion.tapsouls;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });

        //logica JAVA

        ImageButton jugar = findViewById(R.id.btnJugar);
        jugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Usuarios usuarios = new Usuarios(MainActivity.this);
                if (usuarios.getActual() != null) { // hay un usuario seleccionado
                    startActivity(new Intent(MainActivity.this, GameActivity.class));
                } else {
                    startActivity(new Intent(MainActivity.this, NombreActivity.class));
                }
            }// on click
        });// on click jugar

        findViewById(R.id.btnCambiar).setOnClickListener(v -> cambiarUsuario());

        mostrarUsuario();

    }// on create main
    private void cambiarUsuario() {
        Usuarios usuarios = new Usuarios(this);

        // lista de usuarios existentes + opcion de crear
        List<String> opciones = new ArrayList<>(usuarios.getLista());
        opciones.add("+ Crear nuevo usuario");
        String[] items = opciones.toArray(new String[0]);

        new AlertDialog.Builder(this)
                .setTitle("Cambiar usuario")
                .setItems(items, (dialog, which) -> {
                    if (which == opciones.size() - 1) {
                        // la ultima opcion = crear nuevo -> va a NombreActivity (sin comprobacion)
                        startActivity(new Intent(MainActivity.this, NombreActivity.class));
                    } else {
                        // eligio un usuario existente -> lo marca como actual y juega
                        usuarios.setActual(items[which]);
                        mostrarUsuario();
                    }
                })
                .show();
    }

    private void mostrarUsuario() {
        String actual = new Usuarios(this).getActual();
        TextView txt = findViewById(R.id.txtUsuario);
        if (actual != null) {
            txt.setText("Usuario cargado: " + actual);
        } else {
            txt.setText("Ningun usuario");
        }
    }


}