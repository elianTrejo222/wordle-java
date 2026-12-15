import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    // Do not modify the method signature.
    public static WordleGame startGame(Scanner scanner) throws FileNotFoundException {
        int puzzleNum = 0;
        System.out.println("Choose a puzzle: (Enter a number from 0 - 2315)");
        puzzleNum = scanner.nextInt();
        WordleGame game1 = new WordleGame(puzzleNum);

        return game1;  // TODO - implement and replace me
    }

    // Do not modify the method signature.
    public static void playGame(Scanner scanner, WordleGame game) throws FileNotFoundException {
        
        System.out.println("Enter a 5 letter word: ");
        while(!game.isGameOver()){

            String input = scanner.next();
            if(WordBank.checkInDictionary(input)){
                game.guess(input);
                System.out.println(game);

            }else{
                System.out.println("Invalid word, please try again");
            }


        }




        // TODO - implement
    }

    // Do not modify the method signature.
    public static void reportGameOutcome(WordleGame game) {

        if(game.isGameWin()){
            System.out.println("You won!");
        }else{
            System.out.println("The answer was: "+game.getAnswer());
        }

        // TODO - implement
    }

    // This main method body should not be modified.
    public static void main(String[] args) throws FileNotFoundException {
        // Only use this Scanner for user input, do not create new ones via `new Scanner(System.in)`.
        Scanner scanner = new Scanner(System.in);
        WordleGame game = startGame(scanner);
        playGame(scanner, game);
        reportGameOutcome(game);
    }
}
