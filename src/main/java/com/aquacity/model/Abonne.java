package com.aquacity.model;

public class Abonne {
    private String idAbonne;
    private String nomComplet;
    private String quartier;
    private double consommationMoisM3;
    private double quotaMoisM3;
    private int aquaPoints;

    public Abonne(String idAbonne, String nomComplet, String quartier,
                  double consommationMoisM3, double quotaMoisM3, int aquaPoints) {
        this.idAbonne = idAbonne;
        this.nomComplet = nomComplet;
        this.quartier = quartier;
        this.consommationMoisM3 = consommationMoisM3;
        this.quotaMoisM3 = quotaMoisM3;
        this.aquaPoints = aquaPoints;
    }

    public boolean consommerEau(double m3) {
        if (m3 <= 0) {
            return false;
        }
        this.consommationMoisM3 = this.consommationMoisM3 + m3;
        return true;
    }

    public void ajouterAquaPoints(int points) {
        if (points > 0) {
            this.aquaPoints = this.aquaPoints + points;
        }
    }

    public boolean estEnDepassementQuota() {
        return this.consommationMoisM3 > this.quotaMoisM3;
    }

    public String getIdAbonne() {
        return this.idAbonne;
    }

    public String getNomComplet() {
        return this.nomComplet;
    }

    public String getQuartier() {
        return this.quartier;
    }

    public double getConsommationMoisM3() {
        return this.consommationMoisM3;
    }

    public double getQuotaMoisM3() {
        return this.quotaMoisM3;
    }

    public int getAquaPoints() {
        return this.aquaPoints;
    }

    @Override
    public String toString() {
        String etat = "CONFORME";
        if (estEnDepassementQuota()) {
            etat = "DEPASSEMENT QUOTA";
        }
        return "[" + this.idAbonne + "] " + this.nomComplet + " (" + this.quartier + ") - Conso: "
                + this.consommationMoisM3 + "/" + this.quotaMoisM3 + " m3 [" + etat + "] | " + this.aquaPoints + " pts";
    }
}