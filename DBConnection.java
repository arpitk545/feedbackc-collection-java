import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/feedback_db";
    private static final String USER = "root";  // change if needed
    private static final String PASSWORD = "yourpassword";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
