package GuessTheAnswerGame.UI;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import GuessTheAnswerGame.Score.ScoreManager;
import GuessTheAnswerGame.Score.LifeManager;

public class LevelSelectionPage {

    private final Stage stage;

    public LevelSelectionPage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        VBox root = createLayout();
        stage.setScene(new Scene(root, 400, 300));
        stage.show();
    }

    private VBox createLayout() {
        VBox layout = new VBox(30);
        layout.setStyle("-fx-alignment: center; -fx-padding: 50; -fx-background-color: #e3f2fd;");

        Label titleLabel = new Label("Guess The Answer Game");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1976d2;");

        Label instructionsLabel = new Label(
            "• Fill in the blank questions\n" +
            "• 2 attempts per question\n" +
            "• 3 lives total\n" +
            "• Wrong answer = lose 1 life\n" +
            "• No lives = restart from previous level"
        );
        instructionsLabel.setStyle("-fx-font-size: 14px; -fx-text-alignment: left;");

        Button startButton = new Button("Start Game");
        startButton.setStyle("-fx-font-size: 18px; -fx-min-width: 150px; -fx-min-height: 50px;");
        startButton.setOnAction(e -> startGame());

        layout.getChildren().addAll(titleLabel, instructionsLabel, startButton);
        return layout;
    }

    private void startGame() {
        ScoreManager scoreManager = new ScoreManager();
        LifeManager lifeManager = new LifeManager();
        new LevelPage(stage, 1, scoreManager, lifeManager).show();
    }
}
