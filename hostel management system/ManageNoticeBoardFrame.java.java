import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class ManageNoticeBoardFrame extends JFrame {
    private JTextArea noticeTextArea;

    public ManageNoticeBoardFrame() {
        setTitle("Manage Notice Board");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Font styles
        Font titleFont = new Font("Arial", Font.BOLD, 18);
        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);
        Font textFont = new Font("Courier New", Font.PLAIN, 14);

        // Gradient panel for background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(135, 206, 250); // Light blue
                Color color2 = new Color(255, 182, 193); // Light pink
                GradientPaint gradientPaint = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gradientPaint);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel);

        // Notice Board Display
        JLabel noticeLabel = new JLabel("Latest Notices & Updates:");
        noticeLabel.setFont(titleFont);
        noticeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        noticeLabel.setForeground(Color.DARK_GRAY);

        noticeTextArea = new JTextArea(10, 30);
        noticeTextArea.setEditable(false);
        noticeTextArea.setFont(textFont);
        noticeTextArea.setBackground(Color.WHITE);
        noticeTextArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        JScrollPane scrollPane = new JScrollPane(noticeTextArea);

        // Add Notice Section
        JLabel addNoticeLabel = new JLabel("Enter New Notice:");
        addNoticeLabel.setFont(labelFont);
        addNoticeLabel.setForeground(Color.DARK_GRAY);

        JTextField newNoticeField = new JTextField(20);
        newNoticeField.setFont(textFont);

        // Buttons
        JButton addNoticeButton = new JButton("Add Notice");
        JButton backButton = new JButton("Back");

        // Button customization
        customizeButton(addNoticeButton, buttonFont, Color.WHITE, new Color(60, 179, 113)); // Green
        customizeButton(backButton, buttonFont, Color.WHITE, new Color(220, 20, 60)); // Red

        // Panel for notice input and buttons
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setOpaque(false); // Make the panel transparent
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(addNoticeLabel, gbc);

        gbc.gridx = 1;
        inputPanel.add(newNoticeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(addNoticeButton, gbc);

        gbc.gridx = 1;
        inputPanel.add(backButton, gbc);

        // Add components to main panel
        mainPanel.add(noticeLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.SOUTH);

        // Load existing notices from the database
        loadNotices();

        // Action listeners
        addNoticeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String noticeText = newNoticeField.getText();
                if (noticeText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a notice.");
                } else if (!isValidNotice(noticeText)) {  // New validation check
                    JOptionPane.showMessageDialog(null, "Invalid notice details.");
                } else {
                    int confirmation = JOptionPane.showConfirmDialog(null, 
                        "Are you sure you want to add this notice?", "Confirm Add Notice", JOptionPane.YES_NO_OPTION);
                    if (confirmation == JOptionPane.YES_OPTION) {
                        addNoticeToDatabase(noticeText);
                        newNoticeField.setText("");
                        noticeTextArea.append("New Notice: " + noticeText + "\n");
                    }
                }
            }
        });

        backButton.addActionListener(e -> dispose()); // Back returns to the previous screen
    }

    private void customizeButton(JButton button, Font font, Color textColor, Color bgColor) {
        button.setFont(font);
        button.setForeground(textColor);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
    }

    // Method to load notices from the database
    private void loadNotices() {
        String query = "SELECT notice_text, date_posted FROM Notices ORDER BY date_posted DESC";

        try {
            ResultSet rs = DatabaseHelper.executeQuery(query, null);
            if (rs != null) {
                while (rs.next()) {
                    String noticeText = rs.getString("notice_text");
                    String datePosted = rs.getString("date_posted");
                    noticeTextArea.append(datePosted + ": " + noticeText + "\n");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading notices: " + ex.getMessage());
        }
    }

    // Method to add notice to the database
    private void addNoticeToDatabase(String noticeText) {
        String query = "INSERT INTO Notices (notice_text, date_posted) VALUES (?, GETDATE())";
        Object[] params = {noticeText};

        try {
            int result = DatabaseHelper.executeUpdate(query, params);
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Notice added successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to add notice.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error adding notice: " + ex.getMessage());
        }
    }

    // Validate the notice details (add more rules as necessary)
    private boolean isValidNotice(String noticeText) {
        // For example, ensure the notice is not too short
        return noticeText.length() >= 10; 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageNoticeBoardFrame().setVisible(true));
    }
}
