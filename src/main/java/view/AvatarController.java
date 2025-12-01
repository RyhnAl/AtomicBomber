package view;

import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import model.User;

import javax.jws.soap.SOAPBinding;
import java.io.File;
import java.util.Random;

public class AvatarController {
    public void randomAvatar(MouseEvent mouseEvent) {
        Image[] defultImage = {
                new Image(getClass().getResource("/Images/Avatar2.PNG").toString()),
                new Image(getClass().getResource("/Images/Avatar3.png").toString()),
                new Image(getClass().getResource("/Images/Avatar10.png").toString())
        };
        Random random = new Random();
        int index = random.nextInt(defultImage.length);
        User.getLoggedInUser().setAvatar(defultImage[index]);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("set avatar successfully");
        alert.setContentText("Avatar chosen successfully");
        alert.show();
    }

    public void setAvatar(MouseEvent mouseEvent) {
        ImageView imageView = (ImageView) mouseEvent.getSource();
        User.getLoggedInUser().setAvatar(imageView.getImage());
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("set avatar successfully");
        alert.setContentText("Avatar chosen successfully");
        alert.show();
    }

    public void openWindows(MouseEvent mouseEvent) {
        FileChooser fileChooser = new FileChooser();
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            try {
                User.getLoggedInUser().setAvatar(new Image(selectedFile.toURI().toString()));
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("set avatar successfully");
                alert.setContentText("Avatar chosen successfully");
                alert.show();
            } catch (Exception e) {
                System.out.println("Error loading image: " + e.getMessage());
            }
        } else {
            System.out.println("No file selected.");
        }
    }

    public void openNewWindows(MouseEvent mouseEvent) {
        DragAndDropMenu dragAndDropMenu = new DragAndDropMenu();
        try {
            dragAndDropMenu.start(AvatarMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void back(MouseEvent mouseEvent) {
        ProfileMenu profileMenu = new ProfileMenu();
        try {
            profileMenu.start(AvatarMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
