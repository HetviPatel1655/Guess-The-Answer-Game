package GuessTheAnswerGame.UI;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import GuessTheAnswerGame.Score.ScoreManager;
import GuessTheAnswerGame.Score.LifeManager;
import GuessTheAnswerGame.Game.QuestionBank;
import GuessTheAnswerGame.Game.QuestionData;

public class LevelPage {

    private final Stage stage;
    private final int levelNumber;
    private final ScoreManager scoreManager;
    private final LifeManager lifeManager;
    private QuestionData currentQuestion;
    private int attemptsRemaining;
    private boolean levelCleared = false;
    private Button[] optionButtons;
    private Button nextLevelButton;

    public LevelPage(Stage stage, int levelNumber, ScoreManager scoreManager, LifeManager lifeManager) {
        this.stage = stage;
        this.levelNumber = levelNumber;
        this.scoreManager = scoreManager;
        this.lifeManager = lifeManager;
        this.currentQuestion = QuestionBank.getQuestion(levelNumber);
        this.attemptsRemaining = 2;
    }

    public void show() {
        if (currentQuestion == null) {
            showGameCompleted();
            return;
        }

        VBox root = new VBox(20);
        root.setStyle("-fx-alignment: center; -fx-padding: 40; -fx-background-color: #f0f0f0;");

        // Header with level, score, and lives
        HBox headerBox = new HBox(30);
        headerBox.setStyle("-fx-alignment: center;");
        
        Label levelLabel = new Label("Level: " + levelNumber);
        levelLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label scoreLabel = new Label("Score: " + scoreManager.getScore());
        scoreLabel.setStyle("-fx-font-size: 16px;");
        
        Label livesLabel = new Label("Lives: " + lifeManager.getLives());
        livesLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #d32f2f; -fx-font-weight: bold;");
        
        headerBox.getChildren().addAll(levelLabel, scoreLabel, livesLabel);

        // Question label
        Label questionLabel = new Label(currentQuestion.getQuestion());
        questionLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-padding: 10;");

        // Partial answer display (fill-in-the-blank)
        Label partialAnswerLabel = new Label(currentQuestion.getPartialAnswer());
        partialAnswerLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-family: 'Courier New'; " +
                                   "-fx-padding: 20; -fx-background-color: white; -fx-border-color: #333; " +
                                   "-fx-border-width: 2; -fx-border-radius: 5;");

        // Attempts remaining
        Label attemptsLabel = new Label("Attempts remaining: " + attemptsRemaining);
        attemptsLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #1976d2;");

        // Options (4 buttons)
        VBox optionsBox = new VBox(10);
        optionsBox.setStyle("-fx-alignment: center;");
        
