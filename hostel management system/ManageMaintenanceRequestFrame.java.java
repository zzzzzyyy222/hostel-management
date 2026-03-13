import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ManageMaintenanceRequestFrame extends JFrame {
    private JTable requestTable;
    private DefaultTableModel tableModel;

    public ManageMaintenanceRequestFrame(String requestStatus) {
        setTitle("Manage Maintenance Requests");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Set background color of the frame
        getContentPane().setBackground(new Color(240, 240, 240));  // Light gray background

        // Title Label
        JLabel titleLabel = new JLabel("Maintenance Requests", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));  // Set font style and size
        titleLabel.setForeground(new Color(60, 60, 60));  // Set font color
        add(titleLabel, BorderLayout.NORTH);

        // Table to display maintenance requests
        tableModel = new DefaultTableModel(new String[]{"Request ID", "Description", "Location", "Urgency"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table cells non-editable
            }
        };
        requestTable = new JTable(tableModel);
        requestTable.getTableHeader().setReorderingAllowed(false); // Prevent column reordering
        requestTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Allow single row selection
        requestTable.setRowSelectionAllowed(true); // Allow row selection
        requestTable.setBackground(new Color(255, 255, 255)); // White background for the table
        requestTable.setFont(new Font("Arial", Font.PLAIN, 14));  // Set table font style and size
        requestTable.setForeground(new Color(50, 50, 50));  // Set font color for the table

        JScrollPane scrollPane = new JScrollPane(requestTable);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons for managing requests
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));  // Set button panel background color
        JButton resolveButton = new JButton("Resolve Selected Request");
        resolveButton.setFont(new Font("Arial", Font.BOLD, 14));  // Set button font style and size
        resolveButton.setBackground(new Color(34, 139, 34));  // Green background for resolve button
        resolveButton.setForeground(Color.WHITE);  // White font color for button text
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));  // Set button font style and size
        backButton.setBackground(new Color(220, 20, 60));  // Red background for back button
        backButton.setForeground(Color.WHITE);  // White font color for button text

        buttonPanel.add(resolveButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load maintenance requests based on status
        loadRequests(requestStatus);

        // Action listener for resolve button
        resolveButton.addActionListener(e -> {
            int selectedRow = requestTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a request to resolve.");
            } else {
                String requestId = (String) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to resolve this request?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    resolveRequest(requestId);
                }
            }
        });

        // Action listener for back button
        backButton.addActionListener(e -> dispose());
    }

    private void loadRequests(String requestStatus) {
        String query = "SELECT * FROM MaintenanceRequests WHERE status = ?";
        Object[] params = {requestStatus};

        try {
            ResultSet rs = DatabaseHelper.executeQuery(query, params);
            if (rs != null) {
                while (rs.next()) {
                    String requestId = rs.getString("request_id");
                    String description = rs.getString("description");
                    String location = rs.getString("location");
                    String urgency = rs.getString("urgency");
                    tableModel.addRow(new Object[]{requestId, description, location, urgency});
                }
            } else {
                JOptionPane.showMessageDialog(null, "No maintenance requests found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading requests: " + e.getMessage());
        }
    }

    private void resolveRequest(String requestId) {
        String updateQuery = "UPDATE MaintenanceRequests SET status = 'Resolved' WHERE request_id = ?";
        Object[] params = {requestId};

        try {
            int result = DatabaseHelper.executeUpdate(updateQuery, params);
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Request resolved successfully!");
                refreshTable("Pending"); // Reload pending requests
            } else {
                JOptionPane.showMessageDialog(null, "Failed to resolve request.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error resolving request: " + e.getMessage());
        }
    }

    private void refreshTable(String requestStatus) {
        tableModel.setRowCount(0); // Clear table rows
        loadRequests(requestStatus); // Reload requests
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageMaintenanceRequestFrame("Pending").setVisible(true));
    }
}
