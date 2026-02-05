package Assignment;

/**
 * Represents a competitor participating in the quiz competition.
 * Stores personal details and scores for 5 rounds.
 */
public class Competitor {

    /** Unique ID assigned to the competitor */
    private int competitorID;

    /** Competitor's name object */
    private Name name;

    /** Skill level of the competitor */
    private String level;

    /** Country the competitor represents */
    private String country;

    /** Scores from 5 quiz rounds */
    private int[] scores; // length = 5 (5 rounds)

    /**
     * ORIGINAL CONSTRUCTOR
     * Creates a competitor with provided details and initializes scores.
     *
     * @param competitorID unique identifier
     * @param name competitor name object
     * @param level competitor skill level
     * @param country competitor country
     * @param scores array of round scores
     */
    public Competitor(int competitorID, Name name, String level, String country, int[] scores) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;

        // Ensure scores always have length 5
        this.scores = new int[5];

        for(int i = 0; i < 5 && i < scores.length; i++) {
            this.scores[i] = scores[i];
        }
    }

    /**
     * Gets competitor ID.
     *
     * @return competitor ID
     */
    public int getCompetitorID() { 
        return competitorID; 
    }

    /**
     * Gets competitor name.
     *
     * @return name object
     */
    public Name getName() { 
        return name; 
    }

    /**
     * Gets competitor level.
     *
     * @return level string
     */
    public String getLevel() { 
        return level; 
    }

    /**
     * Gets competitor country.
     *
     * @return country string
     */
    public String getCountry() { 
        return country; 
    }

    /**
     * Gets score array.
     *
     * @return array of scores
     */
    public int[] getScoreArray() { 
        return scores; 
    }

    /**
     * Sets score for a specific round.
     *
     * @param roundIndex round number (0–4)
     * @param score score to assign
     */
    public void setScoreForRound(int roundIndex, int score) {
        if(roundIndex >=0 && roundIndex < 5) {
            scores[roundIndex] = score;
        }
    }

    /**
     * Calculates total score across all rounds.
     *
     * @return total score
     */
    public int getTotalScore() {
        int sum = 0;
        for(int s : scores) sum += s;
        return sum;
    }

    // ================= ADDED =================

    /**
     * Calculates average score for sorting/display.
     *
     * @return overall average score
     */
    public double getOverallScore() {

        double total = 0;

        for(int s : scores) {
            total += s;
        }

        return total / scores.length;
    }

    /**
     * Builds full competitor detail string.
     *
     * @return formatted full information
     */
    public String getFullDetails() {

        String scoreList = "";

        for(int s : scores) {
            scoreList += s + " ";
        }

        return "Competitor ID: " + competitorID +
               "\nName: " + name.getFullName() +
               "\nLevel: " + level +
               "\nCountry: " + country +
               "\nScores: " + scoreList +
               "\nOverall Score: " + getOverallScore();
    }

    /**
     * Builds short summary description.
     *
     * @return compact competitor info string
     */
    public String getShortDetails() {

        return competitorID + " - " +
               name.getInitials() +
               " (" + level + ") Overall: " +
               getOverallScore();
    }
}
