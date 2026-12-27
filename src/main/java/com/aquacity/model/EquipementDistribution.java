package com.aquacity.model;

public abstract class EquipementDistribution extends InstallationHydraulique {
    private double debitActuelLMin;
    private double debitMaxLMin;
    private boolean vanneOuverte;

    public EquipementDistribution(String id, String nom, String quartier, double pressionBars,
                                  double debitActuelLMin, double debitMaxLMin) {
        super(id, nom, quartier, pressionBars);
        if (debitMaxLMin < 5.0) {
            this.debitMaxLMin = 5.0;
        } else {
            this.debitMaxLMin = debitMaxLMin;
        }
        setDebitActuelLMin(debitActuelLMin);
        this.vanneOuverte = true;

        if (detecterAnomaliePression()) {
            setStatut("FUITE_DETECTEE");
        }
    }

    @Override
    public boolean detecterAnomaliePression() {
        return (this.vanneOuverte && getPressionBars() < 1.8) || (this.debitActuelLMin > this.debitMaxLMin);
    }

    @Override
    public void isolerSection() {
        this.vanneOuverte = false;
        this.debitActuelLMin = 0.0;
        setStatut("ISOLE");
    }

    @Override
    public void reparerInstallation() {
        super.reparerInstallation();
        this.vanneOuverte = true;
        this.debitActuelLMin = this.debitMaxLMin * 0.5;
    }

    @Override
    public String obtenirDiagnosticHydraulique() {
        String etatVanne = "FERMEE";
        if (this.vanneOuverte) {
            etatVanne = "OUVERTE";
        }
        return "Pression: " + getPressionBars() + " bars | Debit: " + this.debitActuelLMin
                + "/" + this.debitMaxLMin + " L/min | Vanne: " + etatVanne;
    }

    public double getDebitActuelLMin() {
        return this.debitActuelLMin;
    }

    public void setDebitActuelLMin(double debitActuelLMin) {
        if (debitActuelLMin < 0) {
            this.debitActuelLMin = 0;
        } else {
            this.debitActuelLMin = debitActuelLMin;
        }
    }

    public double getDebitMaxLMin() {
        return this.debitMaxLMin;
    }

    public boolean isVanneOuverte() {
        return this.vanneOuverte;
    }

    public void setVanneOuverte(boolean vanneOuverte) {
        this.vanneOuverte = vanneOuverte;
    }
}