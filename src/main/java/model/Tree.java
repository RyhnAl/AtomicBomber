package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.TreeAnimation;

import java.util.Random;

public class Tree extends Rectangle {
    private TreeAnimation treeAnimation;
    private boolean isHit = false;

    public boolean isHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }
    public Tree() {
        super(18, 35);
        Random random = new Random();
        int randomNumberForX = random.nextInt(1101);
        setY(430);
        setX((double) randomNumberForX);
        this.setFill(new ImagePattern(new Image(Building.class.getResource("/Images/tree.png").toExternalForm())));
    }

    public TreeAnimation getTreeAnimation() {
        return treeAnimation;
    }

    public void setTreeAnimation(TreeAnimation treeAnimation) {
        this.treeAnimation = treeAnimation;
    }
}
