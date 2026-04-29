package com.Bird.Danilina.screens;

import static com.Bird.Danilina.MyGdxGame.SCR_HEIGHT;
import static com.Bird.Danilina.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;

import com.Bird.Danilina.characters.Bird;
import com.Bird.Danilina.components.HighScore;
import com.Bird.Danilina.components.LifeCounter;
import com.Bird.Danilina.components.MovingBackground;
import com.Bird.Danilina.MyGdxGame;
import com.Bird.Danilina.components.PointCounter;
import com.Bird.Danilina.characters.Tube;

public class ScreenGame implements Screen {

    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;

    MyGdxGame myGdxGame;

    Bird bird;
    PointCounter pointCounter;
    MovingBackground background;
    LifeCounter lifeCounter;
    HighScore highScore;

    int tubeCount = 3;
    Tube[] tubes;

    int gamePoints;
    boolean isGameOver;

    int lives;
    float invincibilityTimer;
    boolean isInvincible;
    final float INVINCIBILITY_DURATION = 1.5f;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        initTubes();
        background = new MovingBackground("backgrounds/game_bg.png");
        bird = new Bird(20, SCR_HEIGHT / 2, 10, 250, 200);
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
        lifeCounter = new LifeCounter(50, SCR_HEIGHT - 100, 3);
        highScore = new HighScore();

        lives = 3;
        isInvincible = false;
        invincibilityTimer = 0f;
    }

    @Override
    public void show() {
        gamePoints = 0;
        isGameOver = false;
        lives = 3;
        isInvincible = false;
        invincibilityTimer = 0f;
        bird.setY(SCR_HEIGHT / 2);
        lifeCounter.setLives(3);
        initTubes();
    }

    @Override
    public void render(float delta) {

        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
            return;
        }


        if (isInvincible) {
            invincibilityTimer -= delta;
            if (invincibilityTimer <= 0) {
                isInvincible = false;
            }
        }

        if (Gdx.input.justTouched()) {
            bird.onClick();
        }

        background.move();
        bird.fly();

        if (!bird.isInField()) {
            loseLife();
        }

        for (Tube tube : tubes) {
            tube.move();
            if (!isInvincible && tube.isHit(bird)) {
                loseLife();
            } else if (tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();
                highScore.updateHighScore(gamePoints);
                System.out.println(gamePoints);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);

        if (!isInvincible || (int)(invincibilityTimer * 20) % 3 != 0) {
            bird.draw(myGdxGame.batch);
        }

        for (Tube tube : tubes) tube.draw(myGdxGame.batch);

        pointCounter.draw(myGdxGame.batch, gamePoints);

        highScore.draw(myGdxGame.batch, SCR_WIDTH - 400, SCR_HEIGHT - 120);

        lifeCounter.draw(myGdxGame.batch);

        myGdxGame.batch.end();
    }

    void loseLife() {
        if (isInvincible) return;
        if (isGameOver) return;

        lives--;
        lifeCounter.setLives(lives);

        if (lives <= 0) {
            isGameOver = true;
        } else {
            isInvincible = true;
            invincibilityTimer = INVINCIBILITY_DURATION;
            bird.setY(SCR_HEIGHT / 2);
            for (Tube tube : tubes) {
                tube.resetPointReceived();
            }
        }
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
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        lifeCounter.dispose();
        highScore.dispose();
        for (int i = 0; i < tubeCount; i++) {
            tubes[i].dispose();
        }
    }

    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }
}
