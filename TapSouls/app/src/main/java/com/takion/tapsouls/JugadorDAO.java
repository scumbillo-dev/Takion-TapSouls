package com.takion.tapsouls;

import android.content.Context;
import android.content.SharedPreferences;

public class JugadorDAO {
    private static final String ARCHIVO = "datos_juego";
    private final SharedPreferences prefs;

    public JugadorDAO(Context context){
        prefs = context.getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE);
    }

    public void guardar(Jugador j){
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("nombre_usuario", j.nombre);
        editor.putInt("oro", j.oro);
        editor.apply();//escribe en sharedpreferences
    }

    public Jugador cargar(){
        String nombre = prefs.getString("nombre_usuario", null);
        int oro = prefs.getInt("oro",0);
        return new Jugador(nombre, oro);
    }
    public boolean existeJugador() {
        return prefs.contains("nombre_usuario");
    }

}
