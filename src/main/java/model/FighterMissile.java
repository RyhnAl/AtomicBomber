package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import view.Animations.ShootingFighterMissile;
import javafx.scene.shape.Rectangle;


import java.awt.*;

public class FighterMissile extends Rectangle {
    private ShootingFighterMissile fighterMissile;
    public FighterMissile(Fighter fighter) {
        super(30 , 7);
        setX(fighter.getX() + 40);
        setY(fighter.getY() + 2);
        this.setFill(new ImagePattern(new Image(FighterMissile.class.getResource("/Images/rocket.png").toExternalForm())));
    }

    public ShootingFighterMissile getFighterMissile() {
        return fighterMissile;
    }

    public void setFighterMissile(ShootingFighterMissile fighterMissile) {
        this.fighterMissile = fighterMissile;
    }
}
