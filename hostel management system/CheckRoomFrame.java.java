import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class CheckRoomFrame extends JFrame {
    private JTextField residentIdField;
    private JLabel roomInfoLabel;

    public CheckRoomFrame() {
        setTitle("Check Allocated Room");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        // Main panel with styled background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 248, 255)); // Light blue background
        add(mainPanel);

        // Fonts for labels and inputs
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font inputFont = new Font("Arial", Font.PLAIN, 14);

        // GridBagLayout constraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Resident ID Label and Input
        JLabel residentIdLabel = new JLabel("Enter Resident ID:");
        residentIdLabel.setFont(labelFont);
        residentIdField = new JTextField(15);
        residentIdField.setFont(inputFont);
        addNumericInputLimit(residentIdField, 25);

        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(residentIdLabel, gbc);

        gbc.gridx = 1;
        mainPanel.add(residentIdField, gbc);

        // Check Room Button
        JButton checkRoomButton = createCustomButton("Check Room", new Font("Arial", Font.BOLD, 12), new Color(70, 130, 180)); // Blue
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(checkRoomButton, gbc);

        // Room Info Label
        roomInfoLabel = new JLabel("Your room information will appear here.", JLabel.CENTER);
        roomInfoLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        roomInfoLabel.setForeground(new Color(105, 105, 105)); // Dim gray
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        mainPanel.add(roomInfoLabel, gbc);

        // Back Button
        JButton backButton = createCustomButton("Back", new Font("Arial", Font.BOLD, 12), new Color(255, 69, 0)); // Red
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        mainPanel.add(backButton, gbc);

        // Button action listeners
        checkRoomButton.addActionListener(e -> checkAllocatedRoom());
        backButton.addActionListener(e -> goBack());
    }

    // Function to create a custom styled button
    private JButton createCustomButton(String text, Font font, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        return button;
    }

    // Function to limit input to numeric values and set a max length
    private void addNumericInputLimit(JTextField textField, int maxLength) {
        textField.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offset, String str, javax.swing.text.AttributeSet attr) throws javax.swing.text.BadLocationException {
                if (str == null) return;

                // Check if the string is numeric
                if (!str.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Only numeric values are allowed.");
                    Toolkit.getDefaultToolkit().beep();
                    return;
                }

                // Check if input exceeds the maximum length
                if ((getLength() + str.length()) > maxLength) {
                    JOptionPane.showMessageDialog(null, "Resident ID cannot exceed " + maxLength + " characters.");
                    Toolkit.getDefaultToolkit().beep();
                    return;
                }

                // Allow valid input
                super.insertString(offset, str, attr);
            }
        });
    }

    // Function to check room allocation
    private void checkAllocatedRoom() {
        String residentId = residentIdField.getText().trim();

        if (residentId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your Resident ID.");
            return;
        }

        // Database query to fetch allocated room
        String query = "SELECT room_number FROM ResidentDetails WHERE resident_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, residentId); // Set the resident ID in the query

            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                String roomNumber = rs.getString("room_number");
                roomInfoLabel.setText("Your allocated room is: " + roomNumber);
                roomInfoLabel.setForeground(new Color(34, 139, 34)); // Forest green
            } else {
                roomInfoLabel.setText("No room found for Resident ID: " + residentId);
                roomInfoLabel.setForeground(Color.RED); // Red for no result
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error checking room: " + ex.getMessage());
        }
    }

    // Function to handle "Back" button click
    private void goBack() {
        dispose();  // Close the current frame
        new AdminDashboardFrame().setVisible(true);  // Open the Admin Dashboard (or any other frame you want to return to)
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CheckRoomFrame().setVisible(true));
    }
}
