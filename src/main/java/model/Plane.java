package model;

import java.awt.*;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Polygon;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
public class Plane extends Polygon {
    private double angle;
    private boolean isHit;
    public Plane() {
        super(60.0, 10.0, 60.0, 20.0, 0.0, 20.0, 0.0, 0.0, 60.0, 0.0);
        setTranslateX(0);
        setTranslateY(200);
        setFill(new ImagePattern(new Image(Plane.class.getResource("/Images/plane.png").toExternalForm())));
        this.angle = 0;
        this.isHit = false;
    }

    public double getAngle() {
        return angle % 360;
    }

    public void setPositiveAngle() {
        this.angle += 5;
    }
    public void setNegativeAngle() {
        this.angle -= 5;
    }

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }
}