        optionButtons = new Button[4];
        String[] options = currentQuestion.getOptions();
        
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new Button(options[i]);
            optionButtons[i].setStyle("-fx-font-size: 16px; -fx-min-width: 200px; -fx-min-height: 40px;");
            final int index = i;
            optionButtons[i].setOnAction(e -> checkAnswer(options[index], attemptsLabel));
            optionsBox.getChildren().add(optionButtons[i]);
        }

        // Feedback label
        Label feedbackLabel = new Label();
        feedbackLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Next level button (initially disabled)
        nextLevelButton = new Button("Next Level");
        nextLevelButton.setStyle("-fx-font-size: 16px; -fx-min-width: 150px; -fx-min-height: 40px;");
        nextLevelButton.setDisable(true);
        nextLevelButton.setOnAction(e -> loadNextLevel());

        root.getChildren().addAll(
            headerBox,
            questionLabel,
            partialAnswerLabel,
            attemptsLabel,
            optionsBox,
            feedbackLabel,
            nextLevelButton
        );

        stage.setTitle("Level " + levelNumber + " - Guess The Answer");
        stage.setScene(new Scene(root, 500, 600));
        stage.show();
    }

    private void checkAnswer(String selectedAnswer, Label attemptsLabel) {
        if (levelCleared) return;

        String correctAnswer = currentQuestion.getAnswer();
        attemptsRemaining--;

        if (selectedAnswer.equals(correctAnswer)) {
            // Correct answer
            scoreManager.addPoints(25);
            levelCleared = true;
            disableAllOptions();
            attemptsLabel.setText("Correct! Moving to next level...");
            attemptsLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #2e7d32; -fx-font-weight: bold;");
            
            // Enable next level button
            nextLevelButton.setDisable(false);
        } else {
            // Wrong answer
            if (attemptsRemaining > 0) {
                attemptsLabel.setText("Wrong answer! Attempts remaining: " + attemptsRemaining);
                attemptsLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #d32f2f;");
            } else {
                // No attempts left - lose a life
                lifeManager.loseLife();
                attemptsLabel.setText("Wrong answer! You lost a life.");
                attemptsLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #d32f2f; -fx-font-weight: bold;");
                disableAllOptions();

                if (lifeManager.isGameOver()) {
                    // All lives lost - restart from previous level
                    restartFromPreviousLevel();
                } else {
                    // Still have lives - show message and restart current level
                    showLifeLostMessage();
                }
            }
        }
    }

    private void disableAllOptions() {
        for (Button button : optionButtons) {
            button.setDisable(true);
        }
    }

    private void showLifeLostMessage() {
        VBox messageBox = new VBox(20);
        messageBox.setStyle("-fx-alignment: center; -fx-padding: 40; -fx-background-color: #fff3cd;");

        Label messageLabel = new Label("You lost a life!\nLives remaining: " + lifeManager.getLives() + 
                                       "\nRestarting level...");
        messageLabel.setStyle("-fx-font-size: 18px; -fx-text-align: center; -fx-font-weight: bold;");

        Button continueButton = new Button("Continue");
        continueButton.setStyle("-fx-font-size: 16px; -fx-min-width: 150px; -fx-min-height: 40px;");
        continueButton.setOnAction(e -> {
            // Restart current level
            new LevelPage(stage, levelNumber, scoreManager, lifeManager).show();
        });

        messageBox.getChildren().addAll(messageLabel, continueButton);

        stage.setScene(new Scene(messageBox, 400, 300));
    }

    private void restartFromPreviousLevel() {
        int previousLevel = Math.max(1, levelNumber - 1);
        lifeManager.resetLives();
        
        VBox gameOverBox = new VBox(20);
        gameOverBox.setStyle("-fx-alignment: center; -fx-padding: 40; -fx-background-color: #ffebee;");

        Label gameOverLabel = new Label("Game Over!\nAll lives lost.\nRestarting from Level " + previousLevel);
        gameOverLabel.setStyle("-fx-font-size: 20px; -fx-text-align: center; -fx-font-weight: bold; -fx-text-fill: #c62828;");

        Button restartButton = new Button("Restart Level " + previousLevel);
        restartButton.setStyle("-fx-font-size: 16px; -fx-min-width: 200px; -fx-min-height: 40px;");
        restartButton.setOnAction(e -> {
            new LevelPage(stage, previousLevel, scoreManager, lifeManager).show();
        });

        gameOverBox.getChildren().addAll(gameOverLabel, restartButton);

        stage.setScene(new Scene(gameOverBox, 450, 300));
    }

    private void loadNextLevel() {
        int nextLevel = levelNumber + 1;
        if (nextLevel <= QuestionBank.getTotalLevels()) {
            new LevelPage(stage, nextLevel, scoreManager, lifeManager).show();
        } else {
            showGameCompleted();
        }
    }

    private void showGameCompleted() {
        VBox endLayout = new VBox(30);
        endLayout.setStyle("-fx-alignment: center; -fx-padding: 50; -fx-background-color: #e8f5e9;");

        Label congratsLabel = new Label("Congratulations!");
        congratsLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2e7d32;");

        Label scoreLabel = new Label("Final Score: " + scoreManager.getScore());
        scoreLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label messageLabel = new Label("You completed all levels!");
        messageLabel.setStyle("-fx-font-size: 18px;");

        Button restartButton = new Button("Play Again");
        restartButton.setStyle("-fx-font-size: 16px; -fx-min-width: 150px; -fx-min-height: 40px;");
        restartButton.setOnAction(e -> {
            scoreManager.resetScore();
            lifeManager.resetLives();
            new LevelPage(stage, 1, scoreManager, lifeManager).show();
        });

        endLayout.getChildren().addAll(congratsLabel, scoreLabel, messageLabel, restartButton);

        stage.setTitle("Game Completed");
        stage.setScene(new Scene(endLayout, 500, 400));
    }
}
