package model;

import java.awt.*;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.TruckAnimation;


public class Truck extends Rectangle {
    private TruckAnimation truckAnimation;
    private boolean isHit = false;

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }
    public Truck() {
        super(36,17);
        setX(0);
        setY(455);
        this.setFill(new ImagePattern(new Image(Truck.class.getResource("/Images/truck.png").toExternalForm())));
    }

    public TruckAnimation getTruckAnimation() {
        return truckAnimation;
    }

    public void setTruckAnimation(TruckAnimation truckAnimation) {
        this.truckAnimation = truckAnimation;
    }
}
