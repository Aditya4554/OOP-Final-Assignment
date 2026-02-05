package Assignment;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * Details class - GUI window that displays detailed information about a competitor
 * Shows full details, short details, and statistical summary of all competitors
 */
public class Details extends JFrame {

	private static final long serialVersionUID = 1L;
	
	// Main content panel that holds all GUI components
	private JPanel contentPane;
	
	// Text field in the top-right corner (purpose unclear from code)
	private JTextField id;
	
	// ADDED: These three variables to make them accessible in ActionListener
	private JLabel fullDetails;
	private JLabel shortDetails;
	private CompetitorList list;

	/**
	 * Main method - Entry point for standalone testing
	 * Creates a dummy competitor and displays the Details window
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				// Create dummy competitor for testing
				Name dummyName = new Name("Test", "User");
				Competitor dummy = new Competitor(0, dummyName, "Beginner", "Nepal", new int[]{0,0,0,0,0});
				
				// Create and display Details window with dummy user
				Details frame = new Details(dummy);
				frame.setVisible(true);
			} catch (Exception e) { e.printStackTrace(); }
		});
	}

	/**
	 * Constructor - Initializes the Details GUI window
	 * @param user - The competitor whose details will be displayed
	 */
	public Details(Competitor user) {
		// Set window to close application when X button is clicked
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Set window position (x=100, y=100) and size (width=1536, height=1398)
		setBounds(100, 100, 1536, 1398);
		
		// Initialize main content panel
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255)); // White text color
		contentPane.setBackground(new Color(0, 0, 0)); // Black background
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); // 5px padding on all sides
		setContentPane(contentPane);
		contentPane.setLayout(null); // Use absolute positioning

		// PAGE TITLE - "DETAILS"
		// Main heading at the top center of the window
		JLabel lblNewLabel = new JLabel("DETAILS");
		lblNewLabel.setForeground(new Color(255, 255, 255)); // White text
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 60)); // Large bold font
		lblNewLabel.setBounds(568, 0, 298, 104); // Position and size
		contentPane.add(lblNewLabel);

		// SECTION HEADER - "FULL DETAILS"
		// Label for the full details section
		JLabel lblNewLabel_2 = new JLabel("FULL DETAILS");
		lblNewLabel_2.setForeground(new Color(0, 255, 255)); // Cyan text
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		lblNewLabel_2.setBounds(0, 109, 269, 78); // Position and size
		contentPane.add(lblNewLabel_2);

		// SECTION HEADER - "SHORT DETAILS"
		// Label for the short details section
		JLabel lblNewLabel_1 = new JLabel("SHORT DETAILS");
		lblNewLabel_1.setForeground(new Color(0, 255, 255)); // Cyan text
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		lblNewLabel_1.setBounds(10, 416, 298, 71); // Position and size
		contentPane.add(lblNewLabel_1);

		// SECTION HEADER - "STATISTICAL SUMMARY"
		// Label for the statistics section
		JLabel lblNewLabel_3 = new JLabel("STATISTICAL SUMMARY");
		lblNewLabel_3.setForeground(new Color(0, 255, 255)); // Cyan text
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		lblNewLabel_3.setBounds(0, 556, 500, 71); // Position and size
		contentPane.add(lblNewLabel_3);

		// BACK BUTTON
		// Button to close this window and return to previous screen
		JButton btnNewButton = new JButton("BACK");
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 30)); // Medium font
		btnNewButton.setForeground(new Color(0, 0, 0)); // Black text
		btnNewButton.setBackground(new Color(0, 255, 255)); // Cyan background
		btnNewButton.setBounds(10, 11, 120, 30); // Position and size (top-left)
		// Action listener - closes this window when clicked
		btnNewButton.addActionListener(e -> this.dispose());
		contentPane.add(btnNewButton);

		// FULL DETAILS DISPLAY
		// Shows complete competitor information using getFullDetails() method
		// Converts newlines to HTML breaks for proper multi-line display
		// CHANGED: Removed "JLabel" keyword to use instance variable
		fullDetails = new JLabel("<html>" + user.getFullDetails().replaceAll("\n", "<br>") + "</html>");
		fullDetails.setForeground(new Color(0, 255, 255)); // Cyan text
		fullDetails.setFont(new Font("Tahoma", Font.PLAIN, 25)); // Medium font
		fullDetails.setBounds(10, 178, 1200, 229); // Position and size
		contentPane.add(fullDetails);

		// SHORT DETAILS DISPLAY
		// Shows brief competitor information using getShortDetails() method
		// CHANGED: Removed "JLabel" keyword to use instance variable
		shortDetails = new JLabel(user.getShortDetails());
		shortDetails.setForeground(new Color(0, 255, 255)); // Cyan text
		shortDetails.setFont(new Font("Tahoma", Font.PLAIN, 25)); // Medium font
		shortDetails.setBounds(10, 505, 1200, 40); // Position and size
		contentPane.add(shortDetails);

		// ---------- STATISTICS ----------
		// Load all competitors from database for statistical calculations
		// CHANGED: Removed "CompetitorList" keyword to use instance variable
		list = new CompetitorList();
		list.selectCompetitor(); // Loads all competitors from database

		// TOTAL COMPETITORS LABEL
		// Displays the total number of competitors in the database
		JLabel totalLabel = new JLabel("Total Competitors: " + list.getTotalCompetitors());
		totalLabel.setForeground(new Color(0, 255, 255)); // Cyan text
		totalLabel.setFont(new Font("Tahoma", Font.PLAIN, 25)); // Medium font
		totalLabel.setBounds(0, 681, 500, 40); // Position and size
		contentPane.add(totalLabel);

		// SCORE FREQUENCY CALCULATION
		// Get frequency array showing how many times each score (1-5) appears
		int[] freq = list.getScoreFrequency();
		
		// Build HTML string to display frequency for each score
		StringBuilder freqText = new StringBuilder("<html>Score Frequency:<br>");
		for (int i = 1; i <= 5; i++) {
			// Append each score and its frequency count
			freqText.append("Score ").append(i).append(": ").append(freq[i]).append("<br>");
		}
		freqText.append("</html>");

		// SCORE FREQUENCY DISPLAY
		// Shows how many times each score appears across all competitors
		JLabel freqLabel = new JLabel(freqText.toString());
		freqLabel.setForeground(new Color(0, 255, 255)); // Cyan text
		freqLabel.setFont(new Font("Tahoma", Font.PLAIN, 25)); // Medium font
		freqLabel.setBounds(10, 737, 500, 200); // Position and size
		contentPane.add(freqLabel);
		
		id = new JTextField();
		id.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		id.setForeground(new Color(0, 0, 0)); // Black text
		id.setBackground(new Color(0, 255, 255)); // Cyan background
		id.setBounds(1162, 11, 291, 71); // Position and size (top-right)
		contentPane.add(id);
		id.setColumns(10); // Set column width
		
		// SUBMIT BUTTON
		// Button in top-right (functionality not implemented in provided code)
		JButton btnNewButton_1 = new JButton("SUBMIT");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String idText = id.getText().trim();
		        
		        // Validate input - check if field is empty
		        if (idText.isEmpty()) {
		            JOptionPane.showMessageDialog(
		                Details.this, 
		                "Please enter a Competitor ID!", 
		                "Input Required", 
		                JOptionPane.WARNING_MESSAGE
		            );
		            return;
		        }
		        
		        try {
		            // Parse the ID string to integer
		            int searchID = Integer.parseInt(idText);
		            
		            // Search for the competitor using CompetitorList method
		            Competitor found = list.findCompetitorByID(searchID);
		            
		            if (found != null) {
		                // Competitor found - update the display labels
		                
		                // Update Full Details
		                fullDetails.setText(
		                    "<html>" + found.getFullDetails().replaceAll("\n", "<br>") + "</html>"
		                );
		                
		                // Update Short Details
		                shortDetails.setText(found.getShortDetails());
		                
		                // Show success message
		                JOptionPane.showMessageDialog(
		                    Details.this, 
		                    "Competitor Found!\n\nID: " + searchID + 
		                    "\nName: " + found.getName().getFullName() + 
		                    "\nLevel: " + found.getLevel() + 
		                    "\nCountry: " + found.getCountry(), 
		                    "Success", 
		                    JOptionPane.INFORMATION_MESSAGE
		                );
		                
		            } else {
		                // Competitor not found
		                JOptionPane.showMessageDialog(
		                    Details.this, 
		                    "No competitor found with ID: " + searchID + 
		                    "\n\nPlease check the ID and try again.", 
		                    "Not Found", 
		                    JOptionPane.ERROR_MESSAGE
		                );
		            }
		            
		        } catch (NumberFormatException ex) {
		            // Invalid input - not a number
		            JOptionPane.showMessageDialog(
		                Details.this, 
		                "Invalid ID!\n\nPlease enter a valid numeric ID.", 
		                "Invalid Input", 
		                JOptionPane.ERROR_MESSAGE
		            );
		        }
		    }
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 30)); // Medium font
		btnNewButton_1.setBackground(new Color(0, 255, 255)); // Cyan background
		btnNewButton_1.setForeground(new Color(0, 0, 0)); // Black text
		btnNewButton_1.setBounds(1218, 137, 163, 30); // Position and size (top-right)
		contentPane.add(btnNewButton_1);
		
		// TEXT FIELD
		// Input field in top-right corner (purpose unclear - no action listener)

	}
}