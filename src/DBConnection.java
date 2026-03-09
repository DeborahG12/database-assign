import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/studentdb";
    private static final String USER = "postgres";
    private static final int PASSWORD = 27045;

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, String.valueOf(PASSWORD));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
