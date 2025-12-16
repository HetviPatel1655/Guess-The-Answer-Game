import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LevelPage {

    private final Stage primaryStage;
    private final int levelNumber;
    private int userScore;

    public LevelPage(Stage primaryStage, int levelNumber) {
        this.primaryStage = primaryStage;
        this.levelNumber = levelNumber;
    }

    public void show() {
        VBox root = new VBox(20);
        root.setStyle("-fx-alignment: center; -fx-padding: 50;");

        // Display the question and answer options
        String question = "My uncle is a ________";
        String[] options = {"T______ (teacher)", "D______ (doctor)", "F______ (farmer)", "E______ (engineer)", "J______ (judge)"};

        System.out.println("Displaying Level " + levelNumber + " - Question: " + question);
        for (String option : options) {
            System.out.println(option);
        }

        // Display the user's score
        System.out.println("User Score: " + userScore);

        // Button to go to the next level (only enabled if the current level is cleared)
        Button nextLevelButton = new Button("Next Level");
        nextLevelButton.setOnAction(e -> showNextLevel());

        root.getChildren().addAll(nextLevelButton);

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setTitle("Level " + levelNumber);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showNextLevel() {
        userScore += 25; // Increase the score after clearing a level

        // Assuming the game has a limited number of levels (adjust as needed)
        if (levelNumber < 3) {
            LevelPage nextLevelPage = new LevelPage(primaryStage, levelNumber + 1);
            nextLevelPage.show();
        } else {
            System.out.println("Congratulations! You completed all levels. Final Score: " + userScore);
            primaryStage.close();
        }
    }
}
