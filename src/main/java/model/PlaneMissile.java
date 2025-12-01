package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.ShootingPlaneMissile;

public class PlaneMissile extends Rectangle {
    private ShootingPlaneMissile shootingPlaneMissiles;

    public PlaneMissile(Plane plane) {
        super(11, 5);
        setX(plane.getTranslateX() + 25);
        setY(plane.getTranslateY() + 2);
        this.setFill(new ImagePattern(new Image(TankMissiles.class.getResource("/Images/ironbomb.png").toExternalForm())));
    }

    public ShootingPlaneMissile getShootingPlaneMissiles() {
        return shootingPlaneMissiles;
    }

    public void setShootingPlaneMissiles(ShootingPlaneMissile shootingPlaneMissiles) {
        this.shootingPlaneMissiles = shootingPlaneMissiles;
    }
}
