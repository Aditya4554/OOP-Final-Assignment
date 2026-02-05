package Assignment;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.util.ArrayList;

/**
 * login class - Login/Registration GUI window for the quiz application
 * Allows users to enter their information and either login (if existing) or register (if new)
 */
public class login extends JFrame {

	private static final long serialVersionUID = 1L;
	
	// Main content panel that holds all GUI components
	private JPanel contentPane;
	
	// Text field for entering full name (First Last)
	private JTextField textField; // Name
	
	// Text field for entering country
	private JTextField textField_1; // Country
	
	// Dropdown menu for selecting skill level
	private JComboBox<String> comboBox; // Level

	/**
	 * Main method - Entry point to launch the login window
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				// Create and display the login window
				login frame = new login();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	/**
	 * Constructor - Initializes the login GUI window
	 */
	public login() {
		// Set window to close application when X button is clicked
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Set window position (x=100, y=100) and size (width=1252, height=1132)
		setBounds(100, 100, 1252, 1132);
		
		// Initialize main content panel with black background
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0)); // Black background
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); // 5px padding on all sides
		setContentPane(contentPane);
		contentPane.setLayout(null); // Use absolute positioning

		// ---------- NAME ----------
		// Text field for entering user's full name
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 40));
		textField.setBounds(354, 317, 401, 86); // Position and size
		contentPane.add(textField);
		textField.setColumns(10); // Set column width

		// Label for name input field
		JLabel lblNewLabel = new JLabel("NAME");
		lblNewLabel.setForeground(new Color(0, 255, 255)); // Cyan text
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		lblNewLabel.setBounds(475, 194, 142, 112); // Position and size
		contentPane.add(lblNewLabel);

		// ---------- COUNTRY ----------
		// Text field for entering user's country
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 40));
		textField_1.setBounds(354, 504, 401, 86); // Position and size
		contentPane.add(textField_1);
		textField_1.setColumns(10); // Set column width

		// Label for country input field
		JLabel lblNewLabel_1 = new JLabel("COUNTRY");
		lblNewLabel_1.setForeground(new Color(0, 255, 255)); // Cyan text
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		lblNewLabel_1.setBounds(451, 414, 378, 79); // Position and size
		contentPane.add(lblNewLabel_1);

		// ---------- LEVEL ----------
		// Label for skill level dropdown
		JLabel lblNewLabel_2 = new JLabel("LEVEL");
		lblNewLabel_2.setForeground(new Color(0, 255, 255)); // Cyan text
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		lblNewLabel_2.setBounds(495, 601, 401, 72); // Position and size
		contentPane.add(lblNewLabel_2);

		// Dropdown menu (ComboBox) for selecting skill level
		comboBox = new JComboBox<>();
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 40));
		comboBox.setBounds(354, 684, 401, 67); // Position and size
		comboBox.addItem("Beginner"); // Option 1
		comboBox.addItem("Intermediate"); // Option 2
		comboBox.addItem("Advanced"); // Option 3
		contentPane.add(comboBox);

		// ---------- LOG IN BUTTON ----------
		// Button to submit login/registration information
		JButton btnNewButton = new JButton("LOG IN");
		btnNewButton.setForeground(new Color(0, 0, 0)); // Black text
		btnNewButton.setBackground(new Color(0, 255, 255)); // Cyan background
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 40)); // Large font
		btnNewButton.setBounds(430, 858, 234, 86); // Position and size
		contentPane.add(btnNewButton);

		// ---------- TITLE ----------
		// Application title at the top of the window
		JLabel lblNewLabel_3 = new JLabel("QUIZ APP");
		lblNewLabel_3.setForeground(new Color(255, 255, 255)); // White text
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 70)); // Large bold font
		lblNewLabel_3.setBounds(10, 40, 1218, 91); // Position and size
		contentPane.add(lblNewLabel_3);

		// ---------- LOG IN ACTION ----------
		// Action listener for the LOG IN button - handles login/registration logic
		btnNewButton.addActionListener(e -> {
			// Get input values from text fields and dropdown
			String fullName = textField.getText().trim(); // Remove leading/trailing spaces
			String country = textField_1.getText().trim(); // Remove leading/trailing spaces
			String level = comboBox.getSelectedItem().toString(); // Get selected level

			// Validate that all fields are filled
			if (fullName.isEmpty() || country.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Please fill all fields!");
				return; // Stop execution if validation fails
			}

			// Split full name into first and last name
			String[] names = fullName.split(" "); // Split by space
			
			// Validate that both first and last names are provided
			if (names.length < 2) {
				JOptionPane.showMessageDialog(this, "Please enter full name (First Last)!");
				return; // Stop execution if validation fails
			}

			// Create Name object from first and last name
			Name name = new Name(names[0], names[1]);
			
			// Create database manager to interact with database
			DBManager db = new DBManager();

			// ---------- CHECK IF COMPETITOR EXISTS ----------
			// Search for existing competitor with same name and country
			Competitor existing = null; // Initialize as null (not found)
			ArrayList<Competitor> all = db.selectAllCompetitors(); // Get all competitors from database
			
			// Loop through all competitors to find a match
			for (Competitor c : all) {
				// Check if name AND country match (case-insensitive)
				if (c.getName().getFullName().equalsIgnoreCase(fullName)
						&& c.getCountry().equalsIgnoreCase(country)) {
					existing = c; // Match found
					break; // Stop searching
				}
			}

			// Determine if this is an existing user or new user
			Competitor current;
			if (existing != null) {
				// User already exists in database - login with existing account
				current = existing; // Load existing competitor data
			} else {
				// New user - create new competitor account
				// Generate random ID between 0-9999
				int id = (int) (Math.random() * 10000);
				
				// Create new Competitor object with initial scores of 0
				current = new Competitor(id, name, level, country, new int[] { 0, 0, 0, 0, 0 });
				
				// Insert new competitor into database
				db.insertCompetitor(current);
			}

			// ---------- OPEN DASHBOARD ----------
			// Create and display the dashboard with the current user
			Dashboard dash = new Dashboard(current);
			dash.setVisible(true); // Show dashboard window
			this.dispose(); // Close login window
		});
	}
}