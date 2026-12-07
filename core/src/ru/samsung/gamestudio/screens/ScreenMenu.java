package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenMenu  implements Screen {

        MyGdxGame myGdxGame;


        private MovingBackground background;

        public TextButton textButton1;
        public TextButton textButton2;

        public ScreenMenu(MyGdxGame myGdxGame) {
            this.myGdxGame = myGdxGame;
            textButton1 = new TextButton(100, 300, "START");
            textButton2 = new TextButton(700, 300, "EXIT");
            background = new MovingBackground("background/game_bg.png");

        }

        @Override
        public void show() {


        }

        @Override
        public void render(float delta) {


            if (Gdx.input.justTouched()) {

                Vector3 touch = myGdxGame.camera.unproject(
                        new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
                );

                if (textButton1.isHit((int) touch.x, (int) touch.y)) {
                    myGdxGame.setScreen(myGdxGame.screenGame);
                }
                if (textButton2.isHit((int) touch.x, (int) touch.y)) {
                    Gdx.app.exit();
                    //myGdxGame.setScreen(myGdxGame.screenGame);
                }
            }


            ScreenUtils.clear(1, 0, 0, 1);

            myGdxGame.camera.update();
            myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

            myGdxGame.batch.begin();
            background.draw(myGdxGame.batch);
            textButton1.draw(myGdxGame.batch);
            textButton2.draw(myGdxGame.batch);
            //pointCounter.draw(myGdxGame.batch, gamePoints);
            myGdxGame.batch.end();
        }

        @Override
        public void dispose() {
            background.dispose();
            textButton1.dispose();
            textButton2.dispose();


        }

        @Override
        public void resize(int width, int height) {
        }

        @Override
        public void pause() {
        }

        @Override
        public void resume() {
        }

        @Override
        public void hide() {
        }


    }
