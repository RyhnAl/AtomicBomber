package model;

import view.Animations.FighterAnimation;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.TankAnimation;
import java.awt.*;

public class Fighter extends Rectangle {
    private FighterAnimation fighterAnimation;
    public Fighter(double x, double y) {
        super(x, y,60, 14);
        this.setFill(new ImagePattern(new Image(Fighter.class.getResource("/Images/fighter.png").toExternalForm())));
    }

    public FighterAnimation getFighterAnimation() {
        return fighterAnimation;
    }

    public void setFighterAnimation(FighterAnimation fighterAnimation) {
        this.fighterAnimation = fighterAnimation;
    }
}
