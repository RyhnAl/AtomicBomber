package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.TrenchAnimation;

import java.util.Random;

public class Trench extends Rectangle {
    private TrenchAnimation trenchAnimation;
    private boolean isHit = false;

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }
    public Trench() {
        super(48, 40);
        Random random = new Random();
        int randomNumberForX = random.nextInt(1000) + 100;
        setY(450);
        setX((double) randomNumberForX);
        this.setFill(new ImagePattern(new Image(Building.class.getResource("/Images/trench.png").toExternalForm())));
    }

    public TrenchAnimation getTrenchAnimation() {
        return trenchAnimation;
    }

    public void setTrenchAnimation(TrenchAnimation trenchAnimation) {
        this.trenchAnimation = trenchAnimation;
    }
}
