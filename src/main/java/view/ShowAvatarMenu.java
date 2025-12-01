package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.net.URL;

public class ShowAvatarMenu extends Application {
    public static Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        ShowAvatarMenu.stage = stage;
        URL url = ShowAvatarMenu.class.getResource("/FXML/ShowAvatar.fxml");
        Pane pane = FXMLLoader.load(url);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
