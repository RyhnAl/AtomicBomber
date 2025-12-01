package view;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import model.User;
import view.Ranks.AccuracyRankingMenu;

public class ShowAvatarController {
    public ImageView avatar;

    @FXML
    public void initialize() {
        Image image = new Image(User.getLoggedInUser().getAvatar().impl_getUrl());
        avatar.setImage(image);
        avatar.setFitWidth(300);
        avatar.setFitHeight(300);
        avatar.setPreserveRatio(false);
    }

    public void back(MouseEvent mouseEvent) {
        MainMenu mainMenu = new MainMenu();
        try {
            mainMenu.start(ShowAvatarMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
