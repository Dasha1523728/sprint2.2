package com.Bird.Danilina.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class LifeCounter {

    Texture heartFull;
    Texture heartEmpty;

    int x, y;
    int lives;
    final int heartWidth = 50;
    final int heartHeight = 50;
    final int spacing = 15;

    public LifeCounter(int x, int y, int initialLives) {
        this.x = x;
        this.y = y;
        this.lives = initialLives;

        heartFull = new Texture("heart_full.png");
        heartEmpty = new Texture("heart_empty.png");
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getLives() {
        return lives;
    }

    public void draw(Batch batch) {
        for (int i = 0; i < 3; i++) {
            int heartX = x + i * (heartWidth + spacing);
            if (i < lives) {
                batch.draw(heartFull, heartX, y, heartWidth, heartHeight);
            } else {
                batch.draw(heartEmpty, heartX, y, heartWidth, heartHeight);
            }
        }
    }

    public void dispose() {
        heartFull.dispose();
        heartEmpty.dispose();
    }
}
