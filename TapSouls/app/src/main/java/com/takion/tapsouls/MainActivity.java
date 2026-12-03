package com.takion.tapsouls;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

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
                SharedPreferences prefs = getSharedPreferences("datos_juego", MODE_PRIVATE); // crea el archivo sino existe
                String guardado = prefs.getString("nombre_usuario", null); // si es null pide nombre

                if(guardado != null){
                    startActivity(new Intent(MainActivity.this, GameActivity.class));
                }
                else
                {
                    startActivity(new Intent(MainActivity.this, NombreActivity.class));
                }
            }// on click
        });// on click jugar


    }// on create main

}