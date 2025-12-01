package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.net.URL;

public class DragAndDropMenu extends Application {
    public static Stage stage;
    @Override
    public void start(Stage stage) throws Exception {
        DragAndDropMenu.stage = stage;
        URL url = DragAndDropMenu.class.getResource("/FXML/DragAndDrop.fxml");
        Pane pane = FXMLLoader.load(url);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
