package GuessTheAnswerGame.Score;

public class LifeManager {
    private static final int MAX_LIVES = 3;
    private int lives;

    public LifeManager() {
        this.lives = MAX_LIVES;
    }

    public int getLives() {
        return lives;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    public boolean hasLives() {
        return lives > 0;
    }

    public void resetLives() {
        this.lives = MAX_LIVES;
    }

    public boolean isGameOver() {
        return lives == 0;
    }
}

