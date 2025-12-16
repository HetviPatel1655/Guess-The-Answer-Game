package GuessTheAnswerGame.UI;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LevelSelectionPage {

    private final Stage stage;

    public LevelSelectionPage(Stage stage) {
        this.stage = stage;
    }

    public void show() {
        VBox root = createLayout();
        Scene scene = new Scene(root, 400, 300);

        stage.setScene(scene);
        stage.show();
    }

    private VBox createLayout() {
        VBox layout = new VBox(20);
        layout.setStyle("-fx-alignment: center; -fx-padding: 50;");

        Button startButton = new Button("Start Game");
        startButton.setOnAction(e -> startGame());

        layout.getChildren().add(startButton);
        return layout;
    }

    private void startGame() {
        int startingLevel = 1;
        LevelPage levelPage = new LevelPage(stage, startingLevel);
        levelPage.show();
    }
}
