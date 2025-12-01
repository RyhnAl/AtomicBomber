package view;

import javafx.scene.input.MouseEvent;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.stage.Stage;
import model.User;
import view.ProfileMenu;

import java.io.File;

public class DragAndDropController {

    public void backToProfileMenu(MouseEvent mouseEvent) {
        ProfileMenu profileMenu = new ProfileMenu();
        try {
            profileMenu.start(DragAndDropMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
