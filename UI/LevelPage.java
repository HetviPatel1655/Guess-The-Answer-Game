package GuessTheAnswerGame.UI;
import GuessTheAnswerGame.Score.ScoreManager;


import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LevelPage {

    private final Stage stage;
    private final int levelNumber;
    private final ScoreManager scoreManager;
    private boolean levelCleared = false;

    public LevelPage(Stage stage, int levelNumber, ScoreManager scoreManager) {
        this.stage = stage;
        this.levelNumber = levelNumber;
        this.scoreManager = scoreManager;
    }

    public void show() {
        VBox root = new VBox(15);
        root.setStyle("-fx-alignment: center; -fx-padding: 40;");

        Label questionLabel = new Label("My uncle is a ________");

        Button option1 = new Button("Teacher");
        Button option2 = new Button("Doctor");
        Button option3 = new Button("Farmer");
        Button option4 = new Button("Engineer");
        Button option5 = new Button("Judge");

        Label feedbackLabel = new Label();
        Button nextLevelButton = new Button("Next Level");
        nextLevelButton.setDisable(true);

        option1.setOnAction(e -> checkAnswer("Teacher", feedbackLabel, nextLevelButton));
        option2.setOnAction(e -> checkAnswer("Doctor", feedbackLabel, nextLevelButton));
        option3.setOnAction(e -> checkAnswer("Farmer", feedbackLabel, nextLevelButton));
        option4.setOnAction(e -> checkAnswer("Engineer", feedbackLabel, nextLevelButton));
        option5.setOnAction(e -> checkAnswer("Judge", feedbackLabel, nextLevelButton));

        nextLevelButton.setOnAction(e -> loadNextLevel());

        root.getChildren().addAll(
                questionLabel,
                option1, option2, option3, option4, option5,
                feedbackLabel,
                nextLevelButton
        );

        stage.setTitle("Level " + levelNumber);
        stage.setScene(new Scene(root, 450, 400));
        stage.show();
    }

    private void checkAnswer(String selectedAnswer, Label feedback, Button nextButton) {
        if (levelCleared) return;

        String correctAnswer = "Engineer";

        if (selectedAnswer.equals(correctAnswer)) {
            feedback.setText("Correct!");
            scoreManager.addPoints(25);
            levelCleared = true;
            nextButton.setDisable(false);
        } else {
            feedback.setText("Wrong answer. Try again.");
        }
    }

    private void loadNextLevel() {
        if (levelNumber < 3) {
            new LevelPage(stage, levelNumber + 1, scoreManager).show();
        } else {
            VBox endLayout = new VBox(20);
            endLayout.setStyle("-fx-alignment: center; -fx-padding: 40;");
            endLayout.getChildren().add(new Label("Game Over! Final Score: " + scoreManager.getScore()));
            stage.setTitle("Game Completed");
            stage.setScene(new Scene(endLayout, 400, 200));
        }
    }
}
