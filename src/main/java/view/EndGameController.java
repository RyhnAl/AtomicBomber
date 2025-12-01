package view;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import model.Result;

public class EndGameController {
    public VBox gameResult;
    public void backToMaikMenu(MouseEvent mouseEvent) {
        MainMenu mainMenu = new MainMenu();
        try {
            mainMenu.start(LoginMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void initialize() {
        Label label1 = new Label(Result.winOrLose);
        Label label2 = new Label("the end wave : " + Result.endWave);
        Label label3 = new Label("number of kills : " + Result.numOfKills);
        Label label4 = new Label("accuracy : " + Result.getAccuracy());
        gameResult.getChildren().addAll(label1, label2, label3, label4);
    }
}
