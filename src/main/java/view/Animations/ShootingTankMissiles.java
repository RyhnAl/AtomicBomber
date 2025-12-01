package view.Animations;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import model.*;
import view.EndGameMenu;
import view.Explosion.PlaneExplosion;
import view.LoginMenu;

public class ShootingTankMissiles extends Transition {
    private final Pane pane;
    private final Game game;
    private final Tank tank;
    private final Plane plane;
    private final TankMissiles tankMissiles;
    private int duration = 10000;
    private double newAngle;
    public ShootingTankMissiles(Pane pane, Tank tank, Plane plane, TankMissiles tankMissiles, double deltaX, double deltaY, Game game, double newAngle) {
        this.pane = pane;
        this.newAngle = newAngle;
        this.game = game;
        this.tank = tank;
        this.plane = plane;
        this.tankMissiles = tankMissiles;
        this.setCycleDuration(Duration.millis(duration));
        this.setCycleCount(-1);
    }

    @Override
    protected void interpolate(double frac) {
        double x = this.tankMissiles.getX() + (3 * Math.cos(this.newAngle));
        double y = this.tankMissiles.getY() - (3 * Math.sin(this.newAngle));
        this.tankMissiles.setX(x);
        this.tankMissiles.setY(y);
        if (plane.getBoundsInParent().intersects(tankMissiles.getBoundsInParent()) && !plane.isHit()) {
            MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/explosion.wav").toString()));
            mediaPlayer.setAutoPlay(true);
            PlaneExplosion planeExplosion = new PlaneExplosion(plane, pane);
            game.addToAnimations(planeExplosion);
            planeExplosion.play();
            pane.getChildren().remove(tankMissiles);
            Result.winOrLose = "You lose :(";
            this.stop();
            game.getGameLauncher().stopAnimations();
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), actionEvent -> {
                EndGameMenu endGameMenu = new EndGameMenu();
                try {
                    endGameMenu.start(LoginMenu.stage);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }));
            timeline.setCycleCount(1);
            timeline.play();
        }
    }
}
