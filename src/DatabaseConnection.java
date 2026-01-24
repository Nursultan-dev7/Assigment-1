import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/postgres";

    public static Connection getConnection() throws SQLException {

        Properties props = new Properties();
        props.setProperty("user", "postgres");
        props.setProperty("password", "nauka2103");
        props.setProperty("ssl", "false");

        return DriverManager.getConnection(URL, props);
    }
}
