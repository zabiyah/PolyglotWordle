public class GameStats {

    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private int totalAttempts;
    private int bestScore;
    private String playerLevel;
private int totalHintsPerGame;
    private int currentStreak;
    private int longestStreak;
    private int perfectGames;
    private int hintsUsed;
    private int gamesWithoutHints;

    private int[] guessDistribution;

    public GameStats() {
    playerLevel = "Beginner";
    totalHintsPerGame = 0;
        gamesPlayed = 0;
        gamesWon = 0;
        gamesLost = 0;
        totalAttempts = 0;
        bestScore = 0;

        currentStreak = 0;
        longestStreak = 0;
        perfectGames = 0;
        hintsUsed = 0;
        gamesWithoutHints = 0;

        guessDistribution = new int[6];
    }
    public void recordHint() {
    hintsUsed++;
    totalHintsPerGame++;
}
public void recordWin(int attempts) {

    gamesPlayed++;
    gamesWon++;
    totalAttempts += attempts;

    if (bestScore == 0 || attempts < bestScore) {
        bestScore = attempts;
    }

    currentStreak++;

    if (currentStreak > longestStreak) {
        longestStreak = currentStreak;
    }

    if (attempts == 1) {
        perfectGames++;
    }

    if (totalHintsPerGame == 0) {
        gamesWithoutHints++;
    }

    if (attempts >= 1 && attempts <= 6) {
        guessDistribution[attempts - 1]++;
    }

    totalHintsPerGame = 0;
}

public void recordLoss(int attempts) {

    gamesPlayed++;
    gamesLost++;
    totalAttempts += attempts;

    currentStreak = 0;

    totalHintsPerGame = 0;
}
public void displayGuessDistribution() {

    System.out.println("GUESS DISTRIBUTION");

    for (int i = 0; i < guessDistribution.length; i++) {

        System.out.println(
            (i + 1) + " Attempts: " + guessDistribution[i]
        );
    }
}
public String getPlayerLevel() {

    if (gamesWon >= 20) {
        playerLevel = "Wordle Master";
    }
    else if (gamesWon >= 10) {
        playerLevel = "Advanced";
    }
    else if (gamesWon >= 5) {
        playerLevel = "Intermediate";
    }
    else {
        playerLevel = "Beginner";
    }

    return playerLevel;
}
public double getLossPercentage() {

    if (gamesPlayed == 0) {
        return 0;
    }

    return (double) gamesLost / gamesPlayed * 100;
}
public void displayPerformance() {

    System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
    System.out.println("      PLAYER PROFILE");
    System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^");

    System.out.println("Player Level: " + getPlayerLevel());



    System.out.println("Loss Percentage: "
        + String.format("%.2f", getLossPercentage()) + "%");



    System.out.println("Total Hints Used: " + hintsUsed);

    System.out.println("Longest Winning Streak: " + longestStreak);

    System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
}
public void resetStats() {

    gamesPlayed = 0;
    gamesWon = 0;
    gamesLost = 0;
    totalAttempts = 0;
    bestScore = 0;

    currentStreak = 0;
    longestStreak = 0;
    perfectGames = 0;
    hintsUsed = 0;
    gamesWithoutHints = 0;

    totalHintsPerGame = 0;

    for (int i = 0; i < guessDistribution.length; i++) {
        guessDistribution[i] = 0;
    }

    playerLevel = "Beginner";

    System.out.println("Your statistics have been reset!");
}
public void displayAchievements() {

    System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^");
    System.out.println("     ACHIEVEMENTS");
    System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^");

    if (gamesWon >= 1) {
        System.out.println("[UNLOCKED] First Victory!");
    }

    if (perfectGames >= 1) {
        System.out.println("[UNLOCKED] Lucky Genius!");
    }

    if (gamesWon >= 5) {
        System.out.println("[UNLOCKED] Wordle Enthusiast!");
    }

    if (longestStreak >= 3) {
        System.out.println("[UNLOCKED] On Fire!");
    }

    if (gamesWithoutHints >= 5) {
        System.out.println("[UNLOCKED] Independent Thinker!");
    }

    if (gamesPlayed >= 10) {
        System.out.println("[UNLOCKED] Dedicated Player!");
    }
}
}