import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class NoticeBoardFrame extends JFrame {
    private JTextArea noticeTextArea;

    public NoticeBoardFrame() {
        setTitle("Notice Board");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Font styles
        Font titleFont = new Font("Arial", Font.BOLD, 18);
        Font textFont = new Font("Courier New", Font.PLAIN, 14);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        // Gradient panel for background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(173, 216, 230); // Light blue
                Color color2 = new Color(240, 128, 128); // Light coral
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
        noticeTextArea.setEditable(false); // User cannot edit the notice text
        noticeTextArea.setFont(textFont);
        noticeTextArea.setBackground(Color.WHITE);
        noticeTextArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        JScrollPane scrollPane = new JScrollPane(noticeTextArea);

        // Back button
        JButton backButton = new JButton("Back");
        customizeButton(backButton, buttonFont, Color.WHITE, new Color(255, 99, 71)); // Tomato red color

        // Add components to the main panel
        mainPanel.add(noticeLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(backButton, BorderLayout.SOUTH);

        // Action listener for Back button
        backButton.addActionListener(e -> dispose());

        // Load notices from the database
        loadNotices();
    }

    private void customizeButton(JButton button, Font font, Color textColor, Color bgColor) {
        button.setFont(font);
        button.setForeground(textColor);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
    }

    // Method to load notices into the text area
    private void loadNotices() {
        String query = "SELECT notice_text, date_posted FROM Notices ORDER BY date_posted DESC";

        try {
            ResultSet rs = DatabaseHelper.executeQuery(query, null); // No parameters required, so passing null
            if (rs != null) {
                while (rs.next()) {
                    String noticeText = rs.getString("notice_text");
                    String datePosted = rs.getString("date_posted");
                    noticeTextArea.append(datePosted + ": " + noticeText + "\n");
                }
            } else {
                noticeTextArea.setText("No notices available.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading notices: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NoticeBoardFrame().setVisible(true));
    }
}
