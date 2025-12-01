package view.Explosion;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.ClusterBomb;
import model.PlaneMissile;

import java.awt.*;

public class ClusterBombExplosion extends Transition {
    private ClusterBomb clusterBomb;
    private Pane pane;
    private String address1;
    private String address0;
    private String address2;

    public ClusterBombExplosion(ClusterBomb clusterBomb, Pane pane, String address0, String address1, String address2) {
        this.clusterBomb = clusterBomb;
        this.pane = pane;
        this.address1 = address1;
        this.address0 = address0;
        this.address2 = address2;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.millis(1000));
    }

    @Override
    protected void interpolate(double frac) {
        if (frac >= 0 && frac <= 0.25) {
            clusterBomb.setFill(new ImagePattern(new javafx.scene.image.Image(PlaneExplosion.class.getResource("/Images/fire.png").toExternalForm())));
        } else if (frac > 0.25 && frac <= 0.5) {
            clusterBomb.setFill(new ImagePattern(new javafx.scene.image.Image(BuildingExplosion.class.getResource("/Images/fire.png").toExternalForm())));
        } else if (frac > 0.5 && frac <= 0.75) {
            clusterBomb.setFill(new ImagePattern(new javafx.scene.image.Image(BuildingExplosion.class.getResource("/Images/smoke.png").toExternalForm())));
        } else if (frac > 0.75 && frac <= 1) {
            clusterBomb.setFill(new ImagePattern(new Image(BuildingExplosion.class.getResource("/Images/nothing.png").toExternalForm())));
        }
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                pane.getChildren().remove(clusterBomb);
            }
        });
    }
}
