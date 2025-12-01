package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.ClusterBombIcon;
import model.Game;
import model.Plane;
import model.RadioactiveBombIcon;

public class RisingClusterBomb extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final ClusterBombIcon clusterBombIcon;
    private final int duration = 10000;

    public RisingClusterBomb(Game game, Pane pane, Plane plane, ClusterBombIcon clusterBombIcon) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.clusterBombIcon = clusterBombIcon;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }

    @Override
    protected void interpolate(double frac) {
        clusterBombIcon.setX(clusterBombIcon.getX());
        clusterBombIcon.setY(clusterBombIcon.getY() - 0.3);

        if (plane.getBoundsInParent().intersects(clusterBombIcon.getBoundsInParent())) {
            game.setNumberOfClusterBombs();
            pane.getChildren().remove(clusterBombIcon);
            clusterBombIcon.getRisingClusterBomb().stop();
            game.getGameLauncher().clusterLabel.setText("number of cluster bombs: " + game.getNumberOfClusterBombs());
        }
    }
}
