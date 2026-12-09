package com.takion.tapsouls;

public class Mejora {
    public String id;              // clave de guardado
    public String nombre;
    public int nivel = 0;
    public double costoBase;
    public double incrementoDano;
    public double factorCosto = 1.15;

    public Mejora(String id, String nombre, double costoBase, double incrementoDano) {
        this.id = id;
        this.nombre = nombre;
        this.costoBase = costoBase;
        this.incrementoDano = incrementoDano;
    }

    // precio de la siguiente compra (sube con el nivel)
    public double costoActual() {
        return costoBase * Math.pow(factorCosto, nivel); // uso potencia con el factor Costo + el nivel que tiene el usuario en  esa mejora
    }

    // intenta comprar , true si se completo
    public boolean comprar(Jugador j) {
        double costo = costoActual();
        if (j.oro >= costo) {
            j.oro -= costo;
            j.damageBase += incrementoDano;  // sube el dano
            nivel++;                          // sube nivel y sube costo futuro
            return true;
        }
        return false;
    }
}
