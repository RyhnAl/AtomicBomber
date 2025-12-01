package view;

import controller.GameController;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.*;
import view.Animations.*;
import javafx.scene.control.Label;
import view.Explosion.PlaneExplosion;

import java.util.Random;


public class GameLauncher extends Application {
    public static Stage stage;
    public Pane pane;
    public Scene scene;
    public Plane plane;
    public Game game;
    public Text killsLabel;
    public Text clusterLabel;
    public Text radioactiveBombLabel;
    public Text waveLabel;
    public HBox hBox;
    public VBox vBox;
    public User user;
    private boolean pause = false;
    public ProgressBar progressBar;
    private double progress = 0;
    public boolean freeze = false;
    public Freeze freezeAnime;
    private double migTime;
    private MediaPlayer music;
    public static boolean blackAndWhite = false;
    public GameLauncher(User user, int hardshipLevel, int wave, boolean isNewGame) {
        if (isNewGame)
            this.game = new Game(user, hardshipLevel, wave, this);
        else
            this.game = user.getGame();
        this.user = user;
        Game.setPlayingGame(this.game);
    }

    @Override
    public void start(Stage stage) throws Exception {
        GameLauncher.stage = stage;
        Pane pane1 = new Pane();
        this.pane = pane1;
        setSize(pane);
        pane.setBackground(new Background(setBackgroundImage()));
        createPlane();
        game.setPlane(plane);
        pane.getChildren().add(this.plane);
        Scene scene1 = new Scene(pane);
        this.scene = scene1;
        if (Game.getPlayingGame().getHardshipLevel() == 1)
            migTime = 10;
        else if (Game.getPlayingGame().getHardshipLevel() == 2)
            migTime = 7.5;
        else if (Game.getPlayingGame().getHardshipLevel() == 3)
            migTime = 5;
        if (game.getWave() == 1) {
            user.setWave(1);
            wave1();
        } else if (game.getWave() == 2) {
            user.setWave(2);
            wave2();
        } else if (game.getWave() == 3) {
            user.setWave(3);
            wave3();
        }
        if (!user.isMuted()) {
            Media media = new Media(getClass().getResource("/Media/defultMusic.mp3").toString());
            musicPlay(media);
        }
        this.hBox = createHbox(game.getWave());
        Result.endWave = 1;
        pane.getChildren().add(hBox);
        stage.setScene(scene);
        stage.centerOnScreen();
        if (blackAndWhite == true) {
            ColorAdjust grayscale = new ColorAdjust();
            grayscale.setSaturation(-1);
            stage.getScene().getRoot().setEffect(grayscale);
        }
        stage.show();
        plane.requestFocus();
    }

