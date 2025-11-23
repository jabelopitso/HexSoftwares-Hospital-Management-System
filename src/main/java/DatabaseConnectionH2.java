import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionH2 {
    private static final String URL = "jdbc:h2:mem:hospital_db;DB_CLOSE_DELAY=-1;INIT=CREATE SCHEMA IF NOT EXISTS hospital_db";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}