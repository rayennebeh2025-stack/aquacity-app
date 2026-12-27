package com.aquacity.model;

public class SystemeIrrigationGoutteAGoutte extends EquipementDistribution {
    private double surfaceIrrigueeM2;
    private double humiditeSolPct;
    private boolean utiliseEauRecyclee;

    public SystemeIrrigationGoutteAGoutte(String id, String nom, String quartier, double pressionBars,
                                          double debitActuelLMin, double debitMaxLMin,
                                          double surfaceIrrigueeM2, double humiditeSolPct, boolean utiliseEauRecyclee) {
        super(id, nom, quartier, pressionBars, debitActuelLMin, debitMaxLMin);
        this.surfaceIrrigueeM2 = surfaceIrrigueeM2;
        this.humiditeSolPct = humiditeSolPct;
        this.utiliseEauRecyclee = utiliseEauRecyclee;
    }

    public boolean declencherArrosage(double dureeMinutes) {
        if (!isVanneOuverte() || this.humiditeSolPct > 70.0) {
            return false;
        }
        this.humiditeSolPct = this.humiditeSolPct + (dureeMinutes * 0.5);
        if (this.humiditeSolPct > 100.0) {
            this.humiditeSolPct = 100.0;
        }
        return true;
    }

    @Override
    public double releverVolumeM3() {
        return this.surfaceIrrigueeM2 * 0.004;
    }

    @Override
    public double calculerEconomieEauM3() {
        double facteur = 0.007;
        if (this.utiliseEauRecyclee) {
            facteur = 0.012;
        }
        return this.surfaceIrrigueeM2 * facteur;
    }

    @Override
    public void appliquerModeSecheresse() {
        if (this.humiditeSolPct >= 35.0) {
            isolerSection();
        } else {
            setDebitActuelLMin(getDebitActuelLMin() * 0.5);
            setStatut("MODE_SECHERESSE");
        }
    }

    @Override
    public String getTypeInstallation() {
        return "Irrigation Goutte-a-Goutte";
    }

    @Override
    public String obtenirDiagnosticHydraulique() {
        String source = "Potable";
        if (this.utiliseEauRecyclee) {
            source = "Recyclee";
        }
        return super.obtenirDiagnosticHydraulique() + " | Surface: " + this.surfaceIrrigueeM2
                + " m2 | Humidite: " + this.humiditeSolPct + "% | Eau: " + source;
    }

    public double getSurfaceIrrigueeM2() {
        return this.surfaceIrrigueeM2;
    }

    public double getHumiditeSolPct() {
        return this.humiditeSolPct;
    }

    public boolean isUtiliseEauRecyclee() {
        return this.utiliseEauRecyclee;
    }
}