package com.monnom.gestionvoitures.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Remplace ces valeurs par celles appropriées pour ta base de données
                String dbURL = "jdbc:oracle:thin:@localhost:1521:xe";
                String user = "system";
                String password = "admin";

                connection = DriverManager.getConnection(dbURL, user, password);
            } catch (SQLException e) {
                System.err.println("Erreur de connexion : " + e.getMessage());
            }
        }
        return connection;
    }
}





