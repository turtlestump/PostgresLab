import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:postgresql://localhost:5432/characterdb";
    private static final String USER = "postgres";

    // Before running, replace the following string with your psql password.
    private static final String PASSWORD = "YOUR_PASSWORD";

    public static Connection connect() throws Exception {

        return DriverManager.getConnection(URL, USER, PASSWORD);

    }

}