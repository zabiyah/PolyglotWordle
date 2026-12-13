import java.util.Scanner; 

public class Main {
public static void main(String[] args) {
    System.out.println("Welcome to Wordle! Please pick a language:");
    Scanner myObj = new Scanner(System.in); //Create the object
    System.out.println("English, Spanish, French, or German? ");
    String prefLang = myObj.nextLine();
    System.out.println("You chose: "+prefLang);
    //Make a wordle object with the language as the parameter.
    //Then, make methods (AKA functions in C++ to run the wordle program.)
    //We will probably need to put an array/list
    Wordle game = new Wordle (prefLang); 
}    
}
