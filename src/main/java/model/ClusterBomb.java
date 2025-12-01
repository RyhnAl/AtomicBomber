package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.ShootingClusterBomb;

public class ClusterBomb extends Rectangle {
    private ShootingClusterBomb shootingClusterBomb;

    public ClusterBomb(Plane plane) {
        super(11, 5);
        setX(plane.getTranslateX() + 25);
        setY(plane.getTranslateY() + 2);
        this.setFill(new ImagePattern(new Image(RadioActiveBomb.class.getResource("/Images/clusterbomb.png").toExternalForm())));
    }

    public ShootingClusterBomb getShootingClusterBomb() {
        return shootingClusterBomb;
    }

    public void setShootingClusterBomb(ShootingClusterBomb shootingClusterBomb) {
        this.shootingClusterBomb = shootingClusterBomb;
    }
}
