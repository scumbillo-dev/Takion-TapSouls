package com.takion.tapsouls;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class Usuarios {
    private static final String ARCHIVO = "registro_usuarios";
    private final SharedPreferences prefs;

    public Usuarios(Context context) {
        prefs = context.getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE);
    }

    public void registrar(String nombre) {
        Set<String> set = new HashSet<>(prefs.getStringSet("lista", new HashSet<>()));
        set.add(nombre);
        prefs.edit().putStringSet("lista", set).apply();
    }

    public Set<String> getLista() {
        return prefs.getStringSet("lista", new HashSet<>());
    }

    public void setActual(String nombre) {
        prefs.edit().putString("actual", nombre).apply();
    }

    public String getActual() {
        return prefs.getString("actual", null);
    }



}
