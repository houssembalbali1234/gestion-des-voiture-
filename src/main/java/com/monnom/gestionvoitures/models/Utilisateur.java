package com.monnom.gestionvoitures.models;

public class Utilisateur {
    private int id;
    private String nom;
    private String prenom;
    private String login;
    private String motDePasse;
    private String profil;

    public Utilisateur(int id, String nom, String prenom, String login, String motDePasse, String profil) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasse = motDePasse;
        this.profil = profil;
    }

    public Utilisateur(String nom, String prenom, String login, String motDePasse, String profil) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasse = motDePasse;
        this.profil = profil;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public String getProfil() { return profil; }
    public void setProfil(String profil) { this.profil = profil; }
}
