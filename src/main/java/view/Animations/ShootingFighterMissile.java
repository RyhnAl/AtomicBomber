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

public class ShootingFighterMissile extends Transition {
    private final Pane pane;
    private final Game game;
    private final Fighter fighter;
    private final Plane plane;
    private final FighterMissile fighterMissile;
    private int duration = 10000;
    private double angle;

    public ShootingFighterMissile(Pane pane, Game game, Fighter fighter, Plane plane, FighterMissile fighterMissile, double angle) {
        this.pane = pane;
        this.game = game;
        this.fighter = fighter;
        this.plane = plane;
        this.fighterMissile = fighterMissile;
        this.angle = angle;
        this.setCycleDuration(Duration.millis(duration));
        this.setCycleCount(-1);
    }

    @Override
    protected void interpolate(double frac) {
        double x = this.fighterMissile.getX() - (3 * Math.cos(this.angle));
        double y = this.fighterMissile.getY() - (3 * Math.sin(this.angle));
        this.fighterMissile.setX(x);
        this.fighterMissile.setY(y);
        if (plane.getBoundsInParent().intersects(fighterMissile.getBoundsInParent()) && !plane.isHit()) {
            MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/explosion.wav").toString()));
            mediaPlayer.setAutoPlay(true);
            PlaneExplosion planeExplosion = new PlaneExplosion(plane, pane);
            game.addToAnimations(planeExplosion);
            planeExplosion.play();
            pane.getChildren().remove(fighterMissile);
            this.stop();
            Result.winOrLose = "You lose :(";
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
