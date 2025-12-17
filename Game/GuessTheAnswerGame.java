package GuessTheAnswerGame.Game;
import java.util.Scanner;

public class GuessTheAnswerGame{

    public static void main(String[] args) {
        // Display the welcome message
        System.out.println("Welcome to the Guess the Answer Game!");

        // Set the question and possible answers
        String question = "What is the capital of France?";
        String[] answers = {"P", "B", "M", "R", "L"}; // Paris, Berlin, Madrid, Rome, London

        // Display the question and possible answers
        System.out.println("Question: " + question);
        System.out.println("Possible Answers:");
        for (int i = 0; i < answers.length; i++) {
            System.out.println((i + 1) + ". " + answers[i]);
        }

        // Get user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Your guess (enter the number of the correct answer): ");
        int userGuess = scanner.nextInt();

        // Check the user's guess
        if (userGuess >= 1 && userGuess <= answers.length) {
            // Convert the user's guess to the corresponding index
            int index = userGuess - 1;

            // Check if the user's guess is correct
            if (answers[index].equalsIgnoreCase("P")) {
                System.out.println("Congratulations! You guessed correctly. Paris is the capital of France!");
            } else {
                System.out.println("Sorry, that's incorrect. The correct answer is Paris.");
            }
        } else {
            System.out.println("Invalid input. Please enter a number between 1 and " + answers.length + ".");
        }

        // Close the scanner
        scanner.close();
    }
}
