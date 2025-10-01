package com.mygame.arkanoid;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.util.Random;

public class MyGdxGame extends ApplicationAdapter {
    private ShapeRenderer shapeRenderer;
    private float x, y, dx, dy, radius;
    private Color color;
    private Random random;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        radius = 30;
        x = Gdx.graphics.getWidth() / 2f;
        y = Gdx.graphics.getHeight() / 2f;
        dx = 200; // pixels per second
        dy = 150;
        random = new Random();
        color = randomColor();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        // Move ball
        x += dx * delta;
        y += dy * delta;

        // Bounce on walls
        if (x - radius < 0 || x + radius > Gdx.graphics.getWidth()) {
            dx = -dx;
            color = randomColor();
        }
        if (y - radius < 0 || y + radius > Gdx.graphics.getHeight()) {
            dy = -dy;
            color = randomColor();
        }

        // Clear screen
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Draw ball
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(color);
        shapeRenderer.circle(x, y, radius);
        shapeRenderer.end();
    }

    private Color randomColor() {
        return new Color(random.nextFloat(), random.nextFloat(), random.nextFloat(), 1);
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
