package com.aquacity.model;

public class BassinRetentionPluviale extends InstallationHydraulique {
    private double capaciteMaxM3;
    private double volumeStockeM3;
    private double qualiteFiltrationPct;

    public BassinRetentionPluviale(String id, String nom, String quartier, double pressionBars,
                                   double capaciteMaxM3, double volumeStockeM3, double qualiteFiltrationPct) {
        super(id, nom, quartier, pressionBars);
        this.capaciteMaxM3 = capaciteMaxM3;
        this.volumeStockeM3 = volumeStockeM3;
        this.qualiteFiltrationPct = qualiteFiltrationPct;
        if (detecterAnomaliePression()) {
            setStatut("FUITE_DETECTEE");
        }
    }

    public boolean collecterEauPluie(double volumeM3) {
        if (volumeM3 <= 0 || (this.volumeStockeM3 + volumeM3) > this.capaciteMaxM3) {
            return false;
        }
        this.volumeStockeM3 = this.volumeStockeM3 + volumeM3;
        return true;
    }

    public boolean redistribuerEau(double volumeM3) {
        if (volumeM3 <= 0 || volumeM3 > this.volumeStockeM3) {
            return false;
        }
        this.volumeStockeM3 = this.volumeStockeM3 - volumeM3;
        return true;
    }

    @Override
    public boolean detecterAnomaliePression() {
        return getPressionBars() < 1.5 || this.qualiteFiltrationPct < 65.0;
    }

    @Override
    public void isolerSection() {
        setStatut("ISOLE");
    }

    @Override
    public String obtenirDiagnosticHydraulique() {
        return "Stockage: " + this.volumeStockeM3 + "/" + this.capaciteMaxM3
                + " m3 | Filtration: " + this.qualiteFiltrationPct + "% | Pression: " + getPressionBars() + " bars";
    }

    @Override
    public double releverVolumeM3() {
        return this.volumeStockeM3;
    }

    @Override
    public double calculerEconomieEauM3() {
        return this.volumeStockeM3 * (this.qualiteFiltrationPct / 100.0);
    }

    @Override
    public void appliquerModeSecheresse() {
        if (!getStatut().equals("ISOLE")) {
            setStatut("MODE_SECHERESSE");
        }
    }

    @Override
    public String getTypeInstallation() {
        return "Bassin Retention Pluviale";
    }

    @Override
    public void reparerInstallation() {
        super.reparerInstallation();
        if (this.qualiteFiltrationPct < 80.0) {
            this.qualiteFiltrationPct = 95.0;
        }
    }

    public double getCapaciteMaxM3() {
        return this.capaciteMaxM3;
    }

    public double getVolumeStockeM3() {
        return this.volumeStockeM3;
    }

    public double getQualiteFiltrationPct() {
        return this.qualiteFiltrationPct;
    }
}