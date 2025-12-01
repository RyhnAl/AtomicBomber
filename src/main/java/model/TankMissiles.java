package model;

import java.awt.*;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.ShootingTankMissiles;

public class TankMissiles extends Rectangle {
    private ShootingTankMissiles shootingTankMissiles;
    public TankMissiles(Tank tank) {
        super(30 , 7);
        setX(tank.getX() + 40);
        setY(tank.getY() + 2);
        this.setFill(new ImagePattern(new Image(TankMissiles.class.getResource("/Images/rocket.png").toExternalForm())));
    }

    public ShootingTankMissiles getShootingTankMissiles() {
        return shootingTankMissiles;
    }

    public void setShootingTankMissiles(ShootingTankMissiles shootingTankMissiles) {
        this.shootingTankMissiles = shootingTankMissiles;
    }
}
