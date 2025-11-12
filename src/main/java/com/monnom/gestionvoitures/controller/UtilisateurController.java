package com.monnom.gestionvoitures.controller;

import com.monnom.gestionvoitures.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class UtilisateurController {
    @FXML
    private TextField loginField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button ajouterButton;
    private Object event;

    public UtilisateurController() {
    }

    @FXML
    private void ajouterUtilisateur() {
        String login = this.loginField.getText();
        String motDePasse = this.passwordField.getText();
        if (!login.isEmpty() && !motDePasse.isEmpty()) {
            System.out.println("Utilisateur ajouté : " + login + " / " + motDePasse);
            Main.showVoitureView();
        } else {
            System.out.println("Veuillez remplir tous les champs.");
        }
    }


}