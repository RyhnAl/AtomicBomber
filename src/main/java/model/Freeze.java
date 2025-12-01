package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.FreezeAnimation;


public class Freeze extends Rectangle {
    private FreezeAnimation freezeAnimation;

    public Freeze() {
        super(100,100);
        setX(550);
        setY(250);
        this.setFill(new ImagePattern(new Image(Fighter.class.getResource("/Images/airblast1.png").toExternalForm())));
    }

    public FreezeAnimation getFreezeAnimation() {
        return freezeAnimation;
    }

    public void setFreezeAnimation(FreezeAnimation freezeAnimation) {
        this.freezeAnimation = freezeAnimation;
    }
}
