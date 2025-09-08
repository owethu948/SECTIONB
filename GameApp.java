package section.b;

import java.util.Random;
import java.util.Scanner;

public class GameApp {

    private String gameName;
    private int secretNumber;
    private int[] attempts;
    private int attemptCount;
    private int maxAttempts;

    public GameApp(int maxAttempts) {
        this.gameName = "Guess The Number";
        this.maxAttempts = maxAttempts;
        this.attempts = new int[maxAttempts];
        this.attemptCount = 0;
        generateSecretNumber();
    }

    private void generateSecretNumber() {
        Random rand = new Random();
        secretNumber = rand.nextInt(100) + 1; // Random number between 1 and 100
    }

    public String getGameName() {
        return gameName;
    }

    public boolean makeGuess(int guess) {
        if (attemptCount < maxAttempts) {
            attempts[attemptCount++] = guess;
        }

        if (guess == secretNumber) {
            return true;
        } else {
            if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
            return false;
        }
    }

    public void displayReport() {
        System.out.println("\n====== GAME REPORT ======");
        System.out.println("Game Played: " + gameName);
        System.out.println("Secret Number was: " + secretNumber);
        System.out.println("Number of Attempts: " + attemptCount);

        System.out.print("Your guesses: ");
        for (int i = 0; i < attemptCount; i++) {
            System.out.print(attempts[i] + " ");
        }
        System.out.println("\n=========================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameApp game = new GameApp(5); // Max 5 attempts

        System.out.println("🎮 Welcome to " + game.getGameName() + "!");
        System.out.println("Try to guess the secret number between 1 and 100.");
        System.out.println("You have 5 attempts.\n");

        boolean won = false;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter your guess: ");
            int guess = scanner.nextInt();

            if (game.makeGuess(guess)) {
                System.out.println("🎉 Congratulations! You guessed the number!");
                won = true;
                break;
            }
        }

        if (!won) {
            System.out.println("❌ Game Over! You used all attempts.");
        }

        game.displayReport();
    }
}
