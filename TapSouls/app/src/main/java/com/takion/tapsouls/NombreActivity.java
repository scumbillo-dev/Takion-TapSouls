package com.takion.tapsouls;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NombreActivity extends AppCompatActivity {
    EditText nombre;
    ImageButton continuar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_nombre);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // logica java

            nombre = findViewById(R.id.editTextNombre);
            continuar = findViewById(R.id.btnContinuar);
            continuar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String texto = nombre.getText().toString().trim();
                    if(nombreValido(texto)){
                        guardarContinuar(texto);
                    }

                }
            }); // on click continuar


    }//oncreate
    //validacion de nombre
    private boolean nombreValido(String texto){
        if(texto.isEmpty()){
            nombre.setError("Escribe un Nombre");
            return false;
        }
        if(texto.length() > 20){
            nombre.setError("Maximo 20 caracteres");
            return false;
        }
        return true; //si no salta ningun if continuamos
    }//validador de nombre

    private void guardarContinuar(String texto){
        SharedPreferences prefs = getSharedPreferences("datos_juego", MODE_PRIVATE);
        prefs.edit().putString("nombre_usuario", texto).apply(); //agrega el campo del nombre de usuario + el nombre de usuario que dio el user

        startActivity(new Intent(NombreActivity.this, GameActivity.class));
        finish();
    }
}