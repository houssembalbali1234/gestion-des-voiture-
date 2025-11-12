package com.monnom.gestionvoitures;

import com.monnom.gestionvoitures.utils.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws SQLException {
        // Initialiser le primaryStage
        primaryStage = stage;

        // Vérifie la connexion à la base de données
        if (DatabaseManager.getConnection() == null) {
            System.err.println("Impossible de se connecter à la base de données.");
            return;
        }

        // Afficher la vue utilisateur
        showUtilisateurView();
    }

    public static void showVoitureView() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/view/voiture.fxml"));
            Parent root = loader.load();
            primaryStage.setScene(new Scene(root, 800, 600));
            primaryStage.setTitle("Gestion des Voitures");
            primaryStage.show();
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de voiture.fxml : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void showUtilisateurView() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/view/utilisateur.fxml"));
            Parent root = loader.load();
            primaryStage.setScene(new Scene(root, 600, 400));
            primaryStage.setTitle("Connexion Utilisateur");
            primaryStage.show();
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement de utilisateur.fxml : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
