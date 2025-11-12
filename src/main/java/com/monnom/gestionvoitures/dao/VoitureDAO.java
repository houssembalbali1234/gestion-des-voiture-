package com.monnom.gestionvoitures.dao;

import com.monnom.gestionvoitures.models.Voiture;
import com.monnom.gestionvoitures.utils.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static com.monnom.gestionvoitures.utils.DatabaseManager.getConnection;

public class VoitureDAO {
    String url = "jdbc:oracle:thin:@localhost:1521:XE";
    String utilisateur = "nom_utilisateur";  // <-- À corriger
    String motDePasse = "mot_de_passe";     // <-- À corriger


    public boolean ajouterVoiture(Voiture voiture) {
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = getConnection(); // Vérifie et rétablit la connexion si nécessaire
            if (conn == null || conn.isClosed()) {
                System.err.println("Impossible d'établir une connexion à la base de données.");
                return false;
            }

            String sql = "INSERT INTO voiture (marque, modele, annee) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, voiture.getMarque());
            stmt.setString(2, voiture.getModele());
            stmt.setInt(3, voiture.getAnnee());

            stmt.executeUpdate();
            System.out.println("Voiture ajoutée avec succès.");
        } catch (SQLRecoverableException e) {
            System.err.println("Erreur de connexion à la base de données : " + e.getMessage());
            // Tente de rétablir la connexion ici, si nécessaire
        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null && !conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }



    public List<Voiture> getAllVoitures() {
        List<Voiture> voitures = new ArrayList<>();
        String sql = "SELECT * FROM voiture";

        try (Connection conn = DatabaseManager.getConnection(); // Utilisation de la méthode getConnection
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Voiture v = new Voiture(
                        rs.getInt("id"),
                        rs.getString("marque"),
                        rs.getString("modele"),
                        rs.getInt("annee"),
                        rs.getString("matricule"),
                        rs.getString("statut")
                );
                voitures.add(v);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lecture voitures : " + e.getMessage());
        }
        return voitures;
    }




    public boolean modifierVoiture(Voiture voiture) {
        String sql = "UPDATE voiture SET marque=?, modele=?, annee=?, matricule=?, statut=? WHERE id=?";
        try (Connection conn = DatabaseManager.getConnection(); // Utilisation de la méthode getConnection
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, voiture.getMarque());
            ps.setString(2, voiture.getModele());
            ps.setInt(3, voiture.getAnnee());
            ps.setString(4, voiture.getMatricule());
            ps.setString(5, voiture.getStatut());
            ps.setInt(6, voiture.getId());

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur modification voiture : " + e.getMessage());
            return false;
        }
    }
    public boolean supprimerVoiture(int id) {
        String sql = "DELETE FROM voiture WHERE id=?";
        try (Connection conn = DatabaseManager.getConnection(); // Utilisation de la méthode getConnection
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur suppression voiture : " + e.getMessage());
            return false;
        }
    }


}
