package com.takion.tapsouls;

import android.graphics.drawable.AnimationDrawable;
import android.widget.ImageView;

public class Animador {
    public static void reproducir(ImageView view, int animRes) {
        view.setImageResource(animRes);
        AnimationDrawable anim = (AnimationDrawable) view.getDrawable();
        anim.start();
    }
}
