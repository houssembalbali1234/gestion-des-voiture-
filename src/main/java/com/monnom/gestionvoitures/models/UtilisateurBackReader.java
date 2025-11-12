package com.monnom.gestionvoitures.models;

public class UtilisateurBackReader {

    private String login;
    private String motDePasse;

    // Constructeur qui accepte login et mot de passe
    public UtilisateurBackReader(String login, String motDePasse) {
        this.login = "system";
        this.motDePasse = "admin";
    }

    // Getters et setters
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    @Override
    public String toString() {
        return "UtilisateurBackReader{login='" + login + "', motDePasse='" + motDePasse + "'}";
    }
}