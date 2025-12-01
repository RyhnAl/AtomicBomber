package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;
import model.Plane;
import model.Tank;
import model.TankMissiles;

public class TankAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Plane plane;
    private final Tank tank;
    private final int duration = 10000;
    private double vSpeed;
    private boolean specialTank;
    private int radius;
    public TankAnimation(Game game, Pane pane, Plane plane, Tank tank, boolean specialTank) {
        this.game = game;
        this.pane = pane;
        this.plane = plane;
        this.tank = tank;
        this.specialTank = specialTank;
        this.vSpeed = 0.5;
        this.setCycleCount(-1);
        this.setCycleDuration(Duration.millis(duration));
    }


    protected boolean isShooted = false;
    @Override
    protected void interpolate(double frac) {
        if (game.getUser().getHardshipLevel() == 1) {
            tank.setY(tank.getY());
            tank.setX(tank.getX() + vSpeed);
            if (tank.getX() >= 1190) {
                tank.setX(0);
            }
            radius = 100;
        } else if (game.getUser().getHardshipLevel() == 2) {
            tank.setY(tank.getY());
            tank.setX(tank.getX() + (2 * vSpeed));
            if (tank.getX() >= 1190) {
                tank.setX(0);
            }
            radius = 200;
        } else if (game.getUser().getHardshipLevel() == 3) {
            tank.setY(tank.getY());
            tank.setX(tank.getX() + (3 * vSpeed));
            if (tank.getX() >= 1190) {
                tank.setX(0);
            }
            radius = 300;
        }

        double deltaX = Math.abs(tank.getX() - plane.getTranslateX());
        double deltaY = Math.abs(tank.getY() - plane.getTranslateY());

        if (Math.sqrt(deltaX * deltaX + deltaY * deltaY) <= radius && !isShooted && this.specialTank && !game.getGameLauncher().freeze) {
            for (int i = 0 ; i < 7 ; i++) {
                if (i == 0) {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 22.5);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                } else if (i == 1) {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 45);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                } else if (i == 2) {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 67.5);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                } else if (i == 3) {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 90);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                } else if (i== 4) {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 112.5);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                } else if (i == 5) {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 135);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                } else {
                    TankMissiles tankMissiles = new TankMissiles(tank);
                    int indx = pane.getChildren().indexOf(tank);
                    ShootingTankMissiles shootingTankMissiles = new ShootingTankMissiles(pane, tank, plane, tankMissiles, deltaX, deltaY, game, 157.5);
                    tankMissiles.setShootingTankMissiles(shootingTankMissiles);
                    game.addToAnimations(tankMissiles.getShootingTankMissiles());
                    tankMissiles.getShootingTankMissiles().play();
                    pane.getChildren().add(indx, tankMissiles);
                }
            }
            isShooted = true;
        }
    }
}
