package view.Ranks;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.net.URL;

public class HardshipRankMenu extends Application {
    public static Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        HardshipRankMenu.stage = stage;
        URL url = HardshipRankMenu.class.getResource("/FXML/HardshipRank.fxml");
        Pane pane = FXMLLoader.load(url);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
