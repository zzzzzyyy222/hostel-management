import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseHelper {

    // Execute INSERT, UPDATE, or DELETE queries
    public static int executeUpdate(String query, Object[] params) throws SQLException {
        int result = 0;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            if (connection == null) {
                System.out.println("Database connection is null. Cannot execute update.");
                return result;
            }

            setParameters(statement, params); // Set parameters for the query
            result = statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        return result;
    }

    // Execute SELECT queries
    public static ResultSet executeQuery(String query, Object[] params) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        ResultSet resultSet = null;

        if (connection == null) {
            System.out.println("Database connection is null. Cannot execute query.");
            return null;
        }

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            setParameters(statement, params); // Safely set parameters, even if params is null
            resultSet = statement.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }

        return resultSet;
    }

    // Helper method to set parameters for PreparedStatement
    private static void setParameters(PreparedStatement statement, Object[] params) throws SQLException {
        if (params != null) {  // Check if params is null before trying to access it
            for (int i = 0; i < params.length; i++) {
                statement.setObject(i + 1, params[i]);
            }
        }
    }
}
