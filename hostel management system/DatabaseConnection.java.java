import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Static method to provide a reusable database connection
    public static Connection getConnection() {
        // Connection URL to connect to SQL Server instance
        String url = "jdbc:sqlserver://localhost:1434;databaseName=HostelManagementSystem;"
                   + "encrypt=true;trustServerCertificate=true";
        String username = "sa";  // Replace with your 'sa' login
        String password = "yourPassword123";  
        Connection connection = null;

        try {
            System.out.println("Attempting to connect to the database...");
            // Attempt to establish a connection
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established successfully!");
        } catch (SQLException e) {
            // Enhanced error handling with more detailed information
            System.out.println("Connection failed.");
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();  // Print detailed stack trace for debugging
        }

        return connection;
    }

    // Temporary main method for testing connection
    public static void main(String[] args) {
        try {
            // Attempt to get a connection
            Connection connection = getConnection();
            if (connection != null) {
                System.out.println("Database connection successful!");
                // Close the connection once done
                connection.close();
            } else {
                System.out.println("Failed to make a connection.");
            }
        } catch (Exception e) {
            // Catch-all for unexpected exceptions
            System.out.println("An unexpected error occurred.");
            e.printStackTrace();
        }
    }
}
