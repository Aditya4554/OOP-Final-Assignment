package Assignment;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Question class - Quiz GUI window that displays questions and handles quiz logic
 * Manages 5 rounds of 5 questions each (25 questions total)
 * Tracks scores for each round and updates competitor's scores in database
 */
public class Question extends JFrame {
    // The competitor currently taking the quiz
    private Competitor currentUser;
    
    // List of all questions loaded from database
    private ArrayList<QuestionModel> questions; 
    
    // Current question index (0-24 for 25 questions total)
    private int currentIndex = 0;
    
    // Current round number (0-4 for 5 rounds total)
    private int currentRound = 0; // 0..4
    
    // Score accumulated in the current round
    private int roundScore = 0;

    // GUI components for displaying questions and options
    private JLabel lblQuestion; // Displays the question text
    private JRadioButton option1, option2, option3, option4; // Four answer options
    private ButtonGroup group; // Groups radio buttons so only one can be selected
    private JButton btnNext; // Button to proceed to next question

    // Number of questions per round
    private int questionsPerRound = 5;

    /**
     * Constructor - Initializes the quiz window and loads questions
     * @param user - The competitor taking the quiz
     */
    public Question(Competitor user) {
        // Store the current user
        this.currentUser = user;

        // Load all questions from database and randomize their order
        questions = loadQuestionsFromDB();
        Collections.shuffle(questions); // Randomize question order
        
        // Limit to 25 questions (5 rounds × 5 questions) if more are available
        if(questions.size() > 25) questions = new ArrayList<>(questions.subList(0, 25));

        // Set window to dispose (close) when X button is clicked (doesn't exit app)
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Set window position (x=100, y=100) and size (width=1282, height=768)
        setBounds(100, 100, 1282, 768);
        
        // Initialize main content panel with black background
        JPanel contentPane = new JPanel();
        contentPane.setBackground(Color.BLACK); // Black background
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); // 5px padding on all sides
        setContentPane(contentPane);
        contentPane.setLayout(null); // Use absolute positioning

        // QUESTION LABEL
        // Displays the current question text with round and question number
        lblQuestion = new JLabel("");
        lblQuestion.setForeground(Color.CYAN); // Cyan text
        lblQuestion.setFont(new Font("Tahoma", Font.BOLD, 30)); // Large bold font
        lblQuestion.setBounds(50, 50, 1100, 100); // Position and size
        contentPane.add(lblQuestion);

        // CREATE FOUR RADIO BUTTON OPTIONS
        // Each option is positioned vertically with 100px spacing
        option1 = createOption(50, 180, contentPane); // First option
        option2 = createOption(50, 280, contentPane); // Second option
        option3 = createOption(50, 380, contentPane); // Third option
        option4 = createOption(50, 480, contentPane); // Fourth option

        // GROUP RADIO BUTTONS
        // ButtonGroup ensures only one option can be selected at a time
        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        // NEXT BUTTON
        // Button to submit answer and move to next question
        btnNext = new JButton("NEXT");
        btnNext.setBackground(new Color(0, 255, 255)); // Cyan background
        btnNext.setBounds(609, 601, 150, 50); // Position and size
        btnNext.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
        contentPane.add(btnNext);
        // Action listener - proceeds to next question when clicked
        btnNext.addActionListener(e -> nextQuestion());

