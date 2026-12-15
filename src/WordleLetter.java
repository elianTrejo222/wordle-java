public class WordleLetter {

	// TODO - implement according to spec
	
	//Attributes
	private char letter;
	private String color;

	//Constructor
	public WordleLetter(char letterIn){
		this.letter = letterIn;
		this.color = "";
	} 

	//Methods
	public boolean isColorSet(){
		if(color.equals("green")||color.equals("yellow")||color.equals("red")){
			return true;
		}else{
			return false;
		}
	}

	public boolean isGreen(){
		if(color.equals("green")){
			return true;
		}else{
			return false;
		}
	}

	//Setters
	public void setColor(String colorIn){
		this.color = colorIn;
	}

	//Getters

	public String getColor(){
		return this.color;
	}

	public char getLetter(){
		return this.letter;
	}



	// TODO - include the below code back in once rest of class is implemented.

	// Do not modify this method implementation.
	 public String toString() {
	 	// Determine the special characters to add
	 	// at the beginning of the String
	 	// to change the text color to the right color.
	 	String colorCode;
	 	if(color.equals("green")) {
	 		colorCode = "\u001B[32m";
	 	} else if(color.equals("yellow")) {
	 		colorCode = "\u001B[33m";
	 	} else {
	 		colorCode = "\u001B[31m";
	 	}
	
	// 	// These are the special character to add
	// 	// to the end of the String
	// 	// to signify the end of the color change.
	 	String resetCode = "\u001B[0m";
	
 	// Surround the letter with
	 	// space characters and with
	 	// the above color changing special characters.
	 	return String.format(
	 		"%s %s %s",
	 		colorCode, letter, resetCode);
	 }
}
