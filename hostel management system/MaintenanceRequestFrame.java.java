import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class MaintenanceRequestFrame extends JFrame {
    private JTextField descriptionField;
    private JTextField locationField;
    private JComboBox<String> urgencyComboBox;

    public MaintenanceRequestFrame() {
        setTitle("Submit Maintenance Request");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Main panel with custom background color
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5, 2)); // Layout for input fields and buttons
        mainPanel.setBackground(new Color(245, 245, 245)); // Light gray background
        add(mainPanel);

        // Fonts
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font textFont = new Font("Arial", Font.PLAIN, 14);

        // Description input
        JLabel descriptionLabel = new JLabel("Description:");
        descriptionLabel.setFont(labelFont);
        descriptionField = new JTextField();
        descriptionField.setFont(textFont);
        descriptionField.setBackground(new Color(255, 255, 255)); // White background
        mainPanel.add(descriptionLabel);
        mainPanel.add(descriptionField);

        // Location input
        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setFont(labelFont);
        locationField = new JTextField();
        locationField.setFont(textFont);
        locationField.setBackground(new Color(255, 255, 255)); // White background
        mainPanel.add(locationLabel);
        mainPanel.add(locationField);

        // Urgency level input
        JLabel urgencyLabel = new JLabel("Urgency:");
        urgencyLabel.setFont(labelFont);
        String[] urgencyLevels = {"Low", "Medium", "High"};
        urgencyComboBox = new JComboBox<>(urgencyLevels);
        urgencyComboBox.setFont(textFont);
        urgencyComboBox.setBackground(new Color(255, 255, 255)); // White background
        mainPanel.add(urgencyLabel);
        mainPanel.add(urgencyComboBox);

        // Submit button
        JButton submitButton = createStyledButton("Submit", new Color(70, 130, 180)); // Blue
        mainPanel.add(submitButton);

        // Back button
        JButton backButton = createStyledButton("Back", new Color(255, 99, 71)); // Tomato Red
        mainPanel.add(backButton);

        // Action listener for the submit button
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitRequest(); // Submit request when button is clicked
            }
        });

        // Action listener for the back button
        backButton.addActionListener(e -> dispose());
    }

    // Method to create styled buttons with color
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(backgroundColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        return button;
    }

    // Method to submit the maintenance request
    private void submitRequest() {
        String description = descriptionField.getText().trim();
        String location = locationField.getText().trim();
        String urgency = (String) urgencyComboBox.getSelectedItem();

        // Validation: check if all fields are filled
        if (description.isEmpty() || location.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all the fields.");
            return;
        }

        // Show confirmation dialog
        int confirmation = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to submit this maintenance request?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        // If the user selects "No", cancel the submission
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        // SQL query to insert the maintenance request
        String query = "INSERT INTO MaintenanceRequests (description, location, urgency, status) VALUES (?, ?, ?, 'Pending')";
        Object[] params = {description, location, urgency};

        try {
            // Execute the query using DatabaseHelper
            int result = DatabaseHelper.executeUpdate(query, params);

            if (result > 0) {
                // Success message
                JOptionPane.showMessageDialog(null, "Maintenance request submitted successfully!");
                clearFields(); // Clear fields after submission
            } else {
                // Failure message
                JOptionPane.showMessageDialog(null, "Failed to submit the maintenance request.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();  // Print full stack trace for debugging
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    // Method to clear input fields after successful submission
    private void clearFields() {
        descriptionField.setText("");
        locationField.setText("");
        urgencyComboBox.setSelectedIndex(0); // Reset to first item
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MaintenanceRequestFrame().setVisible(true));
    }
}
