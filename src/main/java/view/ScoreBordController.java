package view;

import javafx.scene.input.MouseEvent;
import view.Ranks.AccuracyRankingMenu;
import view.Ranks.HardshipRankMenu;
import view.Ranks.KillsRankMenu;
import view.Ranks.ScoreRankMenu;

public class ScoreBordController {
    public void scoreRank(MouseEvent mouseEvent) {
        ScoreRankMenu scoreRankMenu = new ScoreRankMenu();
        try {
            scoreRankMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void killsRank(MouseEvent mouseEvent) {
        KillsRankMenu killsRankMenu = new KillsRankMenu();
        try {
            killsRankMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void hardshipLevelRank(MouseEvent mouseEvent) {
        HardshipRankMenu hardshipRankMenu = new HardshipRankMenu();
        try {
            hardshipRankMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void accuracyRank(MouseEvent mouseEvent) {
        AccuracyRankingMenu accuracyRankingMenu = new AccuracyRankingMenu();
        try {
            accuracyRankingMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void back(MouseEvent mouseEvent) {
        MainMenu mainMenu = new MainMenu();
        try {
            mainMenu.start(MainMenu.stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
