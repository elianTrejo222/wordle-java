import java.io.FileNotFoundException;

/**
 * Tester file.
 *
 * Use this main method to test classes and methods as you create them.
 * Feel free to modify this file as you wish.
 */
public class Tester {
  public static void main(String[] args) throws FileNotFoundException {
    System.out.println(WordBank.checkInDictionary("hello"));  // true
    System.out.println(WordBank.checkInDictionary("asdfg"));  // false

    System.out.println(WordBank.getAnswerForPuzzleNumber(0)); // bused
    System.out.println(WordBank.getAnswerForPuzzleNumber(0)); // bused
    System.out.println(WordBank.getAnswerForPuzzleNumber(1)); // plumb

    // TODO add tests for Wordle Letter
    //testing green
    WordleLetter letter1 = new WordleLetter('r');
    letter1.setColor("green");
    System.out.println(letter1.isColorSet());
    System.out.println(letter1.isGreen());
    System.out.println(letter1.toString());

    WordleLetter letter2 = new WordleLetter('o');
    letter2.setColor("yellow");
    System.out.println(letter2.isColorSet());
    System.out.println(letter2.isGreen());
    System.out.println(letter2.toString());

    //testing red
    WordleLetter letter3 = new WordleLetter('a');
    //redLetter.setColor("");
    System.out.println(letter3.isColorSet());
    System.out.println(letter3.isGreen());
    System.out.println(letter3.toString());


    // TODO add tests for Wordle Game

    WordleLetter[] word1 = new WordleLetter[5];

    WordleGame game1 = new WordleGame(595);
    System.out.println(game1.getAnswer());
    System.out.println(game1.getNumberGuessesSoFar());
    
    game1.guess("audio");
    System.out.println(game1);
    System.out.println(game1.isGameWin());
    System.out.println(game1.isGameOver());


    game1.guess("CoMic");
    System.out.println(game1);
    System.out.println(game1.isGameWin());
    System.out.println(game1.isGameOver());


    game1.guess("voted");
    System.out.println(game1);
    System.out.println(game1.isGameWin());
    System.out.println(game1.isGameOver());


    game1.guess("loopy");
    System.out.println(game1);
    System.out.println(game1.isGameWin());
    System.out.println(game1.isGameOver());


    game1.guess("blood");
    System.out.println(game1);
    System.out.println(game1.isGameWin());
    System.out.println(game1.isGameOver());
    

    game1.guess("woozy");
    System.out.println(game1);
    System.out.println(game1.isGameWin());
    System.out.println(game1.isGameOver());

    System.out.println(game1.getNumberGuessesSoFar());

    // TODO add tests for Main

  }
}
