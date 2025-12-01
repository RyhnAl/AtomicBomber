package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Building;
import model.Game;
import model.Plane;

public class BuildingAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final Building building;
    private final int duration = 10000;

    public BuildingAnimation(Game game, Pane pane, Plane plane, Building building) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.building = building;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }

    @Override
    protected void interpolate(double frac) {

    }
}
