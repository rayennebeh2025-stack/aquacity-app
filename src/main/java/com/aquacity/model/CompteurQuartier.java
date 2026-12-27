package com.aquacity.model;

public class CompteurQuartier extends EquipementDistribution {
    private int nombreFoyers;
    private double consommationJournaliereM3;
    private double quotaJournalierM3;

    public CompteurQuartier(String id, String nom, String quartier, double pressionBars,
                            double debitActuelLMin, double debitMaxLMin,
                            int nombreFoyers, double consommationJournaliereM3, double quotaJournalierM3) {
        super(id, nom, quartier, pressionBars, debitActuelLMin, debitMaxLMin);
        this.nombreFoyers = nombreFoyers;
        this.consommationJournaliereM3 = consommationJournaliereM3;
        this.quotaJournalierM3 = quotaJournalierM3;
    }

    public boolean enregistrerConsommation(double m3) {
        if (m3 <= 0 || !isVanneOuverte()) {
            return false;
        }
        this.consommationJournaliereM3 = this.consommationJournaliereM3 + m3;
        return true;
    }

    @Override
    public double releverVolumeM3() {
        return this.consommationJournaliereM3;
    }

    @Override
    public double calculerEconomieEauM3() {
        double economie = this.quotaJournalierM3 - this.consommationJournaliereM3;
        if (economie < 0) {
            return 0.0;
        }
        return economie;
    }

    @Override
    public void appliquerModeSecheresse() {
        this.quotaJournalierM3 = this.quotaJournalierM3 * 0.80;
        setDebitActuelLMin(getDebitActuelLMin() * 0.85);
        if (!getStatut().equals("ISOLE")) {
            setStatut("MODE_SECHERESSE");
        }
    }

    @Override
    public String getTypeInstallation() {
        return "Compteur Quartier (" + this.nombreFoyers + " foyers)";
    }

    @Override
    public String obtenirDiagnosticHydraulique() {
        return super.obtenirDiagnosticHydraulique() + " | Conso: "
                + this.consommationJournaliereM3 + "/" + this.quotaJournalierM3 + " m3";
    }

    public int getNombreFoyers() {
        return this.nombreFoyers;
    }

    public double getConsommationJournaliereM3() {
        return this.consommationJournaliereM3;
    }

    public double getQuotaJournalierM3() {
        return this.quotaJournalierM3;
    }
}