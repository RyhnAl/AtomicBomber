package view;

import javafx.scene.input.MouseEvent;
import model.Game;
import model.User;
import view.Ranks.HardshipRankMenu;

public class SettingController {
    public void setLevel1(MouseEvent mouseEvent) {
        User.getLoggedInUser().setHardshipLevel(1);
    }

    public void setLevel2(MouseEvent mouseEvent) {
        User.getLoggedInUser().setHardshipLevel(2);
    }

    public void setLevel3(MouseEvent mouseEvent) {
        User.getLoggedInUser().setHardshipLevel(3);
    }

    public void mute(MouseEvent mouseEvent) {
        User.getLoggedInUser().setMuted(true);
    }

    public void blackAndWhite(MouseEvent mouseEvent) {
        GameLauncher.blackAndWhite = true;
    }

    public void changeButtons(MouseEvent mouseEvent) {
    }

    public void back(MouseEvent mouseEvent) {
        MainMenu mainMenu = new MainMenu();
        try {
            mainMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
