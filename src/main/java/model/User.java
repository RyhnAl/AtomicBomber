package model;

import javafx.scene.image.Image;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class User {
    private String username;
    private boolean isMuted;
    private String password;
    public static ArrayList<User> allUsers = new ArrayList<>();
    public Game game;
    private static User loggedInUser;
    private static User guest = new User("guest", "1111");
    private Image Avatar;
    private double score;
    private int kills = 0;
    private int shoots = 0;
    private int successfulShot = 0;
    private int hardShipRank;
    private int hardshipLevel = 1;
    private int wave = 1;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.score = 0;
        this.kills = 0;
        this.shoots = 0;
        this.successfulShot = 0;
        this.hardShipRank = 0;
    }

    public boolean isMuted() {
        return isMuted;
    }

    public void setMuted(boolean muted) {
        isMuted = muted;
    }

    public int getWave() {
        return wave;
    }

    public void setWave(int wave) {
        this.wave = wave;
    }

    public double getAccuracy() {
        if (shoots == 0)
            return 0.0;
        else
            return (double) successfulShot/shoots;
    }

    public Image getAvatar() {
        return Avatar;
    }

    public static User getGuest() {
        return guest;
    }

    public void setAvatar(Image avatar) {
        Avatar = avatar;
    }

    public static void addToAllUsers(User user) {
        allUsers.add(user);
    }
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static User getLoggedInUser() {
        return loggedInUser;
    }

    public static void setLoggedInUser(User loggedInUser) {
        User.loggedInUser = loggedInUser;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills += kills;
    }

    public int getShoots() {
        return shoots;
    }

    public void setShoots() {
        this.shoots ++;
    }

    public int getHardshipLevel() {
        return hardshipLevel;
    }

    public void setHardshipLevel(int hardshipLevel) {
        this.hardshipLevel = hardshipLevel;
    }

    public int getSuccessfulShot() {
        return successfulShot;
    }

    public int getHardShipRank() {
        return hardShipRank;
    }

    public void setHardShipRank() {
        this.hardShipRank = hardshipLevel * kills;
    }

    public void setSuccessfulShot() {
        this.successfulShot ++;
    }

    public static boolean DuplicateUsername(String name) {
        ArrayList<User> allUsersCopy = new ArrayList<>(allUsers);
        for (User user : allUsersCopy)
            if (user.getUsername().equals(name))
                return true; //We have a repeated name
        return false;
    }
    public static String passwordOfThisUser(User user) {
        return user.getPassword();
    }
    public static User getUserByUsername(String name) {
        ArrayList<User> allUsersCopy = new ArrayList<>(allUsers);
        for (User user : allUsersCopy) {
            if (user.getUsername().equals("guest"))
                continue;
            if (user.getUsername().equals(name))
                return user;
        }
        return null;
    }
    public static void deleteUser(User user) {
        ArrayList<User> allUsersCopy = new ArrayList<>(allUsers);
        for (User user1 : allUsersCopy) {
            if (user.getUsername().equals("guest"))
                continue;
            if (user1.equals(user))
                allUsers.remove(user1);
        }
    }
    public static ArrayList<User> tenPeopleWhoHaveTheMostScore() {
        ArrayList<User> allUsersCopy = new ArrayList<>();
        for (User user : allUsers) {
            if (!user.getUsername().equals("guest"))
                allUsersCopy.add(user);
        }
        Collections.sort(allUsersCopy, Comparator.comparingDouble(User::getKills).thenComparingInt(User::getWave).reversed());
        if (allUsersCopy.size() > 10) {
            return (ArrayList<User>) allUsersCopy.subList(0, 10);
        } else {
            return allUsersCopy;
        }
    }
    public static ArrayList<User> killsRanking() {
        ArrayList<User> allUsersCopy = new ArrayList<>();
        for (User user : allUsers) {
            if (!user.getUsername().equals("guest"))
                allUsersCopy.add(user);
        }
        Collections.sort(allUsersCopy, Comparator.comparingDouble(User::getKills).thenComparingInt(User::getWave).reversed());
        return allUsersCopy;
    }
    public static ArrayList<User> accuracyRanking() {
        ArrayList<User> allUsersCopy = new ArrayList<>();
        for (User user : allUsers) {
            if (!user.getUsername().equals("guest"))
                allUsersCopy.add(user);
        }
        Collections.sort(allUsersCopy, Comparator.comparingDouble(User::getAccuracy).thenComparingInt(User::getWave).reversed());
        return allUsersCopy;
    }
    public static ArrayList<User> hardshipRanking() {
        ArrayList<User> allUsersCopy = new ArrayList<>();
        for (User user : allUsers) {
            if (!user.getUsername().equals("guest"))
                allUsersCopy.add(user);
        }
        Collections.sort(allUsersCopy, Comparator.comparingDouble(User::getHardShipRank).thenComparingInt(User::getWave).reversed());
        return allUsersCopy;
    }
    public void saveGame(Game game) {
        this.game = game;
    }

    public Game getGame() {
        return game;
    }
}
