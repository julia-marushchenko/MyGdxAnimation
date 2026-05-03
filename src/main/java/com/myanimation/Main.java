// Java program to animate a picture.

package com.myanimation;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;

// Main class.
public class Main implements ApplicationListener{

    private SpriteBatch batch;
    private BitmapFont font;

    private float angle;
    private int color;
    private String title;

    // JVM entry point.
    public static void main(String[] str) {

        // Creating LwjglApplicationConfiguration object.
        LwjglApplicationConfiguration ctg = new LwjglApplicationConfiguration();
        ctg.title = "hello-world";
        ctg.width = 480;
        ctg.height = 320;

        // Making draw call.
        Main main = new Main();
        new LwjglApplication(main, ctg);

    }
    // Getters and setters.
    public SpriteBatch getBatch() {
        return batch;
    }

    public void setBatch(SpriteBatch batch) {
        this.batch = batch;
    }

    public BitmapFont getFont() {
        return font;
    }

    public void setFont(BitmapFont font) {
        this.font = font;
    }

    public float getAngle() {
        return angle;
    }

    public void setAngle(float angle) {
        this.angle = angle;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    @Override
    public void create() {
        this.batch = new SpriteBatch();
        this.font = new BitmapFont();
        font.setColor(Color.LIGHT_GRAY);
    }

    @Override
    public void resize(int width, int hight) {
        LwjglApplicationConfiguration ctg = new LwjglApplicationConfiguration();
        ctg.width = width;
        ctg.height = hight;
        ctg.title = this.title;
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        Matrix4 rotate = new Matrix4();
        rotate.rotate(new Vector3(0, 0, 1), angle--);
        rotate.trn(200, 200, 0);
        batch.setTransformMatrix(rotate);

        batch.begin();
        font.setColor(new Color(color++ % 255));
        font.draw(batch, "Hello World", -40, 0);
        batch.end();

    }

    @Override
    public void pause() {
        this.pause();
    }

    @Override
    public void resume() {
        this.resume();
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
