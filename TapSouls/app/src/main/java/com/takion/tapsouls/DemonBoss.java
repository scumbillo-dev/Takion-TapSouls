package com.takion.tapsouls;

public class DemonBoss extends Boss {
    public DemonBoss() {
        //las animaciones de su sprite
        super("Demonio", 150, 5,
                R.drawable.boss_idle_anim,
                R.drawable.boss_hurt_anim,
                R.drawable.boss_death_anim,
                R.drawable.boss_attack_anim);
        this.id = "demonio"; // identificador del boss
    }

    @Override
    public String darRecompensa(Jugador j) {
        int tirada = new java.util.Random().nextInt(100);   // numero del 0 a 99
        if (tirada < 38) {              // 38% de probabilidad
            j.damageBase += 8;
            return "¡SUERTE! +8 de daño permanente";
        } else {
            return "El demonio no soltó nada esta vez...";
        }
    }
}