import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class ManageResidentDetailsFrame extends JFrame {
    private JTextField residentIdField;
    private JTextField residentNameField;
    private JTextArea resultArea;

    public ManageResidentDetailsFrame() {
        setTitle("Manage Resident Details");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        // Main panel with styled background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 248, 255)); // Alice blue
        add(mainPanel);

        // Font styles
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font inputFont = new Font("Arial", Font.PLAIN, 14);
        Font buttonFont = new Font("Arial", Font.BOLD, 12);
        Font resultFont = new Font("Courier New", Font.PLAIN, 14);

        // GridBagLayout constraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Resident ID input
        JLabel residentIdLabel = new JLabel("Resident ID:");
        residentIdLabel.setFont(labelFont);
        residentIdField = new JTextField();
        residentIdField.setFont(inputFont);
        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(residentIdLabel, gbc);
        gbc.gridx = 1;
        mainPanel.add(residentIdField, gbc);

        // Resident Name input
        JLabel residentNameLabel = new JLabel("Resident Name:");
        residentNameLabel.setFont(labelFont);
        residentNameField = new JTextField();
        residentNameField.setFont(inputFont);
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(residentNameLabel, gbc);
        gbc.gridx = 1;
        mainPanel.add(residentNameField, gbc);

        // Result area
        resultArea = new JTextArea(8, 30);
        resultArea.setEditable(false);
        resultArea.setFont(resultFont);
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(scrollPane, gbc);

        // Buttons for CRUD operations
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 248, 255)); // Matches main panel
        JButton addButton = createCustomButton("Add Resident", buttonFont, new Color(60, 179, 113)); // Green
        JButton searchButton = createCustomButton("Search Resident", buttonFont, new Color(70, 130, 180)); // Blue
        JButton updateButton = createCustomButton("Update Resident", buttonFont, new Color(255, 165, 0)); // Orange
        JButton deleteButton = createCustomButton("Delete Resident", buttonFont, new Color(220, 20, 60)); // Red
        JButton backButton = createCustomButton("Back", buttonFont, new Color(169, 169, 169)); // Gray

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);

        // Button actions
        addButton.addActionListener(e -> handleAddResident());
        searchButton.addActionListener(e -> handleSearchResident());
        updateButton.addActionListener(e -> handleUpdateResident());
        deleteButton.addActionListener(e -> handleDeleteResident());
        backButton.addActionListener(e -> dispose());
    }

    // Method to create customized buttons
    private JButton createCustomButton(String text, Font font, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        return button;
    }

    // Add Resident functionality
    private void handleAddResident() {
        String residentId = residentIdField.getText().trim();
        String residentName = residentNameField.getText().trim();

        if (!isValidInput(residentId, residentName)) return;

        String query = "INSERT INTO ResidentDetails (resident_id, resident_name) VALUES (?, ?)";
        Object[] params = {residentId, residentName};

        try {
            int result = DatabaseHelper.executeUpdate(query, params);
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Resident added successfully.");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(null, "Failed to add resident.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error. Invalid ID or name. " );
        }
    }

    // Search Resident functionality
    private void handleSearchResident() {
        String residentId = residentIdField.getText().trim();

        if (residentId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter the Resident ID to search.");
            return;
        }

        String query = "SELECT * FROM ResidentDetails WHERE resident_id = ?";
        Object[] params = {residentId};

        try {
            ResultSet rs = DatabaseHelper.executeQuery(query, params);
            if (rs != null && rs.next()) {
                String residentName = rs.getString("resident_name");
                resultArea.setText("Resident Found:\nID: " + residentId + "\nName: " + residentName);
            } else {
                resultArea.setText("Resident not found with ID: " + residentId);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error. Invalid ID or name.");
        }
    }

    // Update Resident functionality
    private void handleUpdateResident() {
        String residentId = residentIdField.getText().trim();
        String residentName = residentNameField.getText().trim();

        if (!isValidInput(residentId, residentName)) return;

        String query = "UPDATE ResidentDetails SET resident_name = ? WHERE resident_id = ?";
        Object[] params = {residentName, residentId};

        try {
            int result = DatabaseHelper.executeUpdate(query, params);
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Resident updated successfully.");
                resultArea.setText("Resident Updated:\nID: " + residentId + "\nName: " + residentName);
            } else {
                JOptionPane.showMessageDialog(null, "Error. Invalid name or ID.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    // Delete Resident functionality
    private void handleDeleteResident() {
        String residentId = residentIdField.getText().trim();

        if (residentId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter the Resident ID to delete.");
            return;
        }

        // Show confirmation dialog
        int confirmation = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete the resident with ID: " + residentId + "?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        // If user selects "No", cancel the deletion
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        String query = "DELETE FROM ResidentDetails WHERE resident_id = ?";
        Object[] params = {residentId};

        try {
            int result = DatabaseHelper.executeUpdate(query, params);
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Resident deleted successfully.");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(null, "Resident not found.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    // Helper method to validate input
    private boolean isValidInput(String id, String name) {
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill out all fields.");
            return false;
        }
        return true;
    }

    // Helper method to clear fields
    private void clearFields() {
        residentIdField.setText("");
        residentNameField.setText("");
        resultArea.setText("");
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ManageResidentDetailsFrame frame = new ManageResidentDetailsFrame();
            frame.setVisible(true);
        });
    }
}
