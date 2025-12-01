package view.Animations;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Freeze;
import view.Explosion.PlaneExplosion;

public class FreezeAnimation extends Transition {
    private Freeze freeze;
    private Pane pane;
    private String address1;
    private String address0;
    private String address2;

    public FreezeAnimation(Freeze freeze, Pane pane, String address0, String address1, String address2) {
        this.freeze = freeze;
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
            freeze.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/airblast1.png").toExternalForm())));
        } else if (frac > 0.25 && frac <= 0.5) {
            freeze.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address0).toExternalForm())));
        } else if (frac > 0.5 && frac <= 0.75) {
            freeze.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address1).toExternalForm())));
        } else if (frac > 0.75 && frac <= 1) {
            freeze.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address2).toExternalForm())));
        }
    }
}
