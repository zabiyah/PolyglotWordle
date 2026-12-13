import java.util.Math;

public class Wordle{
    //private varibles needed:
    // List of phrases
    //the code 
    private String[] spanishList = new String {"NOVIA","BAILO", "HUEVO","CABRA","GATOS"};
    private String[] frenchList = new String {"MERDE", "PETER", "OURSE", "FORET", "AMOUR"};
    private String[] germanList = new String {"TISCH", "SCHUH", "MUTZE", "MAUSE", "ZEIGE"};
    private String[] chosenList;
    private String word;
    private String[] chosenWord;
    public Wordle game(String lang){
        if ((lang.toLowerCase()).equals("spanish")){
            chosenList = spanishList;
        }
            else if ((lang.toLowerCase()).equals("spanish")){
                chosenList = spanishList;
            }
            else if ((lang.toLowerCase()).equals("german")){
                chosenList = germanList;
            }
        word = chosenList[(Math.floor(Math.random()*6))];
        System.out.println("Chosen word:");
        
    }
}