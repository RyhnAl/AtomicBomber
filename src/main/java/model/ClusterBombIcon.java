package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.Animations.RisingClusterBomb;

public class ClusterBombIcon extends Rectangle {
    private RisingClusterBomb risingClusterBomb;

    public ClusterBombIcon(Trench trench) {
        super(28,28);
        setX(trench.getX() + 6);
        setY(trench.getY() + 2);
        this.setFill(new ImagePattern(new Image(RadioactiveBombIcon.class.getResource("/Images/bonuscluster.png").toExternalForm())));
    }

    public RisingClusterBomb getRisingClusterBomb() {
        return risingClusterBomb;
    }

    public void setRisingClusterBomb(RisingClusterBomb risingClusterBomb) {
        this.risingClusterBomb = risingClusterBomb;
    }
}
