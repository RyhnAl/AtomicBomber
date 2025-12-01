package view.Explosion;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Plane;

public class PlaneExplosion extends Transition {
    private final Plane plane;
    private final Pane pane;

    public PlaneExplosion(Plane plane, Pane pane) {
        this.plane = plane;
        this.pane = pane;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.millis(1000));
    }

    @Override
    protected void interpolate(double frac) {
        if (!plane.isHit()) {
            if (frac >= 0 && frac <= 0.25) {
                plane.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/fire.png").toExternalForm())));
            } else if (frac > 0.25 && frac <= 0.5) {
                plane.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/fire.png").toExternalForm())));
            } else if (frac > 0.5 && frac <= 0.75) {
                plane.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/smoke.png").toExternalForm())));
            } else if (frac > 0.75 && frac <= 1) {
                plane.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/nothing.png").toExternalForm())));
            }
            this.setOnFinished(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent actionEvent) {
                    pane.getChildren().remove(plane);
                }
            });
            plane.setHit(true);
        }
    }
}
