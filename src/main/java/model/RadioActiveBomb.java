package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.ShootingRadioActiveBomb;

public class RadioActiveBomb extends Rectangle {
    private ShootingRadioActiveBomb shootingRadioActiveBomb;
    public RadioActiveBomb(Plane plane) {
        super(14, 7);
        setX(plane.getTranslateX() + 25);
        setY(plane.getTranslateY() + 2);
        this.setFill(new ImagePattern(new Image(RadioActiveBomb.class.getResource("/Images/nukebomb.png").toExternalForm())));
    }

    public ShootingRadioActiveBomb getShootingRadioActiveBomb() {
        return shootingRadioActiveBomb;
    }

    public void setShootingRadioActiveBomb(ShootingRadioActiveBomb shootingRadioActiveBomb) {
        this.shootingRadioActiveBomb = shootingRadioActiveBomb;
    }
}
