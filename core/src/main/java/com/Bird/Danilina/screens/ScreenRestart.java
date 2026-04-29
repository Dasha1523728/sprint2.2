package com.Bird.Danilina.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import com.Bird.Danilina.components.HighScore;
import com.Bird.Danilina.components.MovingBackground;
import com.Bird.Danilina.MyGdxGame;
import com.Bird.Danilina.components.PointCounter;
import com.Bird.Danilina.components.TextButton;

public class ScreenRestart implements Screen {

    MyGdxGame myGdxGame;

    MovingBackground background;
    TextButton buttonRestart;
    TextButton buttonMenu;
    PointCounter pointCounter;
    HighScore highScore;

    BitmapFont congratFont;
    boolean showCongratulation;
    int lastScore;

    int gamePoints;

    public ScreenRestart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        pointCounter = new PointCounter(750, 530);
        buttonRestart = new TextButton(100, 400, "Restart");
        buttonMenu = new TextButton(100, 150, "Menu");
        background = new MovingBackground("backgrounds/restart_bg.png");
        highScore = new HighScore();

        congratFont = new BitmapFont();
        congratFont.getData().setScale(4f);
        congratFont.setColor(Color.GREEN);
        showCongratulation = false;
    }

    @Override
    public void show() {
        lastScore = gamePoints;

        int oldHighScore = highScore.getHighScore();
        highScore.updateHighScore(gamePoints);
        int newHighScore = highScore.getHighScore();

        if (gamePoints > oldHighScore && gamePoints > 0) {
            showCongratulation = true;
        } else {
            showCongratulation = false;
        }
    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(
                new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);
        highScore.draw(myGdxGame.batch, 700, 450);

        if (showCongratulation) {
            congratFont.draw(myGdxGame.batch, " NEW RECORD! ", 650, 350);
        }

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        pointCounter.dispose();
        highScore.dispose();
        congratFont.dispose();
    }
}
