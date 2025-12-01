package view.Explosion;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Trench;

public class TrenchExplosion extends Transition {

    private Trench trench;
    private Pane pane;
    private String address1;
    private String address0;
    private String address2;
    public TrenchExplosion(Trench trench, Pane pane, String address0, String address1, String address2) {
        this.pane = pane;
        this.trench = trench;
        this.address0 = address0;
        this.address1 = address1;
        this.address2 = address2;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.millis(1000));
    }

    @Override
    protected void interpolate(double frac) {
        if (frac >= 0 && frac <= 0.25) {
            trench.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address0).toExternalForm())));
        } else if (frac > 0.25 && frac <= 0.5) {
            trench.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address1).toExternalForm())));
        } else if (frac > 0.5 && frac <= 0.75) {
            trench.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address2).toExternalForm())));
        } else if (frac > 0.75 && frac <= 1) {
            trench.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/nothing.png").toExternalForm())));
        }
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                pane.getChildren().remove(trench);
            }
        });
        trench.setHit(true);
    }
}
