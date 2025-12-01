package view.Animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import model.*;
import view.Explosion.*;
import view.GameLauncher;

public class ShootingClusterBomb extends Transition {
    private final Pane pane;
    private final Game game;
    private final Plane plane;
    private int duration = 10000;
    private final ClusterBomb clusterBomb;
    private final GameLauncher gameLauncher;
    public static boolean wave2Completed = false;
    private double angle;
    protected boolean clusterexplosion = false;
    public ShootingClusterBomb(Pane pane, Game game, Plane plane, ClusterBomb clusterBomb, GameLauncher gameLauncher, double angle) {
        this.pane = pane;
        this.game = game;
        this.plane = plane;
        this.clusterBomb = clusterBomb;
        this.gameLauncher = gameLauncher;
        this.angle = angle;
        this.setCycleDuration(Duration.millis(duration));
        this.setCycleCount(-1);
    }

    @Override
    protected void interpolate(double frac) {
        double x = clusterBomb.getX() + (5 * Math.cos(angle));
        double y = clusterBomb.getY() + (5 * Math.sin(angle));
        clusterBomb.setX(x);
        clusterBomb.setY(y);

        if (game.Ttanks != null) {
            for (Tank tank : game.Ttanks) {
                if (clusterBomb.getBoundsInParent().intersects(tank.getBoundsInParent()) && !tank.isHit()) {
                    Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
                    MediaPlayer mediaPlayer = new MediaPlayer(media);
                    mediaPlayer.setAutoPlay(true);
                    tank.getTankAnimation().stop();
                    TankExplosion tankExplosion = new TankExplosion(tank, pane, "/Images/deadtank1.png", "/Images/deadtank3.png", "/Images/deadtank4.png");
                    game.addToAnimations(tankExplosion);
                    tankExplosion.play();
                    pane.getChildren().remove(clusterBomb);
                    this.stop();
                    game.setKills(5);
                    game.getUser().setKills(5);
                    game.getUser().setHardShipRank();
                    game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
                    tank.setHit(true);
                    game.getUser().setSuccessfulShot();
                    game.setSuccessfulShot();
                    Result.numOfKills += 5;
                    Result.successfulShoots ++;
                    gameLauncher.setFillProgress();
                    gameLauncher.progressBar.setProgress(gameLauncher.getFillProgress());
                }
            }
        }

        if (game.trench != null && clusterBomb.getBoundsInParent().intersects(game.trench.getBoundsInParent()) && !game.trench.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Trench trench = game.trench;
            trench.getTrenchAnimation().stop();
            TrenchExplosion trenchExplosion = new TrenchExplosion(trench, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(trenchExplosion);
            trenchExplosion.play();
            pane.getChildren().remove(clusterBomb);
            ClusterBombIcon clusterBombIcon = new ClusterBombIcon(trench);
            int indx = pane.getChildren().indexOf(trench);
            RisingClusterBomb risingClusterBomb = new RisingClusterBomb(game, pane, plane, clusterBombIcon);
            clusterBombIcon.setRisingClusterBomb(risingClusterBomb);
            game.addToAnimations(risingClusterBomb);
            clusterBombIcon.getRisingClusterBomb().play();
            pane.getChildren().add(indx, clusterBombIcon);
            this.stop();
            game.setKills(2);
            game.getUser().setKills(6);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            trench.setHit(true);
            game.trench = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.building != null && clusterBomb.getBoundsInParent().intersects(game.building.getBoundsInParent()) && !game.building.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Building building = game.building;
            building.getBuildingAnimation().stop();
            BuildingExplosion buildingExplosion = new BuildingExplosion(building, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(buildingExplosion);
            buildingExplosion.play();
            pane.getChildren().remove(clusterBomb);
            RadioactiveBombIcon radioactiveBombIcon = new RadioactiveBombIcon(building);
            int indx = pane.getChildren().indexOf(building);
            RisingRadioactiveBomb risingRadioactiveBomb = new RisingRadioactiveBomb(game, pane, plane, radioactiveBombIcon);
            radioactiveBombIcon.setRisingRadioactiveBomb(risingRadioactiveBomb);
            game.addToAnimations(risingRadioactiveBomb);
            radioactiveBombIcon.getRisingRadioactiveBomb().play();
            pane.getChildren().add(indx, radioactiveBombIcon);
            this.stop();
            game.setKills(6);
            game.getUser().setKills(6);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            building.setHit(true);
            game.building = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.truck1 != null && clusterBomb.getBoundsInParent().intersects(game.truck1.getBoundsInParent()) && !game.truck1.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Truck truck = game.truck1;
            truck.getTruckAnimation().stop();
            TruckExplosion truckExplosion = new TruckExplosion(truck, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(truckExplosion);
            truckExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            game.setKills(4);
            game.getUser().setKills(4);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            truck.setHit(true);
            game.truck1 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.truck2 != null && clusterBomb.getBoundsInParent().intersects(game.truck2.getBoundsInParent()) && !game.truck2.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Truck truck = game.truck2;
            truck.getTruckAnimation().stop();
            TruckExplosion truckExplosion = new TruckExplosion(truck, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(truckExplosion);
            truckExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            game.setKills(4);
            game.getUser().setKills(4);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            truck.setHit(true);
            game.truck2 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.tank1 != null && clusterBomb.getBoundsInParent().intersects(game.tank1.getBoundsInParent()) && !game.tank1.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Tank tank = game.tank1;
            tank.getTankAnimation().stop();
            TankExplosion tankExplosion = new TankExplosion(tank, pane, "/Images/deadtank1.png", "/Images/deadtank3.png", "/Images/deadtank4.png");
            game.addToAnimations(tankExplosion);
            tankExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            game.setKills(5);
            game.getUser().setKills(5);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            tank.setHit(true);
            game.tank1 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.tank2 != null && clusterBomb.getBoundsInParent().intersects(game.tank2.getBoundsInParent()) && !game.tank2.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Tank tank = game.tank2;
            tank.getTankAnimation().stop();
            TankExplosion tankExplosion = new TankExplosion(tank, pane, "/Images/deadtank1.png", "/Images/deadtank3.png", "/Images/deadtank4.png");
            game.addToAnimations(tankExplosion);
            tankExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            game.setKills(5);
            game.getUser().setKills(5);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            tank.setHit(true);
            game.tank2 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.tank3 != null && clusterBomb.getBoundsInParent().intersects(game.tank3.getBoundsInParent()) && !game.tank3.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Tank tank = game.tank3;
            tank.getTankAnimation().stop();
            TankExplosion tankExplosion = new TankExplosion(tank, pane, "/Images/deadtank1.png", "/Images/deadtank3.png", "/Images/deadtank4.png");
            game.addToAnimations(tankExplosion);
            tankExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            game.setKills(5);
            game.getUser().setKills(5);
            game.getUser().setHardShipRank();
            game.getGameLauncher().killsLabel.setText("kills: " + game.getKills());
            tank.setHit(true);
            game.tank3 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.tree1 != null && clusterBomb.getBoundsInParent().intersects(game.tree1.getBoundsInParent()) && !game.tree1.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Tree tree = game.tree1;
            tree.getTreeAnimation().stop();
            TreeExplosion treeExplosion = new TreeExplosion(tree, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(treeExplosion);
            treeExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            tree.setHit(true);
            game.tree1 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (game.tree2 != null && clusterBomb.getBoundsInParent().intersects(game.tree2.getBoundsInParent()) && !game.tree2.isHit()) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            Tree tree = game.tree2;
            tree.getTreeAnimation().stop();
            TreeExplosion treeExplosion = new TreeExplosion(tree, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(treeExplosion);
            treeExplosion.play();
            pane.getChildren().remove(clusterBomb);
            this.stop();
            tree.setHit(true);
            game.tree2 = null;
            game.getUser().setSuccessfulShot();
            game.setSuccessfulShot();
        } else if (clusterBomb.getY() >= 460 && clusterBomb.getX() >= 1 && clusterBomb.getY() <= 1199 && !clusterexplosion) {
            Media media = new Media(getClass().getResource("/Media/explosion.wav").toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setAutoPlay(true);
            ClusterBomb clusterBomb1 = clusterBomb;
            clusterBomb1.getShootingClusterBomb().stop();
            ClusterBombExplosion clusterBombExplosion = new ClusterBombExplosion(clusterBomb1, pane, "/Images/fire.png", "/Images/fire.png", "/Images/smoke.png");
            game.addToAnimations(clusterBombExplosion);
            clusterBombExplosion.play();
            clusterexplosion = true;
        }


        if (game.tank1 == null && game.tank2 == null && game.tank3 == null
                && game.truck1 == null && game.truck2 == null
                && game.building == null && game.trench == null
                && game.tree1 == null && game.tree2 == null) {
            if (game.getWave() == 1) {
                gameLauncher.resultEndWave2();
                gameLauncher.wave2();
            } else if (game.getWave() == 2 && wave2Completed) {
                gameLauncher.resultEndWave3();
                gameLauncher.wave3();
            } else if (game.getWave() == 3) {
                //اتمام بازی
            }
        }
    }
}
