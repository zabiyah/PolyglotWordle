
public class Wordle{
    //private varibles needed:
    // List of phrases
    //the code 
    private String[] spanishList;
    private String[] frenchList; 
    private String[] germanList;
    private String[] englishList;
    private String[] chosenList;
    private String word;
    private char[] chosenWord;
    public Wordle(){
        spanishList = new String[5];
        spanishList[0] = "NOVIA";
        spanishList[1] = "BAILO";
        spanishList[2] = "HUEVO";
        spanishList[3] = "CABRA";
        spanishList[4] = "GATOS";

        englishList = new String[5];
        englishList[0] = "CRISP";
        englishList[1] = "WOOZY";
        englishList[2] = "SMELL";
        englishList[3] = "EAGLE";
        englishList[4] = "POOPY";

        frenchList = new String[5];
        frenchList[0] = "MERDE";
        frenchList[1] = "PETER";
        frenchList[2] = "OURSE";
        frenchList[3] = "FORET";
        frenchList[4] = "AMOUR";

        germanList = new String[5];
        germanList[0] = "TISCH";
        germanList[1] = "SCHUH";
        germanList[2] = "MUTZE";
        germanList[3] = "MAUSE";
        germanList[4] = "ZEIGE";

        chosenList = new String[5];
        word = "";
        chosenWord = new char[5];
    }
    public void play(String lang){
        String trimmed = lang.trim();
        String lower = trimmed.toLowerCase();
        boolean isSpanish = lower.equals("spanish");
        boolean isGerman = lower.equals("german");
        boolean isFrench = lower.equals("french");
        boolean isEnglish = lower.equals("english");

        if (isSpanish){
            chosenList[0]=spanishList[0];
            chosenList[1]=spanishList[1];
            chosenList[2]=spanishList[2];
            chosenList[3]=spanishList[3];
            chosenList[4]=spanishList[4];

            System.out.println("You chose Spanish");
        }
            else if (isFrench){
                chosenList[0]=frenchList[0];
                chosenList[1]=frenchList[1];
                chosenList[2]=frenchList[2];
                chosenList[3]=frenchList[3];
                chosenList[4]=frenchList[4];
                 System.out.println("You chose French");
            }
             else if (isEnglish){
                chosenList[0]=englishList[0];
                chosenList[1]=englishList[1];
                chosenList[2]=englishList[2];
                chosenList[3]=englishList[3];
                chosenList[4]=englishList[4];
                 System.out.println("You chose English");
            }
            else if (isGerman){
            chosenList[0]=germanList[0];
            chosenList[1]=germanList[1];
            chosenList[2]=germanList[2];
            chosenList[3]=germanList[3];
            chosenList[4]=germanList[4];

                System.out.println("You chose German");
            }
            else{
                System.out.println("Invalid language. Defaulting to Spanish.");
                chosenList[0]=spanishList[0];
                chosenList[1]=spanishList[1];
                chosenList[2]=spanishList[2];
                chosenList[3]=spanishList[3];
                chosenList[4]=spanishList[4];
            }
        double randomNum = Math.random();
        double mysteryNum = randomNum*5.0;
        int chosenIndex = (int) mysteryNum;
          if (chosenIndex == 0) {
            word = chosenList[0];
        } else if (chosenIndex == 1) {
            word = chosenList[1];
        } else if (chosenIndex == 2) {
            word = chosenList[2];
        } else if (chosenIndex == 3) {
            word = chosenList[3];
        } else {
            word = chosenList[4];
        }
        char firstLetter = word.charAt(0);
        chosenWord[0] = firstLetter;
        char secondLetter = word.charAt(1);
        chosenWord[1] = secondLetter;
        char thirdLetter = word.charAt(2);
        chosenWord[2] = thirdLetter;
        char fourthLetter = word.charAt(3);
        chosenWord[3] = fourthLetter;
        char fifthLetter = word.charAt(4);
        chosenWord[4] = fifthLetter;
    
        System.out.println("Chosen word: " + word);
    }
}