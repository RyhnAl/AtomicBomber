package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.BuildingAnimation;
import java.util.Random;

public class Building extends Rectangle {
    private BuildingAnimation buildingAnimation;
    private boolean isHit = false;

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }

    public Building() {
        super(48, 40);
        Random random = new Random();
        int randomNumberForX = random.nextInt(1000) + 100;
        setY(450);
        setX((double) randomNumberForX);
        this.setFill(new ImagePattern(new Image(Building.class.getResource("/Images/building.png").toExternalForm())));
    }

    public BuildingAnimation getBuildingAnimation() {
        return buildingAnimation;
    }

    public void setBuildingAnimation(BuildingAnimation buildingAnimation) {
        this.buildingAnimation = buildingAnimation;
    }
}
