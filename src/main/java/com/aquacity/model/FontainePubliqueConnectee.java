package com.aquacity.model;

public class FontainePubliqueConnectee extends EquipementDistribution {
    private boolean detecteurPresenceActif;
    private int nbUtilisationsJour;
    private double litresParActivation;

    public FontainePubliqueConnectee(String id, String nom, String quartier, double pressionBars,
                                     double debitActuelLMin, double debitMaxLMin,
                                     int nbUtilisationsJour, double litresParActivation) {
        super(id, nom, quartier, pressionBars, debitActuelLMin, debitMaxLMin);
        this.detecteurPresenceActif = true;
        this.nbUtilisationsJour = nbUtilisationsJour;
        this.litresParActivation = litresParActivation;
    }

    public boolean utiliserFontaine() {
        if (!isVanneOuverte()) {
            return false;
        }
        this.nbUtilisationsJour = this.nbUtilisationsJour + 1;
        return true;
    }

    @Override
    public double releverVolumeM3() {
        return (this.nbUtilisationsJour * this.litresParActivation) / 1000.0;
    }

    @Override
    public double calculerEconomieEauM3() {
        if (this.detecteurPresenceActif) {
            return this.nbUtilisationsJour * 0.012;
        }
        return 0.0;
    }

    @Override
    public void appliquerModeSecheresse() {
        this.litresParActivation = this.litresParActivation * 0.60;
        if (!getStatut().equals("ISOLE")) {
            setStatut("MODE_SECHERESSE");
        }
    }

    @Override
    public String getTypeInstallation() {
        return "Fontaine Publique IoT";
    }

    @Override
    public String obtenirDiagnosticHydraulique() {
        return super.obtenirDiagnosticHydraulique() + " | Usages: "
                + this.nbUtilisationsJour + "/jour (" + this.litresParActivation + " L)";
    }

    public int getNbUtilisationsJour() {
        return this.nbUtilisationsJour;
    }

    public double getLitresParActivation() {
        return this.litresParActivation;
    }
}