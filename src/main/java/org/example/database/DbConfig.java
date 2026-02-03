package org.example.database;

public class DbConfig {

    private final String URL = "jdbc:postgresql://localhost:5432/<db_name>";
    private final String USER = "<user_name>";
    private final String PASSWORD = "<password>";

    public String getURL() {
        return URL;
    }

    public String getUSER() {
        return USER;
    }

    public String getPASSWORD() {
        return PASSWORD;
    }
}
