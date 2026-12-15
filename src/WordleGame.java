import java.io.FileNotFoundException;
import java.util.*;
public class WordleGame {
  // TODO - implement according to spec
  //Attributes
  private WordleLetter[][] guesses = new WordleLetter[6][5];
  private String answer;
  private int guessNo = 0;
  private String stringGuess = "";
  private int flag = 0;

  //Constructor

  public WordleGame(int puzzleNumber) throws FileNotFoundException  {
    this.answer = WordBank.getAnswerForPuzzleNumber(puzzleNumber);
  }

  //Methods
  public void guess(String guessWord) throws FileNotFoundException {
    //Automatically making the guessWord lowercase
    guessWord = guessWord.toLowerCase();
    this.stringGuess = guessWord;

    if(WordBank.checkInDictionary(guessWord)&&guessWord.length()==5&&guessWord.equals(guessWord.toLowerCase())){
      //guessWord character
      char char0 = guessWord.charAt(0);
      char char1 = guessWord.charAt(1);
      char char2 = guessWord.charAt(2);
      char char3 = guessWord.charAt(3);
      char char4 = guessWord.charAt(4);

      WordleLetter letter0 = new WordleLetter(char0);
      WordleLetter letter1 = new WordleLetter(char1);
      WordleLetter letter2 = new WordleLetter(char2);
      WordleLetter letter3 = new WordleLetter(char3);
      WordleLetter letter4 = new WordleLetter(char4);

      //Array of the characters guessed
      char[] guessCharacter = {char0,char1,char2,char3,char4};
      WordleLetter[] guessList = {letter0,letter1,letter2,letter3,letter4};

      //answer character
      char ans0 = answer.charAt(0);
      char ans1 = answer.charAt(1);
      char ans2 = answer.charAt(2);
      char ans3 = answer.charAt(3);
      char ans4 = answer.charAt(4);

      WordleLetter ansLetter0 = new WordleLetter(ans0);
      WordleLetter ansLetter1 = new WordleLetter(ans1);
      WordleLetter ansLetter2 = new WordleLetter(ans2);
      WordleLetter ansLetter3 = new WordleLetter(ans3);
      WordleLetter ansLetter4 = new WordleLetter(ans4);

      //Array of the characters of the answer
      char[] ansCharacter = {ans0,ans1,ans2,ans3,ans4};
      WordleLetter[] ansList = {ansLetter0,ansLetter1,ansLetter2,ansLetter3,ansLetter4};


      //traversing through the characters of guess and comparing them to the anwser
      for(int i=0;i<guessList.length;i++){
        if(guessCharacter[i]==ansCharacter[0]||guessCharacter[i]==ansCharacter[1]||guessCharacter[i]==ansCharacter[2]||guessCharacter[i]==ansCharacter[3]||guessCharacter[i]==ansCharacter[4]){
          guessList[i].setColor("yellow");
        }else{
          guessList[i].setColor("red");
        }
        if(guessCharacter[i]==ansCharacter[i]){
          guessList[i].setColor("green");
        }
        if(guessCharacter[i]!=ansCharacter[0]&&guessCharacter[i]!=ansCharacter[1]&&guessCharacter[i]!=ansCharacter[2]&&guessCharacter[i]!=ansCharacter[3]&&guessCharacter[i]!=ansCharacter[4]){
          guessList[i].setColor("red");
        }
      }

      //Setting the guess word equal to the number of try
      guesses[guessNo][0] = guessList[0];
      guesses[guessNo][1] = guessList[1];
      guesses[guessNo][2] = guessList[2];
      guesses[guessNo][3] = guessList[3];
      guesses[guessNo][4] = guessList[4];

      guessNo++;

    }else{
      System.out.print("Invalid Word");
    }
  }

  public WordleLetter[] getGuess(int guessNumber){
    WordleLetter[] guessArray = new WordleLetter[5];
    
    for(int i=0;i<5;i++){
        guessArray[i] = guesses[guessNumber][i];
    }
    return guessArray;
  }

  public boolean isGameOver(){
    if(isGameWin() || guessNo==6 || flag==1){
      return true;
    }
    return false;
  }

  public boolean isGameWin(){
    if(stringGuess.equals(answer)){
      flag = 1;
      return true;
    }
    return false;
  }

//
  // TODO - include the remainder of the below code back in once rest of class is implemented.
  // Do not modify this method implementation.
  public String toString() {
    // result will be used to build the full answer String
    String result = "";
     // for each word guessed so far
     for (int i = 0; i < getNumberGuessesSoFar(); i++) {
       // get each letter of each word
       for (int j = 0; j < 5; j++) {
         // concatenate it to the result
         // WordleLetter's toString() is automatically invoked here.
         result += getGuess(i)[j];
       }
       // new line separator between each word
       result += "\n";
     }
    return result;
  }

  //getters
  public String getAnswer(){
    return this.answer;
  }

  public int getNumberGuessesSoFar(){
    return this.guessNo;
  }
}
