package com.takion.tapsouls;

public class Jugador extends Entity{
    public double oro;
    public double damageBase = 1.0;
    public double multiplicador = 1.0;

    public Jugador(String nombre, double oro){
        super(nombre, 60, 1.0);
        this.oro = oro;
    }
    @Override
    public double getDano(){
        return damageBase * multiplicador;
    }
}
