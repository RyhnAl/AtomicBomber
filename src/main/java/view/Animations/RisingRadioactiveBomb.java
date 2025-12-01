package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;
import model.Plane;
import model.RadioactiveBombIcon;
import model.Tank;

public class RisingRadioactiveBomb extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final RadioactiveBombIcon radioactiveBombIcon;
    private final int duration = 10000;
    public RisingRadioactiveBomb(Game game, Pane pane, Plane plane, RadioactiveBombIcon radioactiveBombIcon) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.radioactiveBombIcon = radioactiveBombIcon;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }
    @Override
    protected void interpolate(double frac) {
        radioactiveBombIcon.setX(radioactiveBombIcon.getX());
        radioactiveBombIcon.setY(radioactiveBombIcon.getY() - 0.3);

        if (plane.getBoundsInParent().intersects(radioactiveBombIcon.getBoundsInParent())) {
            game.setNumberOfRadioActiveBombs();
            pane.getChildren().remove(radioactiveBombIcon);
            radioactiveBombIcon.getRisingRadioactiveBomb().stop();
            game.getGameLauncher().radioactiveBombLabel.setText("number of radio active bombs: " + game.getNumberOfRadioActiveBombs());
        }
    }
}
