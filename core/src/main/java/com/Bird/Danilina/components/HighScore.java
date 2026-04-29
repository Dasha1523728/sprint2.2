package com.Bird.Danilina.components;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class HighScore {

    BitmapFont font;
    Preferences preferences;
    int highScore;

    public HighScore() {
        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.YELLOW);

        preferences = Gdx.app.getPreferences("FlappyBirdPrefs");
        highScore = preferences.getInteger("highScore", 0);
    }

    public int getHighScore() {
        return highScore;
    }

    public void updateHighScore(int currentScore) {
        if (currentScore > highScore) {
            highScore = currentScore;
            preferences.putInteger("highScore", highScore);
            preferences.flush();
        }
    }

    public void draw(Batch batch, int x, int y) {
        font.draw(batch, "Best: " + highScore, x, y);
    }

    public void dispose() {
        font.dispose();
    }
}
