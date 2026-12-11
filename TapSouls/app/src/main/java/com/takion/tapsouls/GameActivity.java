package com.takion.tapsouls;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class GameActivity extends AppCompatActivity {
    ImageView player; //view del sprite de player
    ImageView dummy;
    TextView txtOro;
    //clases y datos
    JugadorDAO dao;
    Jugador jugador;
    List<Mejora> mejoras;
    View menuMejoras;
    Button mejorarAfilar, mejorarCritico;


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



        txtOro = findViewById(R.id.txtOro);
        dao = new JugadorDAO(this, new Usuarios(this).getActual());
        jugador = dao.cargar(); //cargar los datos del jugador
        //mejoras
        mejoras = new ArrayList<>();
        mejoras.add(new Mejora("filo",  "Afilar",    50, 0.10));
        mejoras.add(new Mejora("critico", "Criticos +", 300, 0.25));
        dao.cargarMejoras(mejoras);   // trae los niveles guardados
        txtOro.setText(String.valueOf((long) jugador.oro)); // oro actual

        //menu
        menuMejoras = findViewById(R.id.menuMejoras);
        mejorarAfilar = findViewById(R.id.btnMejorasAfilar);
        mejorarCritico = findViewById(R.id.btnMejorasCritico);


        //img y animaciones iniciales
        player = findViewById(R.id.player); // id de la img view
        ponerIdle();
        dummy = findViewById(R.id.dummy);
        dummyIdle();

        //logica de atacar con click
        findViewById(R.id.main).setOnClickListener(v -> {
            atacar();
            jugador.oro += jugador.getDano();
            txtOro.setText(String.valueOf((long) jugador.oro));
        });

        // abrir las mejoras
        findViewById(R.id.upgrade).setOnClickListener(v -> {
            refrescarTienda();
            menuMejoras.setVisibility(View.VISIBLE);
        });
        // cerrar las mejoras
        findViewById(R.id.btnMejorasCerrar).setOnClickListener(v -> menuMejoras.setVisibility(View.GONE)); // on click de menu mejoras
        findViewById(R.id.btnBosses).setOnClickListener(v -> abrirMenuBosses()); //onclick del menu de bosses
        mejorarAfilar.setOnClickListener(v -> { comprarMejora(mejoras.get(0)); refrescarTienda(); });
        mejorarCritico.setOnClickListener(v -> { comprarMejora(mejoras.get(1)); refrescarTienda(); });

        //metodo del ranking
        findViewById(R.id.btnRanking).setOnClickListener(v -> mostrarRanking());
    }//on create

    @Override
    protected void onPause() {
        super.onPause();
        //guardar si se cierra la app
        dao.guardarMejoras(mejoras);
        dao.guardar(jugador);
    }

    //metodos
    private void ponerIdle() {
        Animador.reproducir(player, R.drawable.idle_anim);
    }
    boolean atacando = false; //
    private void atacar() {
        if(atacando) return;
        atacando = true;
        Animador.reproducir(player, R.drawable.attack_anim);
        Animador.reproducir(dummy, R.drawable.dummy_hit_anim);
        player.postDelayed(() -> { ponerIdle(); atacando = false;} , 400);
    }

    private void dummyIdle() {
        Animador.reproducir(dummy, R.drawable.dummy_idle_anim);
    }

    private void refrescarTienda() {
        Mejora afilar  = mejoras.get(0); //indice de la lista de cada mejora
        Mejora critico = mejoras.get(1);
        mejorarAfilar.setText(afilar.nombre + " (Nv " + afilar.nivel + ") - " + (long) afilar.costoActual());
        mejorarCritico.setText(critico.nombre + " (Nv " + critico.nivel + ") - " + (long) critico.costoActual());
    }
    private void comprarMejora(Mejora m) {
        if (m.comprar(jugador)) {
            txtOro.setText(String.valueOf((long) jugador.oro));
            Toast.makeText(this, "Comprado: " + m.nombre, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No tienes oro suficiente", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirMenuBosses() {
        new AlertDialog.Builder(this)
                .setTitle("Demonio")
                .setMessage("Coste: 1000 oro\n\n" +
                            "Recompensa: 38% de probabilidad de +8 de daño permanente\n\n" +
                            "Paga 1000 oro para enfrentarte al Demonio. Si lo derrotas, tienes un 38% de conseguir +8 de daño permanente. El oro gastado no se recupera.")
                .setPositiveButton("Pelear", (d, w) -> pelearDemonio())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void pelearDemonio() {
        Boss demonio = new DemonBoss();
        // si ya lo farmeo al maximo no deja pelear
        if (dao.getVictorias(demonio.id) >= demonio.maxVictorias) {
            Toast.makeText(this, "Ya derrotaste al Demonio el maximo de veces", Toast.LENGTH_SHORT).show();
            return;
        }
        if (jugador.oro >= 1000) {
            jugador.oro -= 1000;
            txtOro.setText(String.valueOf((long) jugador.oro));
            dao.guardar(jugador);
            startActivity(new Intent(GameActivity.this, BossActivity.class));
        } else {
            Toast.makeText(this, "Necesitas 1000 oro", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        jugador = dao.cargar();
        txtOro.setText(String.valueOf((long) jugador.oro));
    }
    private void mostrarRanking(){
        dao.guardar(jugador); //guarda para volcar el oro  al shared preferences
        //hilo principal
        new Thread(() -> {
            Usuarios usuarios = new Usuarios(this);
            List<Jugador> lista = new ArrayList<>();
            for(String nombre : usuarios.getLista()){
                JugadorDAO dao = new JugadorDAO(this, nombre);
                lista.add(dao.cargar());
            }
            lista.sort((a,b)-> Double.compare(b.oro, a.oro));

            StringBuilder sb = new StringBuilder();
            int pos = 1;
            for(Jugador j : lista){
                sb.append(pos).append(". ").append(j.nombre).append(" - ").append((long) j.oro).append(" oro\n");
                pos++;
            }
            final String resultado = sb.length()== 0 ? "No hay usuarios todavia" : sb.toString();
            //segundo hilo para mostrar la interfaz
            runOnUiThread(()-> {
                new AlertDialog.Builder(this)
                        .setTitle("Ranking (por oro)")
                        .setMessage(resultado)
                        .setPositiveButton("Cerrar", null)
                        .show();
            });
        }).start();

    }//mostrar ranking

}//game activity