        // INITIAL DISPLAY
        // Show first question if questions were loaded, otherwise show error
        if(!questions.isEmpty()) showQuestion();
        else JOptionPane.showMessageDialog(this, "No questions found!");
    }

    /**
     * Helper method to create a radio button option with consistent styling
     * @param x - X position
     * @param y - Y position
     * @param panel - Parent panel to add the option to
     * @return Configured JRadioButton
     */
    private JRadioButton createOption(int x, int y, JPanel panel) {
        JRadioButton option = new JRadioButton("");
        option.setBounds(x, y, 900, 50); // Position and size
        option.setBackground(Color.BLACK); // Black background
        option.setForeground(Color.CYAN); // Cyan text
        option.setFont(new Font("Tahoma", Font.PLAIN, 25)); // Medium font
        panel.add(option); // Add to panel
        return option;
    }

    /**
     * Displays the current question and its four options on screen
     * Updates the question label and radio button texts
     */
    private void showQuestion() {
        // Calculate actual question index in the list (0-24)
        // Formula: (current round × 5) + (question number within round)
        int index = currentRound * questionsPerRound + (currentIndex % questionsPerRound);
        
        // Get the question object from the list
        QuestionModel q = questions.get(index);
        
        // Set question text with round number and question number
        // Example: "Round 1 Q1: What is 2+2?"
        lblQuestion.setText("Round " + (currentRound+1) + " Q" + ((currentIndex%questionsPerRound)+1) + ": " + q.getQuestionText());
        
        // Set text for all four radio button options
        option1.setText(q.getOption1());
        option2.setText(q.getOption2());
        option3.setText(q.getOption3());
        option4.setText(q.getOption4());
        
        // Clear any previous selection
        group.clearSelection();
    }

    /**
     * Handles the logic when NEXT button is clicked
     * Checks if answer is correct, updates scores, and proceeds to next question or round
     */
    private void nextQuestion() {
        // Calculate actual question index in the list
        int index = currentRound * questionsPerRound + (currentIndex % questionsPerRound);
        
        // Get the current question object
        QuestionModel q = questions.get(index);

        // Determine which radio button is selected (if any)
        JRadioButton selected = null;
        if(option1.isSelected()) selected = option1;
        else if(option2.isSelected()) selected = option2;
        else if(option3.isSelected()) selected = option3;
        else if(option4.isSelected()) selected = option4;

        // Check if selected answer is correct and increment round score
        if(selected != null && selected.getText().equals(q.getAnswer())) roundScore++;

        // Move to next question
        currentIndex++;

        // CHECK IF ROUND IS FINISHED
        // If currentIndex is a multiple of 5, the round is complete
        if(currentIndex % questionsPerRound == 0) {
            // Save the round score to the competitor's score array
            currentUser.setScoreForRound(currentRound, roundScore);
            
            // Reset round score for next round
            roundScore = 0;
            
            // Move to next round
            currentRound++;
        }

        // DETERMINE NEXT ACTION
        // If more rounds remain (rounds 0-4), show next question
        if(currentRound < 5) showQuestion();
        // Otherwise, all 5 rounds are complete - finish quiz
        else finishQuiz();
    }

    /**
     * Finishes the quiz by saving scores to database and showing final results
     * Called after all 5 rounds (25 questions) are completed
     */
    private void finishQuiz() {
        // Update competitor's scores in the database
        new DBManager().updateCompetitor(currentUser);
        
        // Show completion message with total score
        JOptionPane.showMessageDialog(this, "Quiz Finished! Total Score: " + currentUser.getTotalScore());
        
        // Close the quiz window
        this.dispose();
    }

    /**
     * Loads all questions from the database
     * @return ArrayList of QuestionModel objects containing all questions
     */
    private ArrayList<QuestionModel> loadQuestionsFromDB() {
        // Create empty list to store questions
        ArrayList<QuestionModel> list = new ArrayList<>();
        
        // Try-with-resources for automatic connection and resource management
        try (java.sql.Connection con = new DBConnection().getConnection();
             java.sql.Statement st = con.createStatement();
             java.sql.ResultSet rs = st.executeQuery("SELECT * FROM questions")) {

            // Loop through all rows in the result set
            while(rs.next()) {
                // Create QuestionModel object from database row and add to list
                list.add(new QuestionModel(
                        rs.getInt("id"),              // Question ID
                        rs.getString("question"),      // Question text
                        rs.getString("option1"),       // First option
                        rs.getString("option2"),       // Second option
                        rs.getString("option3"),       // Third option
                        rs.getString("option4"),       // Fourth option
                        rs.getString("answer")         // Correct answer
                ));
            }

        } catch(Exception e) { 
            // Handle any database errors
            System.out.println("DB error: "+e.getMessage()); 
        }
        
        // Return the list of questions
        return list;
    }
}