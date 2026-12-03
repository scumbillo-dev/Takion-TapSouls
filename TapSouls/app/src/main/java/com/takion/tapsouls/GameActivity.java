package com.takion.tapsouls;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GameActivity extends AppCompatActivity {
    ImageView player; //view del sprite de player
    ImageView dummy;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        player = findViewById(R.id.player); // id de la img view
        ponerIdle();
        player.setOnClickListener(v -> atacar());
        dummy = findViewById(R.id.dummy);
        dummyIdle();

    }//on create
    //metodos
    private void ponerIdle() {
        player.setImageResource(R.drawable.idle_anim); // le paso el XML idle_anim que es una lista de animaciones.
        AnimationDrawable anim = (AnimationDrawable) player.getDrawable();
        anim.start();

    }
    boolean atacando = false; //
    private void atacar() {
        if(atacando) return;

        atacando = true; // cancela el reinicio del boolean
        player.setImageResource(R.drawable.attack_anim); // XML lista con animacion de ataque
        AnimationDrawable anim = (AnimationDrawable) player.getDrawable();
        anim.start();

        dummy.setImageResource(R.drawable.dummy_hit_anim);
        AnimationDrawable animD = (AnimationDrawable) dummy.getDrawable();
        animD.start();

        player.postDelayed(() -> { ponerIdle(); atacando = false;} , 400); //despues de 400ms vuelve a idle

    }

    private void dummyIdle() {
        dummy.setImageResource(R.drawable.dummy_idle_anim);
        AnimationDrawable anim = (AnimationDrawable) dummy.getDrawable();
        anim.start();
    }
}//game activity