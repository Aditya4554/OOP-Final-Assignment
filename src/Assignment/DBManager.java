package Assignment;

import java.sql.*;
import java.util.ArrayList;

/**
 * DBManager class - Handles all database operations for competitors
 * Provides CRUD (Create, Read, Update, Delete) operations for the competitors table
 */
public class DBManager {

    // Database connection object used to connect to the database
    private DBConnection db = new DBConnection();

    // ---------- Insert Competitor ----------
    /**
     * Inserts a new competitor into the database
     * @param c - The Competitor object to be inserted
     */
    public void insertCompetitor(Competitor c) {
        // SQL query with 10 placeholders (?) for competitor data
        String sql = "INSERT INTO competitors VALUES (?,?,?,?,?,?,?,?,?,?)";

        // Try-with-resources ensures connection and statement are closed automatically
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Set parameter 1: Competitor ID
            ps.setInt(1, c.getCompetitorID());
            
            // Set parameter 2: First name (split full name by space and take first part)
            ps.setString(2, c.getName().getFullName().split(" ")[0]);
            
            // Set parameter 3: Last name (split full name by space and take second part)
            ps.setString(3, c.getName().getFullName().split(" ")[1]);
            
            // Set parameter 4: Competitor level (e.g., Beginner, Intermediate, Advanced)
            ps.setString(4, c.getLevel());
            
            // Set parameter 5: Country
            ps.setString(5, c.getCountry());

            // Get the array of 5 scores
            int[] scores = c.getScoreArray();
            
            // Set parameters 6-10: Loop through scores and set each one
            for (int i = 0; i < scores.length; i++) {
                ps.setInt(6 + i, scores[i]); // 6+0=6, 6+1=7, ... 6+4=10
            }

            // Execute the INSERT query
            ps.executeUpdate();
            System.out.println("Competitor inserted successfully");

        } catch (SQLException e) {
            // Handle any SQL errors during insertion
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    // ---------- Update Competitor ----------
    /**
     * Updates an existing competitor's scores in the database
     * @param c - The Competitor object with updated scores
     */
    public void updateCompetitor(Competitor c) {
        // SQL query to update only the 5 scores for a specific competitor ID
        String sql = "UPDATE competitors SET score1=?, score2=?, score3=?, score4=?, score5=? WHERE competitorID=?";

        // Try-with-resources for automatic resource management
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Get the updated scores array
            int[] scores = c.getScoreArray();
            
            // Set parameters 1-5: Loop through and set each score
            for (int i = 0; i < scores.length; i++) {
                ps.setInt(i + 1, scores[i]); // i+1 because SQL parameters start at 1
            }
            
            // Set parameter 6: Competitor ID (WHERE clause condition)
            ps.setInt(6, c.getCompetitorID());

            // Execute the UPDATE query
            ps.executeUpdate();
            System.out.println("Competitor updated successfully");

        } catch (SQLException e) {
            // Handle any SQL errors during update
            System.out.println("Update error: " + e.getMessage());
        }
    }

    // ---------- Select Competitor ----------
    /**
     * Retrieves a single competitor from the database by their ID
     * @param competitorID - The ID of the competitor to retrieve
     * @return Competitor object if found, null if not found
     */
    public Competitor selectCompetitor(int competitorID) {
        // SQL query to get all columns for a specific competitor
        String sql = "SELECT * FROM competitors WHERE competitorID = ?";
        Competitor competitor = null; // Initialize as null (not found by default)

        // Try-with-resources for automatic resource management
        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Set the competitor ID parameter
            ps.setInt(1, competitorID);
            
            // Execute query and get result set
            ResultSet rs = ps.executeQuery();

            // Check if a record was found
            if (rs.next()) {
                // Create Name object from first and last name columns
                Name name = new Name(rs.getString("firstName"), rs.getString("lastName"));
                
                // Create array with all 5 scores from database columns
                int[] scores = {
                        rs.getInt("score1"),
                        rs.getInt("score2"),
                        rs.getInt("score3"),
                        rs.getInt("score4"),
                        rs.getInt("score5")
                };
                
                // Create Competitor object with all retrieved data
                competitor = new Competitor(
                        rs.getInt("competitorID"),
                        name,
                        rs.getString("level"),
                        rs.getString("country"),
                        scores
                );
            }

        } catch (SQLException e) {
            // Handle any SQL errors during selection
            System.out.println("Select error: " + e.getMessage());
        }

        // Return the competitor object (or null if not found)
        return competitor;
    }

    // ---------- Select All Competitors ----------
    /**
     * Retrieves all competitors from the database
     * @return ArrayList containing all Competitor objects
     */
    public ArrayList<Competitor> selectAllCompetitors() {
        // Create empty list to store all competitors
        ArrayList<Competitor> list = new ArrayList<>();
        
        // SQL query to get all competitors (no WHERE clause)
        String sql = "SELECT * FROM competitors";

        // Try-with-resources for automatic resource management
        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            // Loop through all rows in the result set
            while (rs.next()) {
                // Create Name object from first and last name columns
                Name name = new Name(rs.getString("firstName"), rs.getString("lastName"));
                
                // Create array with all 5 scores from database columns
                int[] scores = {
                        rs.getInt("score1"),
                        rs.getInt("score2"),
                        rs.getInt("score3"),
                        rs.getInt("score4"),
                        rs.getInt("score5")
                };
                
                // Create Competitor object with retrieved data
                Competitor c = new Competitor(
                        rs.getInt("competitorID"),
                        name,
                        rs.getString("level"),
                        rs.getString("country"),
                        scores
                );
                
                // Add competitor to the list
                list.add(c);
            }

        } catch (Exception e) {
            // Handle any errors during retrieval
            System.out.println("Error loading competitors: " + e.getMessage());
        }

        // Return the complete list of competitors
        return list;
    }
}