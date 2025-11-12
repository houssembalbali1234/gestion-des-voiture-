package com.monnom.gestionvoitures.controller;

import com.monnom.gestionvoitures.dao.VoitureDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import com.monnom.gestionvoitures.models.Voiture;

public class VoitureController {

    @FXML private TableView<Voiture> voitureTable;
    @FXML private TableColumn<Voiture, Integer> idColumn;
    @FXML private TableColumn<Voiture, String> marqueColumn;
    @FXML private TableColumn<Voiture, String> modeleColumn;
    @FXML private TableColumn<Voiture, Integer> anneeColumn;
    @FXML private TableColumn<Voiture, String> matriculeColumn;
    @FXML private TableColumn<Voiture, String> statutColumn;

    @FXML private TextField tfMarque;
    @FXML private TextField tfModele;
    @FXML private TextField tfAnnee;
    @FXML private TextField tfMatricule;
    @FXML private TextField tfStatut;

    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;

    private final VoitureDAO voitureDAO = new VoitureDAO();
    private final ObservableList<Voiture> listeVoitures = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        this.idColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        this.marqueColumn.setCellValueFactory(cellData -> cellData.getValue().marqueProperty());
        this.modeleColumn.setCellValueFactory(cellData -> cellData.getValue().modeleProperty());
        this.anneeColumn.setCellValueFactory(cellData -> cellData.getValue().anneeProperty().asObject());
        this.matriculeColumn.setCellValueFactory(cellData -> cellData.getValue().matriculeProperty());
        this.statutColumn.setCellValueFactory(cellData -> cellData.getValue().statutProperty());

        this.chargerVoitures();

        this.voitureTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                this.tfMarque.setText(newSel.getMarque());
                this.tfModele.setText(newSel.getModele());
                this.tfAnnee.setText(String.valueOf(newSel.getAnnee()));
                this.tfMatricule.setText(newSel.getMatricule());
                this.tfStatut.setText(newSel.getStatut());
            }
        });
    }

    private void chargerVoitures() {
        this.listeVoitures.setAll(this.voitureDAO.getAllVoitures());
        this.voitureTable.setItems(this.listeVoitures);
    }

    @FXML
    private void ajouterVoiture() {
        try {

            Voiture v = new Voiture(
                    0,
                    this.tfMarque.getText(),
                    this.tfModele.getText(),
                    Integer.parseInt(this.tfAnnee.getText()),
                    this.tfMatricule.getText(),
                    this.tfStatut.getText()
            );
            v.setMarque(this.tfMarque.getText());
            v.setModele(this.tfModele.getText());
            v.setAnnee(Integer.parseInt(this.tfAnnee.getText()));
            v.setMatricule(this.tfMatricule.getText());
            v.setStatut(this.tfStatut.getText());


            if (this.voitureDAO.ajouterVoiture(v)) {
                this.chargerVoitures();
                this.viderChamps();
            }
        } catch (NumberFormatException e) {
            System.out.println("Année invalide !");
        }
    }

    @FXML
    private void modifierVoiture() {
        Voiture v = this.voitureTable.getSelectionModel().getSelectedItem();
        if (v != null) {
            v.setMarque(this.tfMarque.getText());
            v.setModele(this.tfModele.getText());
            v.setAnnee(Integer.parseInt(this.tfAnnee.getText()));
            v.setMatricule(this.tfMatricule.getText());
            v.setStatut(this.tfStatut.getText());

            if (this.voitureDAO.modifierVoiture(v)) {
                this.chargerVoitures();
                this.viderChamps();
            }
        }
    }

    @FXML
    private void supprimerVoiture() {
        Voiture v = this.voitureTable.getSelectionModel().getSelectedItem();
        if (v != null && this.voitureDAO.supprimerVoiture(v.getId())) {
            this.chargerVoitures();
            this.viderChamps();
        }
    }

    private void viderChamps() {
        this.tfMarque.clear();
        this.tfModele.clear();
        this.tfAnnee.clear();
        this.tfMatricule.clear();
        this.tfStatut.clear();
    }
}
