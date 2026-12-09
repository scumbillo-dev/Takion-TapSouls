package com.takion.tapsouls;

public class Boss extends Entity {
    public int animIdle, animHurt, animDeath, animAttack;
    public String id;              // clave de guardado del boss
    public int maxVictorias = 3;   // veces que se puede farmear

    public Boss(String nombre, double vidaMax, double dano,
                int animIdle, int animHurt, int animDeath, int animAttack) {
        super(nombre, vidaMax, dano);
        //sus animaciones
        this.animIdle = animIdle;
        this.animHurt = animHurt;
        this.animDeath = animDeath;
        this.animAttack = animAttack;
    }

    public String darRecompensa(Jugador j) {
        int premio = new java.util.Random().nextInt(3);
        if (premio == 0) {
            j.damageBase += 2;      return "+2 de daño permanente";
        }
        else if (premio == 1) {
            j.multiplicador *= 1.5; return "x1.5 multiplicador";
        }
        else{
            j.oro += 500;
            return "+500 de oro";
        }

    }
}