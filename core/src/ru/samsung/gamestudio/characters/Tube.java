package ru.samsung.gamestudio.characters;

import static com.badlogic.gdx.math.MathUtils.random;
import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {
    private int distanceBetweenTubes ;
    private final int tubeCount =3;
    private int speed = 10;
    private int width = 200;
    private int height = 700;
    private int gapHeight = 400;
    private Texture textureUpperTube;
    private Texture textureDownTube;
    private int x;
    private  boolean isPointReceived;
    public void setPointReceived() {
        isPointReceived = true;
    }
    private int gapY;
    public  int padding = 100;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tube/tube_flipped.png");
        textureDownTube = new Texture("tube/tube.png");
        isPointReceived = false;
    }
    public boolean needAddPoint(Bird bird) {
        return bird.getX() <(x + width) && !isPointReceived;
    }

    public boolean isHit(Bird bird) {

        // down tube collision
        if (bird.y <= gapY - gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x + width)
            return true;
        // upper tube collision
        if (bird.y + bird.height >= gapY + gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x + width)
            return true;

        return false;
    }
    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + (float) gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - (float) gapHeight / 2 - height, width, height);
    }
    public void move() {
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
        x -= speed;
    }
    public void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
}
