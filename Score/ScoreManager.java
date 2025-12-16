package GuessTheAnswerGame.Score;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScoreManager {

    private static final String SCORE_FILE = "score.txt";
    private int score;

    public ScoreManager() {
        loadScore();
    }

    public int getScore() {
        return score;
    }

    public void addPoints(int points) {
        score += points;
        saveScore();
    }

    public void resetScore() {
        score = 0;
        saveScore();
    }

    private void loadScore() {
        try {
            if (Files.exists(Path.of(SCORE_FILE))) {
                String content = Files.readString(Path.of(SCORE_FILE));
                score = Integer.parseInt(content.trim());
            }
        } catch (Exception e) {
            score = 0; // fail-safe
        }
    }

    private void saveScore() {
        try {
            Files.writeString(Path.of(SCORE_FILE), String.valueOf(score));
        } catch (IOException e) {
            // intentionally ignored to keep game running
        }
    }
}
