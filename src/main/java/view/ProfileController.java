package view;

import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.User;
import org.example.Main;

public class ProfileController {
    public TextField newUsername;
    public TextField newPassword;
    public PasswordField password;

    public void changeUsername(MouseEvent mouseEvent) {
        User.getLoggedInUser().setUsername(this.newUsername.getText());
    }

    public void changePasssword(MouseEvent mouseEvent) {
        if (this.password.getText().equals(User.getLoggedInUser().getPassword())) {
            User.getLoggedInUser().setPassword(this.newPassword.getText());
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Wrong password");
            alert.setHeaderText("Wrong password");
            alert.setContentText("Please enter the correct password");
            alert.show();
        }
    }

    public void logout(MouseEvent mouseEvent) {
        User.setLoggedInUser(null);
        LoginMenu loginMenu = new LoginMenu();
        try {
            loginMenu.start(ProfileMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteAccount(MouseEvent mouseEvent) {
        User.setLoggedInUser(null);
        User.deleteUser(User.getLoggedInUser());
        LoginMenu loginMenu = new LoginMenu();
        try {
            loginMenu.start(ProfileMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goToAvatarMenu(MouseEvent mouseEvent) {
        AvatarMenu avatarMenu = new AvatarMenu();
        try {
            avatarMenu.start(ProfileMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void back(MouseEvent mouseEvent) {
        MainMenu mainMenu = new MainMenu();
        try {
            mainMenu.start(ProfileMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
