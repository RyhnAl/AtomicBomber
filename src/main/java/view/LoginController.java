package view;

import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.User;

public class LoginController {
    public TextField username;
    public PasswordField password;

    public void register(MouseEvent mouseEvent) {
        if (User.DuplicateUsername(this.username.getText()) && this.password.getText() != null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid username");
            alert.setHeaderText("Invalid username");
            alert.setContentText("Please choose another username");
            alert.show();
        } else if (this.password.getText() != null && this.username.getText() != null) {
            User user = new User(this.username.getText(), this.password.getText());
            User.addToAllUsers(user);
        }
    }

    public void Login(MouseEvent mouseEvent) {
        if (User.getUserByUsername(this.username.getText()) == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Wrong username");
            alert.setHeaderText("Wrong username");
            alert.setContentText("Please enter the correct username");
            alert.show();
        } else if (!(User.passwordOfThisUser(User.getUserByUsername(this.username.getText())).equals(this.password.getText())) && this.username.getText() != null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Wrong password");
            alert.setHeaderText("Wrong password");
            alert.setContentText("Please enter the correct password");
            alert.show();
        } else if (this.password.getText() != null && this.username.getText() != null) {
            User user = User.getUserByUsername(this.username.getText());
            User.setLoggedInUser(user);
            MainMenu mainMenu = new MainMenu();
            try {
                mainMenu.start(LoginMenu.stage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startGameAsAGuest(MouseEvent mouseEvent) {
        GameLauncher gameLauncher = new GameLauncher(User.getGuest(), User.getGuest().getHardshipLevel(), 1, true);
        try {
            gameLauncher.start(LoginMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
