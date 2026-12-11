package com.takion.tapsouls;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class BossActivity extends AppCompatActivity {
    ImageView boss, playerBoss;
    TextView txtBossHp, txtPlayerHp;
    JugadorDAO dao;
    Jugador jugador; // caballero
    Boss bossObj; // el boss en si
    boolean peleando = true;
    boolean atacando = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_boss);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        boss = findViewById(R.id.boss);
        playerBoss = findViewById(R.id.playerBoss);
        txtBossHp = findViewById(R.id.txtBossHp);
        txtPlayerHp = findViewById(R.id.txtPlayerHp);

        dao = new JugadorDAO(this, new Usuarios(this).getActual());
        jugador = dao.cargar();
        bossObj = new DemonBoss();
        //visuales
        Animador.reproducir(boss, bossObj.animIdle);
        Animador.reproducir(playerBoss, R.drawable.idle_anim);
        actualizarBarras();
        //onclick
        findViewById(R.id.main).setOnClickListener(v -> golpearBoss());
        // pelea
        iniciarAtaquesBoss();



    }//on create

    private void golpearBoss() {
        if (!peleando || atacando) return; // misma logica que en el main
        atacando = true;
        Animador.reproducir(playerBoss, R.drawable.attack_anim); // ataque del jugador
        Animador.reproducir(boss, bossObj.animHurt); // animacion del boss recibiendo daño
        bossObj.recibirDano(jugador.getDano()); //el boss recibe daño a traves del metodo del jugador
        actualizarBarras(); // muy obvio
        playerBoss.postDelayed(() -> {
            Animador.reproducir(playerBoss, R.drawable.idle_anim);
            atacando = false;
        }, 400);
        if (bossObj.estaMuerto()) ganar();
    }

    private void iniciarAtaquesBoss() {
        boss.postDelayed(new Runnable() {
            @Override public void run() {
                if (!peleando) return;
                Animador.reproducir(boss, bossObj.animAttack);
                jugador.recibirDano(bossObj.getDano());
                actualizarBarras();
                if (jugador.estaMuerto()) { perder(); return; }
                boss.postDelayed(() -> Animador.reproducir(boss, bossObj.animIdle), 500);
                boss.postDelayed(this, 1500);
            }
        }, 1500);
    }

    private void actualizarBarras() {
        txtBossHp.setText("Boss: " + (long) bossObj.vida + "/" + (long) bossObj.vidaMax);
        txtPlayerHp.setText("Tu: " + (long) jugador.vida + "/" + (long) jugador.vidaMax);
    }

    private void ganar() {
        peleando = false;
        Animador.reproducir(boss, bossObj.animDeath);
        String premio = bossObj.darRecompensa(jugador);
        dao.sumarVictoria(bossObj.id); // cuenta esta victoria
        dao.guardar(jugador);
        new AlertDialog.Builder(this)
                .setTitle("Boss derrotado")
                .setMessage(premio)
                .setCancelable(false)
                .setPositiveButton("Volver", (d, w) -> finish())
                .show();
    }

    private void perder() {
        peleando = false;
        new AlertDialog.Builder(this)
                .setTitle("Has caido")
                .setMessage("El Demonio te derroto. Perdiste el oro de la entrada.")
                .setCancelable(false)
                .setPositiveButton("Volver", (d, w) -> finish())
                .show();
    }

}