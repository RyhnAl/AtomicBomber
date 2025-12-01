package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.RisingRadioactiveBomb;
import javafx.scene.shape.Rectangle;

public class RadioactiveBombIcon extends Rectangle {
    private RisingRadioactiveBomb risingRadioactiveBomb;
    public RadioactiveBombIcon(Building building) {
        super(28,28);
        setX(building.getX() + 6);
        setY(building.getY() + 2);
        this.setFill(new ImagePattern(new Image(RadioactiveBombIcon.class.getResource("/Images/bonusnuke.png").toExternalForm())));
    }

    public RisingRadioactiveBomb getRisingRadioactiveBomb() {
        return risingRadioactiveBomb;
    }

    public void setRisingRadioactiveBomb(RisingRadioactiveBomb risingRadioactiveBomb) {
        this.risingRadioactiveBomb = risingRadioactiveBomb;
    }
}

