package GuessTheAnswerGame.Game;

public class QuestionData {
    private String question;
    private String answer;
    private String[] options;
    private String partialAnswer; // Answer with some letters revealed

    public QuestionData(String question, String answer, String[] options, String partialAnswer) {
        this.question = question;
        this.answer = answer;
        this.options = options;
        this.partialAnswer = partialAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public String[] getOptions() {
        return options;
    }

    public String getPartialAnswer() {
        return partialAnswer;
    }
}

