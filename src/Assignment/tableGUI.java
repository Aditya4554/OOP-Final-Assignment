package Assignment;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.util.*;

/**
 * tableGUI class - Leaderboard GUI window that displays all competitors in a table
 * Shows competitors sorted by overall score in descending order (highest to lowest)
 */
public class tableGUI extends JFrame {
	
	private static final long serialVersionUID = 1L;
	
	// Main content panel that holds all GUI components
	private JPanel contentPane;
	
	// Table component to display competitor data in rows and columns
	private JTable table;

	/**
	 * Main method - Entry point to launch the leaderboard window
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				// Create and display the leaderboard window
				tableGUI frame = new tableGUI();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	/**
	 * Constructor - Initializes the leaderboard GUI window
	 * Loads all competitors from database and displays them in a sorted table
	 */
	public tableGUI() {
		// Set window to close application when X button is clicked
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Set window position (x=100, y=100) and size (width=1164, height=777)
		setBounds(100, 100, 1164, 777);
		
		// Initialize main content panel
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); // 5px padding on all sides
		setContentPane(contentPane);
		contentPane.setLayout(null); // Use absolute positioning

		// SCROLL PANE
		// Container that allows scrolling if table content exceeds visible area
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(93, 82, 972, 546); // Position and size
		contentPane.add(scrollPane);

		// LOAD COMPETITORS FROM DATABASE
		// Create CompetitorList and load all competitors from database
		CompetitorList list = new CompetitorList();
		list.selectCompetitor(); // Loads all competitors from database into the list

		// SORT COMPETITORS BY OVERALL SCORE
		// Get all competitors and sort them in descending order (highest score first)
		ArrayList<Competitor> sorted = list.getAllCompetitors();
		// Lambda expression to compare: b.score - a.score gives descending order
		sorted.sort((a, b) -> Double.compare(b.getOverallScore(), a.getOverallScore()));

		// DEFINE TABLE COLUMNS
		// Array of column headers for the table
		String[] column = { "ID", "Name", "Level", "Country", "Scores", "Overall Score" };
		
		// CREATE TABLE MODEL
		// DefaultTableModel manages the data for the JTable
		// Parameters: column headers, initial row count (0 = empty)
		DefaultTableModel tableModel = new DefaultTableModel(column, 0);

		// POPULATE TABLE WITH COMPETITOR DATA
		// Loop through sorted competitors and add each as a row in the table
		for (Competitor c : sorted) {
			// Add row with competitor data in the order matching column headers
			tableModel.addRow(new Object[] { 
				c.getCompetitorID(),                    // Column 1: ID
				c.getName().getFullName(),               // Column 2: Name
				c.getLevel(),                            // Column 3: Level
				c.getCountry(),                          // Column 4: Country
				Arrays.toString(c.getScoreArray()),      // Column 5: Scores as array string [1,2,3,4,5]
				c.getOverallScore()                      // Column 6: Overall Score (average)
			});
		}

		// CREATE AND CONFIGURE TABLE
		// Initialize JTable and set its data model
		table = new JTable();
		table.setModel(tableModel); // Attach the populated table model
		
		// Add table to scroll pane so it can be scrolled if needed
		scrollPane.setViewportView(table);
	}
}