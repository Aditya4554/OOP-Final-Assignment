/**
 * The CompetitorList class is used to manage a list of Competitor objects.
 * It provides methods to add competitors, load competitors from a database,
 * retrieve statistics, and find the top-performing competitor.
 * 
 * This class acts as a controller for handling competitor-related operations
 * such as storage, analysis, and retrieval.
 * 
 * @author Aditya Shiwakoti
 */
package Assignment;

import java.util.ArrayList;

public class CompetitorList {

    /**
     * ArrayList that stores all competitors.
     */
    private ArrayList<Competitor> competitors;

    /**
     * Default constructor that initializes the competitor list.
     */
    public CompetitorList() {
        competitors = new ArrayList<>();
    }

    /**
     * Adds a new competitor to the list.
     *
     * @param c the Competitor object to be added
     */
    public void addCompetitor(Competitor c) {
        competitors.add(c);
    }

    /**
     * Loads all competitors from the database and stores them in the list.
     * This method uses the DBManager class to retrieve data.
     */
    public void selectCompetitor() {
        DBManager load = new DBManager();
        competitors = load.selectAllCompetitors();
    }

    /**
     * Returns the list of all competitors.
     *
     * @return an ArrayList containing all Competitor objects
     */
    public ArrayList<Competitor> getAllCompetitors() {
        return competitors;
    }

    /**
     * Returns the total number of competitors in the list.
     *
     * @return total number of competitors
     */
    public int getTotalCompetitors() {
        return competitors.size();
    }

    /**
     * Finds and returns the competitor with the highest overall score.
     *
     * @return the top-performing Competitor, or null if the list is empty
     */
    public Competitor getTopPerformer() {

        if (competitors.isEmpty()) {
            return null;
        }

        Competitor best = competitors.get(0);

        for (Competitor c : competitors) {
            if (c.getOverallScore() > best.getOverallScore()) {
                best = c;
            }
        }
        return best;
    }

    /**
     * Calculates the frequency of scores (1 to 5) given by all competitors.
     *
     * @return an integer array where each index represents the score frequency
     */
    public int[] getScoreFrequency() {

        int[] frequency = new int[6]; // index 1–5

        for (Competitor c : competitors) {
            for (int score : c.getScoreArray()) {
                frequency[score]++;
            }
        }
        return frequency;
    }
    /**
     * Finds and returns a competitor by their ID.
     * Searches through the list of competitors and returns the one matching the given ID.
     *
     * @param competitorID the ID of the competitor to search for
     * @return the Competitor object with the matching ID, or null if not found
     */
    public Competitor findCompetitorByID(int competitorID) {
        for (Competitor c : competitors) {
            if (c.getCompetitorID() == competitorID) {
                return c;
            }
        }
        return null;
    }

}
