package controller;

import model.Game;

public class GameController {
    private int wave;
    private Game game;

    public GameController(int wave, Game game) {
        this.wave = wave;
        this.game = game;
    }

    public int getWave() {
        return wave;
    }

    public void setWave(int wave) {
        this.wave = wave;
    }
}
