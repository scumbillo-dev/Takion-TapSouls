package com.takion.tapsouls;

public class Entity {
    public String nombre;
    public double vida;
    public double vidaMax;
    public double dano;

    public Entity(String nombre, double vidaMax, double dano) {
        this.nombre = nombre;
        this.vidaMax = vidaMax;
        this.vida = vidaMax;
        this.dano = dano;
    }

    public void recibirDano(double d) {
        vida -= d;
        if (vida < 0) vida = 0;
    }

    public boolean estaMuerto() {
        return vida <= 0;
    } // ayuda a boss activity a saber si ha muerto una entidad

    public double getDano() {
        return dano;
    }
}