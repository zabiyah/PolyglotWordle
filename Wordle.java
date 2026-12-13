import java.util.Scanner;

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
    public void play(String lang,GameStats stats){ //zabiyah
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
    
        boolean hintUsed = false;
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("Welcome to our Wordle game... heh");
        System.out.println("          >_<            ");
        System.out.println("You have 6 attempts to guess the 5-letter word.");
        System.out.println("Some main rules:");
        System.out.println("Key:");
        System.out.println("[G] Correct letter, correct position.");
        System.out.println("[Y] Correct letter, wrong position.");
        System.out.println("[X] This letter isn't in the word");
        System.out.println("Ask for a hint at anytime by writing 'HINT' ");

        Scanner scanner = new Scanner(System.in);
        boolean hasWon = false;
        int attempts = 0;
        while (attempts<6){
            int attemptNum = attempts + 1 ;
            System.out.println("Attempt "+attemptNum+" of 6:");
            System.out.print("Enter your guess (5 letters) ");
            String guess = scanner.nextLine().trim().toUpperCase();
            if(guess.length()!=5){
                if((guess.toLowerCase()).equals("hint")){
                    if(!hintUsed){
                        System.out.println("Here is your hint");
                        System.out.println(getHint());
                        hintUsed = true;
                        stats.recordHint();
                    }
                    else{
                        System.out.println("Hint already used");
                    }
                }
                else{
                    System.out.println("BRO I SAID THE WORD SHOULD BE 5 LETTERS LONG");
                System.out.println("Growls");
                System.out.println("Try it again mh");}
                continue;
            }
            attempts++;
            if(guess.equals(word)){
                System.out.println("Result: [G][G][G][G][G]");
                System.out.println("CONGRATSSS U GUESSED IT IN "+attempts+" ATTEMPTS");
                hasWon = true;
                stats.recordWin(attempts);
                printQuote(lower);
                break;
            }
            char g0 = guess.charAt(0);
            char g1 = guess.charAt(1);
            char g2 = guess.charAt(2);
            char g3 = guess.charAt(3);
            char g4 = guess.charAt(4);

            String feedback0 = checkLetter(g0, 0, guess);
        String feedback1 = checkLetter(g1, 1, guess);
        String feedback2 = checkLetter(g2, 2, guess);
        String feedback3 = checkLetter(g3, 3, guess);
       String feedback4 = checkLetter(g4, 4, guess);

            System.out.print("Result:  ");
            System.out.print(feedback0 + " ");
            System.out.print(feedback1 + " ");
            System.out.print(feedback2 + " ");
            System.out.print(feedback3 + " ");
            System.out.print(feedback4);
            System.out.println();

            System.out.print("Letters:  ");
            System.out.print(" " + g0 + "   ");
            System.out.print(" " + g1 + "   ");
            System.out.print(" " + g2 + "   ");
            System.out.print(" " + g3 + "   ");
            System.out.print(" " + g4);
            System.out.println();
            
        } if (!hasWon&&attempts==6){
                System.out.println("Ok sorry the word was "+word);}
                stats.recordLoss(attempts);
                stats.displayAchievements();
                stats.displayGuessDistribution();
            }
      

private String checkLetter(char guessChar, int position, String guess) { // connor

    if (guessChar == chosenWord[position]) {
        return "[G]";
    }

    int totalCount = 0;

    for (int i = 0; i < 5; i++) {
        if (guessChar == chosenWord[i]) {
            totalCount++;
        }
    }

    int greenCount = 0;

    for (int i = 0; i < 5; i++) {
        if (guess.charAt(i) == guessChar &&
            chosenWord[i] == guessChar) {
            greenCount++;
        }
    }

    int yellowCount = 0;

    for (int i = 0; i < position; i++) {

        if (guess.charAt(i) == guessChar &&
            chosenWord[i] != guessChar) {

            int previousTotal = 0;

            for (int j = 0; j < 5; j++) {
                if (chosenWord[j] == guessChar) {
                    previousTotal++;
                }
            }

            int previousGreen = 0;

            for (int j = 0; j < 5; j++) {
                if (guess.charAt(j) == guessChar &&
                    chosenWord[j] == guessChar) {
                    previousGreen++;
                }
            }

            if (yellowCount < previousTotal - previousGreen) {
                yellowCount++;
            }
        }
    }

    if (totalCount > greenCount + yellowCount) {
        return "[Y]";
    }

    return "[X]";
}
private void printQuote(String lang){//Connor
    System.out.println("And here is a quote we would like to leave you with heh ");
    if((lang.toLowerCase()).equals("english")){
        System.out.println();
        System.out.println("Brevity is the soul of wit");
        System.out.println("- William Shakespeare");
        System.out.println();
        System.out.println("Being concise is an important part of being clever!");
    }
     else if ((lang.toLowerCase()).equals("french")) {
        System.out.println();
        System.out.println("Le cœur a ses raisons, que la raison ne connaît point.");
        System.out.println("- Blaise Pascal");
        System.out.println();
        System.out.println("The heart has its reasons, which reason does not know.");
    }

    else if ((lang.toLowerCase()).equals("german")) {
        System.out.println();
        System.out.println("Mit der Dummheit kämpfen Götter selbst vergebens.");
        System.out.println("- Friedrich Schiller");
        System.out.println();
        System.out.println("Against stupidity, the gods themselves contend in vain.");
    }
    else{
        System.out.println();
        System.out.println("El que lee mucho y anda mucho vee mucho y sabe mucho.");
        System.out.println("- Don Quixote");
        System.out.println();
        System.out.println("Whoever reads much and travels much sees much and knows much.");

    }}
//AI code

private String getHint() {

    // Spanish hints
    if (word.equals("NOVIA")) {
        return "Significant other";
    }
    else if (word.equals("BAILO")) {
        return "Me doing a boogie";
    }
    else if (word.equals("HUEVO")) {
        return "Unvegan protein gains";
    }
    else if (word.equals("CABRA")) {
        return "Mountain climber.";
    }
    else if (word.equals("GATOS")) {
        return "Meow";
    }

    // English hints
    else if (word.equals("CRISP")) {
        return "Crunchy and fresh.";
    }
    else if (word.equals("WOOZY")) {
        return "Dizzy.";
    }
    else if (word.equals("SMELL")) {
        return "A human sense";
    }
    else if (word.equals("EAGLE")) {
        return "America";
    }
    else if (word.equals("POOPY")) {
        return "Lindt chocolate guy";
    }

    // French hints
    else if (word.equals("MERDE")) {
        return "Me making poop";
    }
    else if (word.equals("PETER")) {
        return "Fart";
    }
    else if (word.equals("OURSE")) {
        return "She is beautiful and furry";
    }
    else if (word.equals("FORET")) {
        return "A place filled with trees.";
    }
    else if (word.equals("AMOUR")) {
        return "A five-letter feeling associated with romance.";
    }

    // German hints
    else if (word.equals("TISCH")) {
        return "You might eat dinner on this.";
    }
    else if (word.equals("SCHUH")) {
        return "You wear one of these on your foot.";
    }
    else if (word.equals("MUTZE")) {
        return "Something you wear on your head.";
    }
    else if (word.equals("MAUSE")) {
        return "Small rodents";
    }
    else if (word.equals("ZEIGE")) {
        return "I show";
    }

    return "Try thinking about the meaning of the word!";
 }

}
