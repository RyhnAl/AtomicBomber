package model;

import view.EndGameMenu;
import view.Explosion.PlaneExplosion;
import view.LoginMenu;

public class Result {
    public static String winOrLose;
    public static int endWave;
    public static int numOfKills;
    public static double accuracy;
    public static int shoots;
    public static int successfulShoots;
    public static double getAccuracy() {
        if (shoots == 0)
            return 0.0;
        else
            return (double) successfulShoots / shoots;
    }
}
