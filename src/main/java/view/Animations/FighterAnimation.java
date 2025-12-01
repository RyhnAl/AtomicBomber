package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.*;

public class FighterAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final Fighter fighter;
    private final int duration = 10000;
    private double vSpeed;
    private int radius;
    public FighterAnimation(Game game, Pane pane, Plane plane, Fighter fighter) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.fighter = fighter;
        this.vSpeed = 0.5;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }
    protected boolean isShooted = false;
    @Override
    protected void interpolate(double frac) {
        if (game.getUser().getHardshipLevel() == 1) {
            fighter.setY(fighter.getY());
            fighter.setX(fighter.getX() + vSpeed);
            if (fighter.getX() >= 1190) {
                fighter.setX(0);
            }
            radius = 100;
        } else if (game.getUser().getHardshipLevel() == 2) {
            fighter.setY(fighter.getY());
            fighter.setX(fighter.getX() + vSpeed);
            if (fighter.getX() >= 1190) {
                fighter.setX(0);
            }
            radius = 200;
        } else if (game.getUser().getHardshipLevel() == 3) {
            fighter.setY(fighter.getY());
            fighter.setX(fighter.getX() + vSpeed);
            if (fighter.getX() >= 1190) {
                fighter.setX(0);
            }
            radius = 300;
        }

        double deltaX = fighter.getX() - plane.getTranslateX();
        double deltaY = fighter.getY() - plane.getTranslateY();
        if (Math.sqrt(deltaX * deltaX + deltaY * deltaY) <= radius && !isShooted && !game.getGameLauncher().freeze) {
            generateMissiles();
            isShooted = true;
        }
    }

    private void generateMissiles() {
        for (int i = 0; i < 13; i++) {
            FighterMissile fighterMissile = new FighterMissile(fighter);
            int indx = pane.getChildren().indexOf(fighter);
            ShootingFighterMissile shootingFighterMissile = new ShootingFighterMissile(pane, game, fighter, plane, fighterMissile, i * 15);
            fighterMissile.setFighterMissile(shootingFighterMissile);
            game.addToAnimations(fighterMissile.getFighterMissile());
            fighterMissile.getFighterMissile().play();
            pane.getChildren().add(indx, fighterMissile);
        }
    }
}
