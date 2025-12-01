package model;

import javafx.animation.Transition;
import javafx.scene.Group;
import view.GameLauncher;

import java.util.ArrayList;

public class Game {
    private User user;
    private int wave = 1;
    private int hardshipLevel = 1;
    private Plane plane;
    private GameLauncher gameLauncher;
    private Fighter fighter;
    private int kills = 0;
    private int hardshipRank;
    private static Game playingGame;
    private ArrayList<Transition> animations = new ArrayList<>();
    private ArrayList<Tank> allTanks = new ArrayList<>();
    private ArrayList<Truck> allTrucks = new ArrayList<>();
    private ArrayList<Tree> allTrees = new ArrayList<>();
    private ArrayList<Trench> allTrenchs = new ArrayList<>();
    private ArrayList<Building> allBuildings = new ArrayList<>();
    public Tank tank1;
    public Tank tank2;
    public Tank tank3;
    public Truck truck1;
    public Truck truck2;
    public Building building;
    public Trench trench;
    public Tree tree1;
    public Tree tree2;
    public ArrayList<Tank> Ttanks = new ArrayList<>();
    private int numberOfRadioActiveBombs = 0;
    private int shoots = 0;
    private int successfulShot = 0;
    private int numberOfClusterBombs = 0;

    public Game(User user, int hardshipLevel, int wave, GameLauncher gameLauncher) {
        this.wave = wave;
        this.user = user;
        this.hardshipLevel = hardshipLevel;
        this.kills = 0;
        this.gameLauncher = gameLauncher;
    }

    public int getNumberOfRadioActiveBombs() {
        return numberOfRadioActiveBombs;
    }

    public void setNumberOfRadioActiveBombs() {
        this.numberOfRadioActiveBombs ++;
    }

    public int getNumberOfClusterBombs() {
        return numberOfClusterBombs;
    }

    public void setNumberOfClusterBombs() {
        this.numberOfClusterBombs ++;
    }

    public int getWave() {
        return wave;
    }

    public GameLauncher getGameLauncher() {
        return gameLauncher;
    }

    public void setGameLauncher(GameLauncher gameLauncher) {
        this.gameLauncher = gameLauncher;
    }

    public void setWave(int wave) {
        this.wave = wave;
    }

    public static Game getPlayingGame() {
        return playingGame;
    }

    public int getHardshipLevel() {
        return hardshipLevel;
    }

    public void setHardshipLevel(int hardshipLevel) {
        this.hardshipLevel = hardshipLevel;
    }

    public int getHardshipRank() {
        return hardshipRank;
    }

    public void setHardshipRank(int hardshipRank) {
        this.hardshipRank = hardshipRank;
    }

    public static void setPlayingGame(Game playingGame) {
        Game.playingGame = playingGame;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills += kills;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setHardshipRank() {
        this.hardshipRank = this.kills * this.hardshipLevel;
    }
    public void setUserHardshipRank() {
        user.setHardShipRank();
    }
    public void addToAnimations(Transition transition) {
        this.animations.add(transition);
    }
    public void addToTanks(Tank tank) {
        this.allTanks.add(tank);
    }
    public void addToTrucks(Truck truck) {
        this.allTrucks.add(truck);
    }
    public void addToTrenchs(Trench trench) {
        this.allTrenchs.add(trench);
    }
    public void addToTrees(Tree tree) {
        this.allTrees.add(tree);
    }
    public void addToBuildings(Building building) {
        this.allBuildings.add(building);
    }

    public void setPlane(Plane plane) {
        this.plane = plane;
    }
    public double getAccuracy() {
        if (shoots == 0)
            return 0.0;
        else
            return (double) successfulShot/shoots;
    }
    public int getShoots() {
        return shoots;
    }

    public void setShoots() {
        this.shoots ++;
    }
    public int getSuccessfulShot() {
        return successfulShot;
    }
    public void setSuccessfulShot() {
        this.successfulShot ++;
    }
    public void setFighter(Fighter fighter) {
        this.fighter = fighter;
    }

    public Fighter getFighter() {
        return fighter;
    }

    public ArrayList<Transition> getAnimations() {
        return animations;
    }

    public ArrayList<Tank> getAllTanks() {
        return allTanks;
    }

    public ArrayList<Truck> getAllTrucks() {
        return allTrucks;
    }

    public ArrayList<Tree> getAllTrees() {
        return allTrees;
    }

    public ArrayList<Trench> getAllTrenchs() {
        return allTrenchs;
    }

    public ArrayList<Building> getAllBuildings() {
        return allBuildings;
    }
    public void useNukeBomb() {
        this.numberOfRadioActiveBombs --;
    }
    public void useClusterBomb() {
        this.numberOfClusterBombs --;
    }

}
