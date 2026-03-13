import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class RoomAllocationFrame extends JFrame {
    private JTextField residentIdField;
    private JTextField roomDetailsField;
    private JTextArea resultArea;

    public RoomAllocationFrame() {
        setTitle("Room Allocation System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame

        // Main panel with custom styling
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 245, 245)); // Light gray background
        add(mainPanel);

        // Fonts and styling
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font textFont = new Font("Arial", Font.PLAIN, 14);
        Font resultFont = new Font("Courier New", Font.PLAIN, 12);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding between components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Resident ID input
        JLabel residentIdLabel = new JLabel("Enter Resident ID (Student ID):");
        residentIdLabel.setFont(labelFont);
        residentIdField = new JTextField(20);
        residentIdField.setFont(textFont);
        residentIdField.setBackground(new Color(255, 255, 255)); // White background
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        mainPanel.add(residentIdLabel, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        mainPanel.add(residentIdField, gbc);

        // Room Details input
        JLabel roomDetailsLabel = new JLabel("Enter Room Details:");
        roomDetailsLabel.setFont(labelFont);
        roomDetailsField = new JTextField(20);
        roomDetailsField.setFont(textFont);
        roomDetailsField.setBackground(new Color(255, 255, 255)); // White background
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        mainPanel.add(roomDetailsLabel, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        mainPanel.add(roomDetailsField, gbc);

        // Result display area
        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setFont(labelFont);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        mainPanel.add(resultLabel, gbc);

        resultArea = new JTextArea(5, 30);
        resultArea.setFont(resultFont);
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setBackground(new Color(240, 240, 240)); // Light gray background
        JScrollPane scrollPane = new JScrollPane(resultArea);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(scrollPane, gbc);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton submitButton = createStyledButton("Submit", new Color(70, 130, 180)); // Blue
        JButton backButton = createStyledButton("Back", new Color(255, 99, 71)); // Tomato Red
        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(buttonPanel, gbc);

        // Action listener for submit button
        submitButton.addActionListener(e -> {
            String residentId = residentIdField.getText().trim();
            String roomDetails = roomDetailsField.getText().trim();

            if (residentId.isEmpty() || roomDetails.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String message = allocateRoom(residentId, roomDetails);
            resultArea.setText(message);
        });

        // Action listener for back button
        backButton.addActionListener(e -> dispose());
    }

    // Function to create styled buttons
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(backgroundColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        return button;
    }

    // Function to allocate a room to a resident
    private String allocateRoom(String residentId, String roomDetails) {
        String searchQuery = "SELECT room_number FROM ResidentDetails WHERE resident_id = ? AND room_number IS NOT NULL";
        String updateQuery = "UPDATE ResidentDetails SET room_number = ? WHERE resident_id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement searchStatement = connection.prepareStatement(searchQuery);
            PreparedStatement updateStatement = connection.prepareStatement(updateQuery)
        ) {
            searchStatement.setString(1, residentId);

            try (ResultSet rs = searchStatement.executeQuery()) {
                if (rs.next()) {
                    return "Error: Room already allocated to this resident ID.";
                }
            }

            updateStatement.setString(1, roomDetails);
            updateStatement.setString(2, residentId);

            int result = updateStatement.executeUpdate();
            if (result > 0) {
                return "Room successfully allocated!\nResident ID: " + residentId + "\nRoom Details: " + roomDetails;
            } else {
                return "Error: Resident ID not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Database Error: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RoomAllocationFrame().setVisible(true));
    }
}
