import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, logoutButton;

    public LoginFrame() {
        setTitle("Hostel Management Login");
        setSize(500, 350); // Adjusted size for a modern look
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame

        // Set background color
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 248, 255)); // Soft light blue background
        mainPanel.setLayout(new BorderLayout(10, 10)); // Spacing between components

        // Create big sign
        JLabel bigSign = new JLabel("Welcome to Hostel Management System");
        bigSign.setFont(new Font("SansSerif", Font.BOLD, 26)); // Bigger and modern font
        bigSign.setHorizontalAlignment(SwingConstants.CENTER); // Center the text
        bigSign.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0)); // Add padding

        // Create a panel for the login form
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(173, 216, 230), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20))); // Border and padding
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Padding between fields

        // Create username and password fields
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        usernameField = new JTextField(15);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        passwordField = new JPasswordField(15);

        // Create the login button and style it
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(100, 149, 237)); // Cornflower blue
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Create the logout button and style it
        logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(255, 69, 0)); // Red
        logoutButton.setForeground(Color.WHITE); // White font color for visibility
        logoutButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        logoutButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        logoutButton.setEnabled(false); // Initially disable the logout button

        // Action Listener for login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Admin credentials
                if (username.equals("admin") && password.equals("pass12")) {
                    JOptionPane.showMessageDialog(null, "Admin Login successful!");
                    dispose(); // Close login window
                    new AdminDashboardFrame().setVisible(true); // Open Admin Dashboard
                    logoutButton.setEnabled(true); // Enable logout button
                    loginButton.setEnabled(false); // Disable login button
                }
                // User credentials
                else if (username.equals("user1") && password.equals("123456")) {
                    JOptionPane.showMessageDialog(null, "User Login successful!");
                    dispose(); // Close login window
                    new UserDashboardFrame().setVisible(true); // Open User Dashboard
                    logoutButton.setEnabled(true); // Enable logout button
                    loginButton.setEnabled(false); // Disable login button
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials");
                }
            }
        });

        // Action Listener for logout button
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(null, "Are you sure you want to log out?", 
                                                           "Logout", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    // Close current frame and open login frame again
                    dispose();
                    new LoginFrame().setVisible(true);
                }
            }
        });

        // Add components to the form panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(usernameLabel, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(passwordField, gbc);

        // Add the login button on the left side
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(loginButton, gbc);

        // Add the logout button on the right side
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(logoutButton, gbc);

        // Add components to the main panel
        mainPanel.add(bigSign, BorderLayout.NORTH); // Add the big sign at the top
        mainPanel.add(formPanel, BorderLayout.CENTER); // Add the form panel in the center

        add(mainPanel); // Add the main panel to the frame
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }
}
