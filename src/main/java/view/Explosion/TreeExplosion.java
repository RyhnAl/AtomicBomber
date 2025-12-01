package view.Explosion;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Tree;

public class TreeExplosion extends Transition {
    private Tree tree;
    private Pane pane;
    private String address1;
    private String address0;
    private String address2;
    public TreeExplosion(Tree tree, Pane pane, String address0, String address1, String address2) {
        this.tree = tree;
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
            tree.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address0).toExternalForm())));
        } else if (frac > 0.25 && frac <= 0.5) {
            tree.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address1).toExternalForm())));
        } else if (frac > 0.5 && frac <= 0.75) {
            tree.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource(address2).toExternalForm())));
        } else if (frac > 0.75 && frac <= 1) {
            tree.setFill(new ImagePattern(new Image(PlaneExplosion.class.getResource("/Images/nothing.png").toExternalForm())));
        }
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                pane.getChildren().remove(tree);
            }
        });
        tree.setHit(true);
    }
}
