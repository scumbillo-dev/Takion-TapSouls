package com.takion.tapsouls;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.List;

public class JugadorDAO {
    private static final String ARCHIVO = "datos_";
    private final SharedPreferences prefs;

    public JugadorDAO(Context context, String usuario) {
        prefs = context.getSharedPreferences(ARCHIVO + usuario, Context.MODE_PRIVATE);
    }

    public void guardar(Jugador j) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("nombre_usuario", j.nombre);
        editor.putString("oro_valor", String.valueOf(j.oro));
        editor.putString("dano_base", String.valueOf(j.damageBase));
        editor.putString("multiplicador", String.valueOf(j.multiplicador));
        editor.apply();
    }

    public Jugador cargar() {
        String nombre = prefs.getString("nombre_usuario", null);
        double oro = Double.parseDouble(prefs.getString("oro_valor", "0"));
        Jugador j = new Jugador(nombre, oro);
        j.damageBase = Double.parseDouble(prefs.getString("dano_base", "1.0"));
        j.multiplicador = Double.parseDouble(prefs.getString("multiplicador", "1.0"));
        return j;
    }

    public boolean existeJugador() {
        return prefs.contains("nombre_usuario");
    }

    // guarda el nivel de cada mejora
    public void guardarMejoras(List<Mejora> mejoras) {
        SharedPreferences.Editor editor = prefs.edit();
        for (Mejora m : mejoras) {
            editor.putInt("mejora_" + m.id, m.nivel);
        }
        editor.apply();
    }

    // carga el nivel de cada mejora (0 si nunca se compro)
    public void cargarMejoras(List<Mejora> mejoras) {
        for (Mejora m : mejoras) {
            m.nivel = prefs.getInt("mejora_" + m.id, 0);
        }
    }

    // victorias guardadas de un boss
    public int getVictorias(String bossId) {
        return prefs.getInt("victorias_" + bossId, 0);
    }

    // suma una victoria al boss
    public void sumarVictoria(String bossId) {
        int actual = prefs.getInt("victorias_" + bossId, 0);
        prefs.edit().putInt("victorias_" + bossId, actual + 1).apply();
    }
}
