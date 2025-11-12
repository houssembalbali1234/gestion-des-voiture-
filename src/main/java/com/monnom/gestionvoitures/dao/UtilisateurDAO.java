package com.monnom.gestionvoitures.dao;

import com.monnom.gestionvoitures.models.UtilisateurBackReader;
import com.monnom.gestionvoitures.utils.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilisateurDAO {

    public UtilisateurBackReader verifierConnexion(String login, String motDePasse) {
        String sql = "SELECT login FROM utilisateurs WHERE login = system AND mot_de_passe = admin ";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, motDePasse);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new UtilisateurBackReader(login = "system", "admin");
            }

        } catch (SQLException e) {
            System.err.println("Erreur d'authentification : " + e.getMessage());
        }

        return null;
    }
}
