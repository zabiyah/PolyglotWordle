import java.util.Scanner; 
// I pledge my honor that I have abided by the Stevens Honor System. - Connor Mak and Zabiyah Khan ENGR 116 RC
public class Main {
public static void main(String[] args) {
    System.out.println("Welcome to Wordle! Please pick a language:");
    Scanner myObj = new Scanner(System.in); //Create the object
    System.out.println("English, Spanish, French, or German? ");
    String prefLang = myObj.nextLine();
    //Make a wordle object with the language as the parameter.
    //Then, make methods (AKA functions in C++ to run the wordle program.)
    //We will probably need to put an array/list
    Wordle game = new Wordle (); 
    GameStats stats = new GameStats();
    game.play(prefLang,stats);

}   
}
