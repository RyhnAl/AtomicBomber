package model;

import java.awt.*;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.TankAnimation;

public class Tank extends Rectangle {
    private TankAnimation tankAnimation;
    private boolean isHit = false;

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }
    public Tank(double x, double y) {
        super(x, y, 32, 16);
        this.setFill(new ImagePattern(new Image(Tank.class.getResource("/Images/tank.png").toExternalForm())));
    }

    public TankAnimation getTankAnimation() {
        return tankAnimation;
    }

    public void setTankAnimation(TankAnimation tankAnimation) {
        this.tankAnimation = tankAnimation;
    }
}
