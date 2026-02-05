package Assignment;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Dashboard class - Main menu GUI for the quiz application
 * Provides navigation to different features: Quiz, Leaderboard, Details, and Quit
 */
public class Dashboard extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    // Main content panel that holds all GUI components
    private JPanel contentPane;
    
    // Stores the current logged-in competitor/user
    private Competitor currentUser;

    /**
     * Main method - Entry point for standalone testing
     * Creates a dummy competitor and launches the dashboard
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                // Create dummy competitor for testing purposes
                Name dummyName = new Name("Test", "User");
                Competitor dummy = new Competitor(0, dummyName, "Beginner", "Nepal", new int[]{0,0,0,0,0});
                
                // Create and display dashboard with dummy user
                Dashboard frame = new Dashboard(dummy);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Constructor - Initializes the Dashboard GUI
     * @param user - The current competitor/user logged into the system
     */
    public Dashboard(Competitor user) {
        // Store the current user
        this.currentUser = user;
        
        // Set window to close application when X button is clicked
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Set window position (x=100, y=100) and size (width=1312, height=832)
        setBounds(100, 100, 1312, 832);
        
        // Initialize main content panel with black background
        contentPane = new JPanel();
        contentPane.setBackground(new Color(0, 0, 0)); // Black background
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); // 5px padding on all sides
        setContentPane(contentPane);
        contentPane.setLayout(null); // Use absolute positioning for components

        // START QUIZ BUTTON
        // Opens the quiz/question window when clicked
        JButton btnNewButton = new JButton("START QUIZ");
        btnNewButton.setBackground(new Color(0, 255, 255)); // Cyan background
        btnNewButton.setForeground(new Color(0, 0, 0)); // Black text
        btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font size
        // Action listener - opens Question window with current user
        btnNewButton.addActionListener(e -> new Question(currentUser).setVisible(true));
        btnNewButton.setBounds(435, 171, 310, 87); // Position and size
        contentPane.add(btnNewButton);

        // USER LABEL
        // Displays the current user's full name at the top
        JLabel lblNewLabel = new JLabel("USER: " + currentUser.getName().getFullName());
        lblNewLabel.setForeground(new Color(0, 255, 255)); // Cyan text
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 70)); // Large bold font
        lblNewLabel.setBounds(10, 11, 1249, 97); // Position and size
        contentPane.add(lblNewLabel);

        // LEADERBOARD BUTTON
        // Opens the leaderboard/rankings table when clicked
        JButton btnNewButton_1 = new JButton("LEADERBOARD");
        btnNewButton_1.setBackground(new Color(0, 255, 255)); // Cyan background
        btnNewButton_1.setForeground(new Color(0, 0, 0)); // Black text
        // Action listener - opens leaderboard table GUI
        btnNewButton_1.addActionListener(e -> new tableGUI().setVisible(true));
        btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font size
        btnNewButton_1.setBounds(435, 330, 310, 87); // Position and size
        contentPane.add(btnNewButton_1);

        // DETAILS BUTTON
        // Opens the competitor details/profile window when clicked
        JButton btnNewButton_2 = new JButton("DETAILS");
        btnNewButton_2.setBackground(new Color(0, 255, 255)); // Cyan background
        btnNewButton_2.setForeground(new Color(0, 0, 0)); // Black text
        // Action listener - opens Details window with current user
        btnNewButton_2.addActionListener(e -> new Details(currentUser).setVisible(true));
        btnNewButton_2.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font size
        btnNewButton_2.setBounds(435, 485, 310, 87); // Position and size
        contentPane.add(btnNewButton_2);

        // QUIT BUTTON
        // Exits the application when clicked
        JButton btnNewButton_3 = new JButton("QUIT");
        btnNewButton_3.setBackground(new Color(0, 255, 255)); // Cyan background
        btnNewButton_3.setForeground(new Color(0, 0, 0)); // Black text
        btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font size
        btnNewButton_3.setBounds(435, 641, 310, 87); // Position and size
        // Action listener - terminates the application
        btnNewButton_3.addActionListener(e -> System.exit(0));
        contentPane.add(btnNewButton_3);
    }
}