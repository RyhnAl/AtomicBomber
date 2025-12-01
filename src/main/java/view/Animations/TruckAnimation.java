package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;
import model.Plane;
import model.Truck;

public class TruckAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Truck truck;
    private final Plane plane;
    private final int duration = 10000;
    private double vSpeed;

    public TruckAnimation(Game game, Pane pane, Truck truck, Plane plane) {
        this.game = game;
        this.pane = pane;
        this.truck = truck;
        this.plane = plane;
        this.vSpeed = 0.4;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }

    @Override
    protected void interpolate(double frac) {
        truck.setY(truck.getY());
        truck.setX(truck.getX() + vSpeed);
        if (truck.getX() >= 1190) {
            truck.setX(0);
        }
    }
}