    public void wave3() {
        Label label = new Label("mig is coming!...");
        label.setLayoutX(600);
        label.setLayoutY(100);
        label.setTextFill(Color.RED);
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(migTime - 3), e -> {
            label.setVisible(true);
            pane.getChildren().add(label);
        }), new KeyFrame(Duration.seconds(migTime), e -> {
            label.setVisible(false);
        }));
        timeline.setCycleCount(1);
        timeline.play();
        Timeline fighters = new Timeline(new KeyFrame(Duration.seconds(migTime), actionEvent -> createFighter()));
        fighters.setCycleCount(1);
        fighters.play();

        Timeline tanks = new Timeline(new KeyFrame(Duration.seconds(2), actionEvent -> createTank(true)));
        tanks.setCycleCount(3);
        tanks.play();

        Timeline trucks = new Timeline(new KeyFrame(Duration.seconds(3), actionEvent -> createTruck()));
        trucks.setCycleCount(2);
        trucks.play();

        Timeline buildings = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createBuilding()));
        buildings.setCycleCount(1);
        buildings.play();

        Timeline trees = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createTree()));
        trees.setCycleCount(2);
        trees.play();

        Timeline trenches = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createTrench()));
        trenches.setCycleCount(1);
        trenches.play();
        game.setWave(3);
        user.setWave(3);
        Result.endWave = 3;
        tanks.setOnFinished(actionEvent -> {
            ShootingPlaneMissile.wave2Completed = true;
        });

        this.waveLabel.setText("wave: 3");
    }

    public void wave2() {
        Timeline tanks = new Timeline(new KeyFrame(Duration.seconds(2), actionEvent -> createTank(true)));
        tanks.setCycleCount(3);
        tanks.play();

        Timeline trucks = new Timeline(new KeyFrame(Duration.seconds(3), actionEvent -> createTruck()));
        trucks.setCycleCount(2);
        trucks.play();

        Timeline buildings = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createBuilding()));
        buildings.setCycleCount(1);
        buildings.play();

        Timeline trees = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createTree()));
        trees.setCycleCount(2);
        trees.play();

        Timeline trenches = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createTrench()));
        trenches.setCycleCount(1);
        trenches.play();

        game.setWave(2);
        user.setWave(2);
        Result.endWave = 2;
        tanks.setOnFinished(actionEvent -> {
            ShootingPlaneMissile.wave2Completed = true;
        });

        this.waveLabel.setText("wave: 2");
    }

    public void wave1() {
        Timeline tanks = new Timeline(new KeyFrame(Duration.seconds(2), actionEvent -> createTank(false)));
        tanks.setCycleCount(3);
        tanks.play();

        Timeline trucks = new Timeline(new KeyFrame(Duration.seconds(3), actionEvent -> createTruck()));
        trucks.setCycleCount(2);
        trucks.play();

        Timeline buildings = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createBuilding()));
        buildings.setCycleCount(1);
        buildings.play();

        Timeline trees = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createTree()));
        trees.setCycleCount(2);
        trees.play();

        Timeline trenches = new Timeline(new KeyFrame(Duration.seconds(0.01), actionEvent -> createTrench()));
        trenches.setCycleCount(1);
        trenches.play();
    }

    private void createTrench() {
        Trench trench = new Trench();
        trench.setTrenchAnimation(new TrenchAnimation(game, pane, plane, trench));
        trench.getTrenchAnimation().play();
        game.addToAnimations(trench.getTrenchAnimation());
        game.addToTrenchs(trench);
        if (game.trench == null)
            game.trench = trench;
        pane.getChildren().add(trench);
    }

    private void createTree() {
        Tree tree = new Tree();
        tree.setTreeAnimation(new TreeAnimation(game, pane, plane, tree));
        tree.getTreeAnimation().play();
        game.addToAnimations(tree.getTreeAnimation());
        game.addToTrees(tree);
        if (game.tree1 == null)
            game.tree1 = tree;
        else
            game.tree2 = tree;
        pane.getChildren().add(tree);
    }

    private void createBuilding() {
        Building building = new Building();
        building.setBuildingAnimation(new BuildingAnimation(game, pane, plane, building));
        building.getBuildingAnimation().play();
        game.addToAnimations(building.getBuildingAnimation());
        game.addToBuildings(building);
        if (game.building == null)
            game.building = building;
        pane.getChildren().add(building);
    }

    private void createTruck() {
        Truck truck = new Truck();
        truck.setTruckAnimation(new TruckAnimation(game, pane, truck, plane));
        truck.getTruckAnimation().play();
        game.addToAnimations(truck.getTruckAnimation());
        game.addToTrucks(truck);
        if (game.truck1 == null)
            game.truck1 = truck;
        else
            game.truck2 = truck;
        pane.getChildren().add(truck);
    }

    public void musicPlay(Media media) {
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        this.music = mediaPlayer;
        mediaPlayer.setAutoPlay(true);
        mediaPlayer.setCycleCount(-1);
    }

    public void createTank(boolean specialTank) {
        Tank tank = new Tank(0, 455);
        tank.setTankAnimation(new TankAnimation(game, pane, plane, tank, specialTank));
        tank.getTankAnimation().play();
        game.addToAnimations(tank.getTankAnimation());
        game.addToTanks(tank);
        if (game.tank1 == null)
            game.tank1 = tank;
        else if (game.tank2 == null)
            game.tank2 = tank;
        else
            game.tank3 = tank;
        pane.getChildren().add(tank);
    }
    public void setSize(Pane pane) {
        pane.setMaxHeight(600);
        pane.setMaxWidth(1200);
        pane.setMinHeight(600);
        pane.setMinWidth(1200);
    }
    public void createPlane() {
        Plane plane1 = new Plane();
        this.plane = plane1;
        this.plane.setOnKeyPressed(event -> {
            if ((event.getCode() == KeyCode.UP && !pause) || (event.getCode() == KeyCode.W && !pause)) {
                this.plane.setNegativeAngle();
                this.plane.setRotate(this.plane.getAngle());
            } else if ((event.getCode() == KeyCode.DOWN && !pause) || event.getCode() == KeyCode.S && !pause) {
                this.plane.setPositiveAngle();
                this.plane.setRotate(this.plane.getAngle());
            } else if ((event.getCode() == KeyCode.RIGHT && plane.getAngle() >= 90 && plane.getAngle() <= 270 && !pause) ||
                    (event.getCode() == KeyCode.RIGHT && plane.getAngle() >= -270 && plane.getAngle() <= -90 && !pause)
                    || (event.getCode() == KeyCode.D && plane.getAngle() >= -270 && plane.getAngle() <= -90 && !pause)
                    || (event.getCode() == KeyCode.D && plane.getAngle() >= -270 && plane.getAngle() <= -90 && !pause)){
                if(plane.getTranslateX() >= 1190){
                    plane.setTranslateX(-50);
                } else if (plane.getTranslateY() >= 460) {
                    MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/explosion.wav").toString()));
                    mediaPlayer.setAutoPlay(true);
                    PlaneExplosion planeExplosion = new PlaneExplosion(plane, pane);
                    game.addToAnimations(planeExplosion);
                    planeExplosion.play();
                    Result.winOrLose = "You lose :(";
                    stopAnimations();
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
                } else {
                    double x = this.plane.getTranslateX() - (10 * Math.cos(Math.toRadians(this.plane.getAngle())));
                    double y = this.plane.getTranslateY() - (10 * Math.sin(Math.toRadians(this.plane.getAngle())));
                    this.plane.setTranslateX(x);
                    this.plane.setTranslateY(y);
                }
            } else if ((event.getCode() == KeyCode.LEFT && plane.getAngle() >= 90 && plane.getAngle() <= 270 && !pause) ||
                    (event.getCode() == KeyCode.LEFT && plane.getAngle() >= -270 && plane.getAngle() <= -90 && !pause) ||
                    (event.getCode() == KeyCode.A && plane.getAngle() >= 90 && plane.getAngle() <= 270 && !pause) ||
                    (event.getCode() == KeyCode.A && plane.getAngle() >= -270 && plane.getAngle() <= -90 && !pause)) {
                if(plane.getTranslateX() <= -50){
                    plane.setTranslateX(1190);
                } else if (plane.getTranslateY() >= 460) {
                    MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/explosion.wav").toString()));
                    mediaPlayer.setAutoPlay(true);
                    PlaneExplosion planeExplosion = new PlaneExplosion(plane, pane);
                    game.addToAnimations(planeExplosion);
                    planeExplosion.play();
                    Result.winOrLose = "You lose :(";
                    stopAnimations();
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
                } else {
                    double x = this.plane.getTranslateX() + (10 * Math.cos(Math.toRadians(this.plane.getAngle())));
                    double y = this.plane.getTranslateY() + (10 * Math.sin(Math.toRadians(this.plane.getAngle())));
                    this.plane.setTranslateX(x);
                    this.plane.setTranslateY(y);
                }
            } else if ((event.getCode() == KeyCode.RIGHT && !pause) || (event.getCode() == KeyCode.D && !pause)) {
                if(plane.getTranslateX() >= 1190){
                    plane.setTranslateX(-50);
                } else if (plane.getTranslateY() >= 460) {
                    MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/explosion.wav").toString()));
                    mediaPlayer.setAutoPlay(true);
                    PlaneExplosion planeExplosion = new PlaneExplosion(plane, pane);
                    game.addToAnimations(planeExplosion);
                    planeExplosion.play();
                    Result.winOrLose = "You lose :(";
                    stopAnimations();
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
                } else {
                    double x = this.plane.getTranslateX() + (10 * Math.cos(Math.toRadians(this.plane.getAngle())));
                    double y = this.plane.getTranslateY() + (10 * Math.sin(Math.toRadians(this.plane.getAngle())));
                    this.plane.setTranslateX(x);
                    this.plane.setTranslateY(y);
                }
            } else if ((event.getCode() == KeyCode.LEFT && !pause) || (event.getCode() == KeyCode.A && !pause)) {
                if (plane.getTranslateX() <= -50) {
                    plane.setTranslateX(1190);
                } else if (plane.getTranslateY() >= 460) {
                    MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/explosion.wav").toString()));
                    mediaPlayer.setAutoPlay(true);
                    PlaneExplosion planeExplosion = new PlaneExplosion(plane, pane);
                    game.addToAnimations(planeExplosion);
                    planeExplosion.play();
                    Result.winOrLose = "You lose :(";
                    stopAnimations();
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
                } else {
                    double x = this.plane.getTranslateX() - (10 * Math.cos(Math.toRadians(this.plane.getAngle())));
                    double y = this.plane.getTranslateY() - (10 * Math.sin(Math.toRadians(this.plane.getAngle())));
                    this.plane.setTranslateX(x);
                    this.plane.setTranslateY(y);
                }
            } else if (event.getCode() == KeyCode.SPACE && !pause) {
                PlaneMissile planeMissile = new PlaneMissile(plane);
                int index = pane.getChildren().indexOf(plane);
                planeMissile.setShootingPlaneMissiles(new ShootingPlaneMissile(pane, game, plane, planeMissile, this));
                planeMissile.getShootingPlaneMissiles().play();
                pane.getChildren().add(index, planeMissile);
                game.getUser().setShoots();
                game.setShoots();
                Result.shoots ++;
            } else if (event.getCode() == KeyCode.R && !pause) {
                if (game.getNumberOfRadioActiveBombs() > 0) {
                    RadioActiveBomb radioActiveBomb = new RadioActiveBomb(plane);
                    int index = pane.getChildren().indexOf(plane);
                    radioActiveBomb.setShootingRadioActiveBomb(new ShootingRadioActiveBomb(pane, game, plane, radioActiveBomb, this));
                    radioActiveBomb.getShootingRadioActiveBomb().play();
                    pane.getChildren().add(index, radioActiveBomb);
                    game.getUser().setShoots();
                    game.useNukeBomb();
                    radioactiveBombLabel.setText("number of radio active bombs: " + game.getNumberOfRadioActiveBombs());
                    game.getUser().setShoots();
                    game.setShoots();
                    Result.shoots ++;
                }
            } else if (event.getCode() == KeyCode.C && !pause) {
                if (game.getNumberOfClusterBombs() > 0) {
                    for (int i = 0; i < 13; i++) {
                        ClusterBomb clusterBomb = new ClusterBomb(plane);
                        int indx = pane.getChildren().indexOf(plane);
                        ShootingClusterBomb shootingClusterBomb = new ShootingClusterBomb(pane, game, plane, clusterBomb, this, i * 15);
                        clusterBomb.setShootingClusterBomb(shootingClusterBomb);
                        game.addToAnimations(clusterBomb.getShootingClusterBomb());
                        clusterBomb.getShootingClusterBomb().play();
                        pane.getChildren().add(indx, clusterBomb);
                    }
                    game.useClusterBomb();
                    clusterLabel.setText("number of cluster bombs: " + game.getNumberOfClusterBombs());
                    game.getUser().setShoots();
                    game.setShoots();
                    Result.shoots ++;
                }
            } else if (event.getCode() == KeyCode.K && !pause) {
                pause = true;
                stopAnimations();
                vBox = createPauseVBox();
                pane.getChildren().add(vBox);
            } else if (event.getCode() == KeyCode.TAB && !pause) {
                if (freeze == true) {
                    unpauseAnimations();
                    freeze = false;
                    freezeAnime.getFreezeAnimation().stop();
                    pane.getChildren().remove(freezeAnime);
                } else if (progressBar.getProgress() == 1.0) {
                    stopAnimations();
                    freeze = true;
                    progress = 0;
                    progressBar.setProgress(0);
                    Freeze freeze1 = new Freeze();
                    freezeAnime = freeze1;
                    freeze1.setFreezeAnimation(new FreezeAnimation(freeze1, pane,
                            "/Images/airblast2.png", "/Images/airblast3.png", "/Images/airblast4.png"));
                    freeze1.getFreezeAnimation().play();
                    game.addToAnimations(freeze1.getFreezeAnimation());
                    pane.getChildren().add(freeze1);
                }
            } else if (event.getCode() == KeyCode.P && !pause) {
                if (game.getWave() == 1) {
                    deleteEverything();
                    resultEndWave2();
                    wave2();
                } else if (game.getWave() == 2) {
                    deleteEverything();
                    resultEndWave3();
                    wave3();
                }
            } else if (event.getCode() == KeyCode.G && !pause) {
                game.setNumberOfRadioActiveBombs();
                radioactiveBombLabel.setText("number of radio active bomb: " + game.getNumberOfRadioActiveBombs());
            } else if (event.getCode() == KeyCode.CONTROL && !pause) {
                game.setNumberOfClusterBombs();
                radioactiveBombLabel.setText("number of cluster bomb: " + game.getNumberOfClusterBombs());
            } else if (event.getCode() == KeyCode.T && !pause) {
                createRandomTank();
            }
        });
    }

    private void createRandomTank() {
        Random random = new Random();
        int randomNumberForX = random.nextInt(1150);
        Tank tank = new Tank(randomNumberForX, 455);
        tank.setTankAnimation(new TankAnimation(game, pane, plane, tank, false));
        tank.getTankAnimation().play();
        game.addToAnimations(tank.getTankAnimation());
        game.addToTanks(tank);
        pane.getChildren().add(tank);
        game.Ttanks.add(tank);
    }

    public void deleteEverything() {
        pane.getChildren().remove(game.tank1);
        game.tank1 = null;
        pane.getChildren().remove(game.tank2);
        game.tank2 = null;
        pane.getChildren().remove(game.tank3);
        game.tank3 = null;
        pane.getChildren().remove(game.truck1);
        game.truck1 = null;
        pane.getChildren().remove(game.truck2);
        game.truck2 = null;
        pane.getChildren().remove(game.trench);
        game.trench = null;
        pane.getChildren().remove(game.building);
        game.building = null;
        pane.getChildren().remove(game.tree1);
        game.tree1 = null;
        pane.getChildren().remove(game.tree2);
        game.tree2 = null;
    }
    public void stopAnimations() {
        if (game.tank1 != null)
            game.tank1.getTankAnimation().pause();
        if (game.tank2 != null)
            game.tank2.getTankAnimation().pause();
        if (game.tank3 != null)
            game.tank3.getTankAnimation().pause();
        if (game.truck1 != null)
            game.truck1.getTruckAnimation().pause();
        if (game.truck2 != null)
            game.truck2.getTruckAnimation().pause();
        if (game.getFighter() != null)
            game.getFighter().getFighterAnimation().pause();
        if (game.Ttanks != null) {
            for (Tank tank : game.Ttanks) {
                tank.getTankAnimation().pause();
            }
        }
    }

    private void unpauseAnimations() {
        if (game.tank1 != null)
            game.tank1.getTankAnimation().play();
        if (game.tank2 != null)
            game.tank2.getTankAnimation().play();
        if (game.tank3 != null)
            game.tank3.getTankAnimation().play();
        if (game.truck1 != null)
            game.truck1.getTruckAnimation().play();
        if (game.truck2 != null)
            game.truck2.getTruckAnimation().play();
        if (game.getFighter() != null)
            game.getFighter().getFighterAnimation().play();
        if (game.Ttanks != null) {
            for (Tank tank : game.Ttanks) {
                tank.getTankAnimation().play();
            }
        }
    }
    public BackgroundImage setBackgroundImage() {
        Image image = new Image(GameLauncher.class.getResource("/Images/newBackground.png").toExternalForm() ,
                1200 ,
                600 ,
                false ,
                false);
        BackgroundImage backgroundImage = new BackgroundImage(image ,
                BackgroundRepeat.NO_REPEAT ,
                BackgroundRepeat.NO_REPEAT ,
                BackgroundPosition.DEFAULT ,
                BackgroundSize.DEFAULT);
        return backgroundImage;
    }
    public void createFighter() {
        Fighter fighter = new Fighter(0, 10);
        fighter.setFighterAnimation(new FighterAnimation(game, pane, plane, fighter));
        fighter.getFighterAnimation().play();
        game.addToAnimations(fighter.getFighterAnimation());
        game.setFighter(fighter);
        pane.getChildren().add(fighter);
    }
    private HBox createHbox(int waveNum) {
        HBox hBox = new HBox();
        killsLabel = new Text("kills: 0");
        clusterLabel = new Text("number of cluster: 0");
        radioactiveBombLabel = new Text("number of radioactiveBombs: 0");
        waveLabel = new Text("wave: " + waveNum);
        ProgressBar progressBar1 = new ProgressBar(0);
        progressBar = progressBar1;
        hBox.getChildren().add(progressBar1);
        hBox.setAlignment(Pos.CENTER);
        hBox.setSpacing(30);
        hBox.getChildren().add(killsLabel);
        hBox.getChildren().add(clusterLabel);
        hBox.getChildren().add(radioactiveBombLabel);
        hBox.getChildren().add(waveLabel);
        hBox.setLayoutX(200);
        hBox.setLayoutY(0);
        return hBox;
    }
    public VBox createPauseVBox() {
        VBox vbox = new VBox(10);
        vbox.setAlignment(Pos.CENTER);
        Button button1 = new Button("Save and Exit");
        button1.setOnMouseClicked(e -> {
            User.getLoggedInUser().saveGame(game);
            MainMenu mainMenu = new MainMenu();
            try {
                mainMenu.start(LoginMenu.stage);
            } catch (Exception ev) {
                ev.printStackTrace();
            }
        });
        Button button2 = new Button("Exit");
        button2.setOnMouseClicked(e -> {
            MainMenu mainMenu = new MainMenu();
            try {
                mainMenu.start(LoginMenu.stage);
            } catch (Exception ev) {
                ev.printStackTrace();
            }
        });
        Button button3 = new Button("music 1");
        button3.setOnMouseClicked(e -> {
            if (!user.isMuted()) {
                this.music.stop();
                Media media = new Media(getClass().getResource("/Media/Music1.mp3").toString());
                musicPlay(media);
            }
        });
        Button button4 = new Button("music 2");
        button4.setOnMouseClicked(e -> {
            if (!user.isMuted()) {
                this.music.stop();
                Media media = new Media(getClass().getResource("/Media/Music2.mp3").toString());
                musicPlay(media);
            }
        });
        Button button5 = new Button("music 3");
        button5.setOnMouseClicked(e -> {
            if (!user.isMuted()) {
                this.music.stop();
                Media media = new Media(getClass().getResource("/Media/Music3.mp3").toString());
                musicPlay(media);
            }
        });
        Button button6 = new Button("stop music");
        button6.setOnMouseClicked(e -> {
            if (!user.isMuted()) {
                this.music.pause();
                user.setMuted(true);
            } else {
                this.music.play();
                user.setMuted(false);
            }
        });
        Button button7 = new Button("key guide");
        button7.setOnMouseClicked(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("display key guide");
            alert.setHeaderText("key guids:");
            alert.setContentText("R : radio active\n" +
                    "C : cluster\n" +
                    "TAB : frieze\n" +
                    "G : add radio active\n" +
                    "CTRL : add cluster\n" +
                    "K : open pause menu\n" +
                    "P : Reject wave\n"  +
                    "T : add tank\n");
            alert.showAndWait();
        });
        Button button8 = new Button("back");
        button8.setOnMouseClicked(e -> {
            pause = false;
            unpauseAnimations();
            pane.getChildren().remove(vBox);
            plane.requestFocus();
        });
        vbox.setLayoutX(580);
        vbox.setLayoutY(100);
        vbox.getChildren().addAll(button1, button2, button3, button4, button5, button6, button7, button8);
        return vbox;
    }
    public void resultEndWave2() {
        Label label1 = new Label("wave 2");
        Label label = new Label("accuracy: " + game.getUser().getAccuracy());
        label.setLayoutX(600);
        label.setLayoutY(210);
        label1.setLayoutX(600);
        label1.setLayoutY(200);
        label1.setTextFill(Color.GREEN);
        label.setTextFill(Color.GREEN);
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
            label.setVisible(true);
            label1.setVisible(true);
            pane.getChildren().add(label);
            pane.getChildren().add(label1);
        }), new KeyFrame(Duration.seconds(5), e -> {
            label.setVisible(false);
            label1.setVisible(false);
        }));
        timeline.setCycleCount(1);
        timeline.play();
    }
    public void resultEndWave3() {
        Label label1 = new Label("wave 3");
        Label label = new Label("accuracy: " + game.getUser().getAccuracy());
        label.setLayoutX(600);
        label.setLayoutY(210);
        label1.setLayoutX(600);
        label1.setLayoutY(200);
        label1.setTextFill(Color.GREEN);
        label.setTextFill(Color.GREEN);
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
            label.setVisible(true);
            label1.setVisible(true);
            pane.getChildren().add(label);
            pane.getChildren().add(label1);
        }), new KeyFrame(Duration.seconds(5), e -> {
            label.setVisible(false);
            label1.setVisible(false);
        }));
        timeline.setCycleCount(1);
        timeline.play();
    }

    public double getFillProgress() {
        return progress;
    }

    public void setFillProgress() {
        this.progress += 0.2;
    }
}