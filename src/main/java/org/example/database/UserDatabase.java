package org.example.database;

import org.example.model.User;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDatabase {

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

    public User getUserFromDb(String email) throws Exception {
        Connection connection = DriverManager.getConnection(dbConfig.getURL(), dbConfig.getUSER(), dbConfig.getPASSWORD());
        String query = "SELECT name, email FROM users WHERE email = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, email);
        ResultSet resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            User user = new User(resultSet.getString("name"), resultSet.getString("email"));
            connection.close();
            return user;
        }
        connection.close();
        return null;
    }

    public List<User> getAllUsers() throws Exception {
        Connection connection = DriverManager.getConnection(dbConfig.getURL(), dbConfig.getUSER(), dbConfig.getPASSWORD());
        String query = "SELECT name, email FROM users";

        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<User> userList = new ArrayList<>();
        while (resultSet.next()) {
            User user = new User(resultSet.getString("name"), resultSet.getString("email"));
            userList.add(user);
        }
        connection.close();
        return userList;
    }

    public int deleteUserFromDB(String email) throws Exception {
        Connection connection = DriverManager.getConnection(dbConfig.getURL(), dbConfig.getUSER(), dbConfig.getPASSWORD());
        String query = "DELETE FROM users WHERE email = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, email);
        int rowsDeleted = preparedStatement.executeUpdate();
        connection.close();
        return rowsDeleted;
    }
}
