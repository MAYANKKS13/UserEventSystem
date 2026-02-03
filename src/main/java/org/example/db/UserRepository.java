package org.example.db;

import org.example.model.User;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UserRepository {

    DbConfig dbConfig = new DbConfig();

    public void saveUser(User user) throws Exception {
        Connection connection = DriverManager.getConnection(dbConfig.getURL(), dbConfig.getUSER(), dbConfig.getPASSWORD());
        String query = "INSERT INTO users (name, email) VALUES (?, ?)";

        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, user.getName());
        preparedStatement.setString(2, user.getEmail());

        preparedStatement.executeUpdate();
        connection.close();
    }
}
