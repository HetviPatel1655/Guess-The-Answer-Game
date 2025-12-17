package GuessTheAnswerGame.Game;

import java.util.HashMap;
import java.util.Map;

public class QuestionBank {
    private static final Map<Integer, QuestionData> questions = new HashMap<>();

    static {
        // Level 1: E _ _ I _ E E R (Engineer)
        questions.put(1, new QuestionData(
            "My uncle is a ________",
            "Engineer",
            new String[]{"Engineer", "Teacher", "Doctor", "Farmer"},
            "E _ _ I _ E E R"
        ));

        // Level 2: _ E A _ H E R (Teacher)
        questions.put(2, new QuestionData(
            "She works as a ________ in a school",
            "Teacher",
            new String[]{"Teacher", "Nurse", "Lawyer", "Artist"},
            "_ E A _ H E R"
        ));

        // Level 3: D _ C T _ R (Doctor)
        questions.put(3, new QuestionData(
            "The ________ saved many lives",
            "Doctor",
            new String[]{"Doctor", "Pilot", "Chef", "Writer"},
            "D _ C T _ R"
        ));

        // Level 4: _ R T _ S T (Artist)
        questions.put(4, new QuestionData(
            "The famous ________ painted beautiful pictures",
            "Artist",
            new String[]{"Artist", "Singer", "Dancer", "Actor"},
            "_ R T _ S T"
        ));

        // Level 5: L _ W Y _ R (Lawyer)
        questions.put(5, new QuestionData(
            "The ________ won the case in court",
            "Lawyer",
            new String[]{"Lawyer", "Judge", "Police", "Guard"},
            "L _ W Y _ R"
        ));
    }

    public static QuestionData getQuestion(int level) {
        return questions.get(level);
    }

    public static int getTotalLevels() {
        return questions.size();
    }
}

