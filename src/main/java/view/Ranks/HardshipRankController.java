package view.Ranks;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import model.User;
import view.ScoreBordMenu;

public class HardshipRankController {
    public VBox users;

    @FXML
    public void initialize() {
        int count = 1;
        for (User user : User.hardshipRanking()) {
            Label label = new Label(count + "- " + user.getUsername() + "    Hardship level * Kills: " + user.getHardShipRank() + "    Wave: " + user.getWave());
            if (count == 1 || count == 2 || count == 3)
                label.setStyle("-fx-background-color: rgb(250, 120, 230);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;");
            users.getChildren().add(label);
            count ++;
        }
    }

    public void back(MouseEvent mouseEvent) {
        ScoreBordMenu scoreBordMenu = new ScoreBordMenu();
        try {
            scoreBordMenu.start(ScoreBordMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
