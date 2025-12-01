package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;
import model.Plane;
import model.Tree;

public class TreeAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final Tree tree;
    private final int duration = 10000;

    public TreeAnimation(Game game, Pane pane, Plane plane, Tree tree) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.tree = tree;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }

    @Override
    protected void interpolate(double frac) {

    }
}
