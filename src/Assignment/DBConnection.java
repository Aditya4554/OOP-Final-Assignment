package Assignment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    final String dB_URL = "jdbc:mysql://localhost/competitiondb";
    final String dB_USER = "root";
    final String db_pass = "";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(dB_URL, dB_USER, db_pass);
    }
}
