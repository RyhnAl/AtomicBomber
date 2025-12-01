package view.Ranks;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.net.URL;

public class AccuracyRankingMenu extends Application {
    public static Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        AccuracyRankingMenu.stage = stage;
        URL url = AccuracyRankingMenu.class.getResource("/FXML/AccuracyRanking.fxml");
        Pane pane = FXMLLoader.load(url);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
