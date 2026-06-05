import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int totalScore = 0;
        int roundNumber = 0;
        String playAgain = "yes";
        
        System.out.println("╔════════════════════════════╗");
        System.out.println("║   NUMBER GUESSING GAME     ║");
        System.out.println("║      by Hemasri Morla      ║");
        System.out.println("╚════════════════════════════╝");
        
        while (playAgain.equalsIgnoreCase("yes")) {
            roundNumber++;
            int numberToGuess = random.nextInt(100) + 1;
            int maxAttempts = 7;
            int attempts = 0;
            boolean hasWon = false;
            
            System.out.println("\n🎯 Round " + roundNumber);
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts!");
            System.out.println("─────────────────────────────");
            
            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                
                // Input validation
                while (!scanner.hasNextInt()) {
                    System.out.println("❌ Invalid! Enter a number only.");
                    System.out.print("Enter your guess: ");
                    scanner.next();
                }
                
                int userGuess = scanner.nextInt();
                attempts++;
                
                // Validate range
                if (userGuess < 1 || userGuess > 100) {
                    System.out.println("⚠️  Please enter number between 1-100!");
                    attempts--; // don't count invalid range as attempt
                    continue;
                }
                
                if (userGuess == numberToGuess) {
                    hasWon = true;
                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;
                    System.out.println("\n✅ CORRECT! You guessed it!");
                    System.out.println("🎉 Attempts used: " + attempts);
                    System.out.println("⭐ Points earned: " + points);
                    break;
                    
                } else if (userGuess < numberToGuess) {
                    System.out.println("📈 Too LOW! Try higher.");
                    System.out.println("Attempts left: " + (maxAttempts - attempts));
                    
                } else {
                    System.out.println("📉 Too HIGH! Try lower.");
                    System.out.println("Attempts left: " + (maxAttempts - attempts));
                }
            }
            
            if (!hasWon) {
                System.out.println("\n❌ GAME OVER! You used all attempts.");
                System.out.println("The number was: " + numberToGuess);
            }
            
            System.out.println("\n📊 Total Score: " + totalScore);
            System.out.print("\nPlay again? (yes/no): ");
            playAgain = scanner.next();
        }
        
        // Final result
        System.out.println("\n╔════════════════════════════╗");
        System.out.println("║        GAME SUMMARY        ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║  Total Rounds : " + roundNumber + "           ║");
        System.out.println("║  Final Score  : " + totalScore + "          ║");
        System.out.println("║  Thank you for playing!    ║");
        System.out.println("╚════════════════════════════╝");
        
        scanner.close();
    }
}