import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class UserDashboardFrame extends JFrame {
    public UserDashboardFrame() {
        setTitle("User Main Menu");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Header
        JLabel headerLabel = new JLabel("User Dashboard", JLabel.CENTER);
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(headerLabel, gbc);

        // Check Room Button
        JButton checkRoomButton = new JButton("Check Room");
        checkRoomButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(checkRoomButton, gbc);

        // Maintenance Request Button
        JButton maintenanceRequestButton = new JButton("Maintenance Request");
        maintenanceRequestButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 2;
        mainPanel.add(maintenanceRequestButton, gbc);

        // View Notices Button
        JButton NoticesButton = new JButton("Notice Board");
        NoticesButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 3;
        mainPanel.add(NoticesButton, gbc);

        // Logout Button
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(255, 69, 0)); // Red logout button
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        mainPanel.add(logoutButton, gbc);

        // Action listeners
        checkRoomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CheckRoomFrame().setVisible(true); // Open Check Room Frame
            }
        });

        maintenanceRequestButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MaintenanceRequestFrame().setVisible(true); // Open Maintenance Request Frame
            }
        });

        NoticesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new NoticeBoardFrame().setVisible(true);  // Open the notice board frame
            }
        });
        

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close the user dashboard
                new LoginFrame().setVisible(true); // Go back to login screen
            }
        });

        // Add the main panel to the frame
        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UserDashboardFrame().setVisible(true));
    }
}
