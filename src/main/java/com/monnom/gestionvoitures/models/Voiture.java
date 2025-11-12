package com.monnom.gestionvoitures.models;

import javafx.beans.property.*;

public class Voiture {
    private IntegerProperty id;
    private StringProperty marque;
    private StringProperty modele;
    private IntegerProperty annee;
    private StringProperty matricule;
    private StringProperty statut;

    public Voiture(int id, String marque, String modele, int annee, String matricule, String statut) {
        this.id = new SimpleIntegerProperty(id);
        this.marque = new SimpleStringProperty(marque);
        this.modele = new SimpleStringProperty(modele);
        this.annee = new SimpleIntegerProperty(annee);
        this.matricule = new SimpleStringProperty(matricule);
        this.statut = new SimpleStringProperty(statut);
    }

    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    public String getMarque() { return marque.get(); }
    public void setMarque(String marque) { this.marque.set(marque); }
    public StringProperty marqueProperty() { return marque; }

    public String getModele() { return modele.get(); }
    public void setModele(String modele) { this.modele.set(modele); }
    public StringProperty modeleProperty() { return modele; }

    public int getAnnee() { return annee.get(); }
    public void setAnnee(int annee) { this.annee.set(annee); }
    public IntegerProperty anneeProperty() { return annee; }

    public String getMatricule() { return matricule.get(); }
    public void setMatricule(String matricule) { this.matricule.set(matricule); }
    public StringProperty matriculeProperty() { return matricule; }

    public String getStatut() { return statut.get(); }
    public void setStatut(String statut) { this.statut.set(statut); }
    public StringProperty statutProperty() { return statut; }
}
