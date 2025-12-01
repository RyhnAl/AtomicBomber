package view.Ranks;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.User;
import view.AvatarMenu;
import view.LoginMenu;
import view.ScoreBordMenu;

import java.io.IOException;
import java.net.URL;

public class ScoreRankMenu extends Application {
    public static Stage stage;
    @Override
    public void start(Stage stage) throws IOException {
        ScoreBordMenu.stage = stage;
        URL url = ScoreRankMenu.class.getResource("/FXML/ScoreRank.fxml");
        Pane pane = FXMLLoader.load(url);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}