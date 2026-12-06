package saloon;
import java.sql.*;

public class db {
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:ucanaccess://salon.accdb"
        );
    }
}