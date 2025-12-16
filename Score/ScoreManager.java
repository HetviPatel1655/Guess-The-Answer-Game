public class ScoreManager {

    private int userScore;

    public int getUserScore() {
        return userScore;
    }

    public void addToScore(int points) {
        userScore += points;
    }
}
