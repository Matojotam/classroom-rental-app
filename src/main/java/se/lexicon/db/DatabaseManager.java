package se.lexicon.db;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;

// DatabaseManager class implementing the UML diagram
public class DatabaseManager {
    private static final String URL = "jdbc:mysql://192.168.1.35:3306/booking_system";
    private static final String USER = "BookingScript";
    private static final String PASSWORD = "lexicon";

    private DatabaseManager() {

    }

    private static DataSource mysqlDataSource;

    public static DataSource getMysqlDataSource() {
        if (mysqlDataSource == null) {
            MysqlDataSource ds = new MysqlDataSource();
            ds.setURL(URL);
            ds.setUser(USER);
            ds.setPassword(PASSWORD);
            mysqlDataSource = ds;
        }
        return mysqlDataSource;
    }

}