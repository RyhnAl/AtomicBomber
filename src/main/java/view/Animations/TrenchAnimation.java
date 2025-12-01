package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;
import model.Plane;
import model.Trench;

public class TrenchAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final Trench trench;
    private final int duration = 10000;

    public TrenchAnimation(Game game, Pane pane, Plane plane, Trench trench) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.trench = trench;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }

    @Override
    protected void interpolate(double frac) {

    }
}
