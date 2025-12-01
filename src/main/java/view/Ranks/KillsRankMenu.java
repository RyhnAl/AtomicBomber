package view.Ranks;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.net.URL;

public class KillsRankMenu extends Application {
    public static Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        KillsRankMenu.stage = stage;
        URL url = KillsRankMenu.class.getResource("/FXML/KillsRank.fxml");
        Pane pane = FXMLLoader.load(url);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
