package com.aquacity.model;

import com.aquacity.interfaces.DetectableFuite;
import com.aquacity.interfaces.Mesurable;

public abstract class InstallationHydraulique implements DetectableFuite, Mesurable {
    private String id;
    private String nom;
    private String quartier;
    private String statut;
    private double pressionBars;

    public InstallationHydraulique(String id, String nom, String quartier, double pressionBars) {
        this.id = id;
        this.nom = nom;
        this.quartier = quartier;
        this.statut = "OPERATIONNEL";
        setPressionBars(pressionBars);
    }

    public abstract String getTypeInstallation();
    public abstract void appliquerModeSecheresse();

    public void reparerInstallation() {
        this.statut = "OPERATIONNEL";
        this.pressionBars = 3.5;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getQuartier() {
        return this.quartier;
    }

    public void setQuartier(String quartier) {
        this.quartier = quartier;
    }

    public String getStatut() {
        return this.statut;
    }

    public void setStatut(String statut) {
        if (statut != null && !statut.isEmpty()) {
            this.statut = statut;
        }
    }

    public double getPressionBars() {
        return this.pressionBars;
    }

    public void setPressionBars(double pressionBars) {
        if (pressionBars < 0) {
            this.pressionBars = 0;
        } else if (pressionBars > 10) {
            this.pressionBars = 10;
        } else {
            this.pressionBars = pressionBars;
        }
    }

    @Override
    public String toString() {
        return "[" + this.id + "] " + this.nom + " (" + this.quartier + ") - "
                + getTypeInstallation() + " | Pression: " + this.pressionBars + " bars | Statut: " + this.statut;
    }
}