package GuessTheAnswerGame.App;

import javafx.application.Application;
import javafx.stage.Stage;
import GuessTheAnswerGame.UI.LevelSelectionPage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        configureStage(primaryStage);
        launchLevelSelection(primaryStage);
    }

    private void configureStage(Stage stage) {
        stage.setTitle("Guess The Answer");
        stage.setResizable(false);
    }

    private void launchLevelSelection(Stage stage) {
        LevelSelectionPage levelSelectionPage = new LevelSelectionPage(stage);
        levelSelectionPage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
