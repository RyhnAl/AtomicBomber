package view.Explosion;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Building;
import model.PlaneMissile;

public class PlaneMissileExplosion extends Transition {
    private PlaneMissile planeMissile;
    private Pane pane;
    private String address1;
    private String address0;
    private String address2;

    public PlaneMissileExplosion(PlaneMissile planeMissile, Pane pane, String address0, String address1, String address2) {
        this.planeMissile = planeMissile;
        this.pane = pane;
        this.address0 = address0;
        this.address1 = address1;
        this.address2 = address2;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.millis(1000));
    }

    @Override
    protected void interpolate(double frac) {
        if (frac >= 0 && frac <= 0.25) {
            planeMissile.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/fire.png").toExternalForm())));
        } else if (frac > 0.25 && frac <= 0.5) {
            planeMissile.setFill(new ImagePattern(new Image(BuildingExplosion.class.getResource("/Images/fire.png").toExternalForm())));
        } else if (frac > 0.5 && frac <= 0.75) {
            planeMissile.setFill(new ImagePattern(new Image(BuildingExplosion.class.getResource("/Images/smoke.png").toExternalForm())));
        } else if (frac > 0.75 && frac <= 1) {
            planeMissile.setFill(new ImagePattern(new Image(BuildingExplosion.class.getResource("/Images/nothing.png").toExternalForm())));
        }
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                pane.getChildren().remove(planeMissile);
            }
        });
    }
}
