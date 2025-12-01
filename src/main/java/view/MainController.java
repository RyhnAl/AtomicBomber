package view;

import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import model.Game;
import model.User;

public class MainController {
    public void showUsername(MouseEvent mouseEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("show username");
        alert.setHeaderText("your username:");
        alert.setContentText(User.getLoggedInUser().getUsername());
        alert.showAndWait();
    }

    public void starsNewGame(MouseEvent mouseEvent) {
        GameLauncher gameLauncher = new GameLauncher(User.getLoggedInUser(), User.getLoggedInUser().getHardshipLevel(), 1, true);
        try {
            gameLauncher.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void continueGame(MouseEvent mouseEvent) {
        GameLauncher gameLauncher = new GameLauncher(User.getLoggedInUser(), User.getLoggedInUser().getHardshipLevel(), User.getLoggedInUser().getGame().getWave(), false);
        try {
            gameLauncher.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goToProfileMenu(MouseEvent mouseEvent) {
        ProfileMenu profileMenu = new ProfileMenu();
        try {
            profileMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goToSetting(MouseEvent mouseEvent) {
        SettingMenu settingMenu = new SettingMenu();
        try {
            settingMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goToScoreboard(MouseEvent mouseEvent) {
        ScoreBordMenu scoreBordMenu = new ScoreBordMenu();
        try {
            scoreBordMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void Exit(MouseEvent mouseEvent) {
        LoginMenu loginMenu = new LoginMenu();
        try {
            loginMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showAvatar(MouseEvent mouseEvent) {
        ShowAvatarMenu showAvatarMenu = new ShowAvatarMenu();
        try {
            showAvatarMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}