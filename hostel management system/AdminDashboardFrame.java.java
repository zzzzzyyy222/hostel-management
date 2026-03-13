import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminDashboardFrame extends JFrame {
    public AdminDashboardFrame() {
        setTitle("Admin Main Menu");
        setSize(500, 400); // Adjusted size for better layout
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame

        // Main panel with padding and Grid layout
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Spacing between buttons
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add a header label
        JLabel headerLabel = new JLabel("Admin Dashboard", JLabel.CENTER);
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 24)); // Bigger font for the header
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(headerLabel, gbc);

        // Manage Resident Details Button
        JButton manageResidentDetailsButton = new JButton("Manage Resident Details");
        manageResidentDetailsButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(manageResidentDetailsButton, gbc);

        // Allocate Room Button
        JButton RoomAllocationButton = new JButton("Room Allocation");
        RoomAllocationButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 2;
        mainPanel.add(RoomAllocationButton, gbc);

        // Manage Maintenance Request Button
        JButton manageMaintenanceRequestButton = new JButton("Manage Maintenance Requests");
        manageMaintenanceRequestButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 3;
        mainPanel.add(manageMaintenanceRequestButton, gbc);

        // Manage Notice Board Button (Restored button)
        JButton manageNoticeBoardButton = new JButton("Manage Notice Board");
        manageNoticeBoardButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 4;
        mainPanel.add(manageNoticeBoardButton, gbc);

        // Logout Button
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(255, 69, 0)); // Red logout button
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        mainPanel.add(logoutButton, gbc);

        // Add action listeners
        manageResidentDetailsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ManageResidentDetailsFrame().setVisible(true);
            }
        });

        RoomAllocationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RoomAllocationFrame().setVisible(true);
            }
        });

        manageMaintenanceRequestButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ManageMaintenanceRequestFrame("Pending").setVisible(true);
            }
        });

        // Action listener for "Manage Notice Board" button (Restored functionality)
        manageNoticeBoardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ManageNoticeBoardFrame().setVisible(true);
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginFrame().setVisible(true); // Go back to login screen
            }
        });

        // Add the main panel to the frame
        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AdminDashboardFrame().setVisible(true);
            }
        });
    }
}
