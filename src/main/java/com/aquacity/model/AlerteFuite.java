package com.aquacity.model;

public class AlerteFuite {
    private String idAlerte;
    private Abonne signalePar;
    private InstallationHydraulique installation;
    private String description;
    private String gravite;
    private String statut;

    public AlerteFuite(String idAlerte, Abonne signalePar, InstallationHydraulique installation,
                       String description, String gravite) {
        this.idAlerte = idAlerte;
        this.signalePar = signalePar;
        this.installation = installation;
        this.description = description;
        this.gravite = gravite;
        this.statut = "OUVERTE";
    }

    public String getIdAlerte() {
        return this.idAlerte;
    }

    public Abonne getSignalePar() {
        return this.signalePar;
    }

    public InstallationHydraulique getInstallation() {
        return this.installation;
    }

    public String getDescription() {
        return this.description;
    }

    public String getGravite() {
        return this.gravite;
    }

    public String getStatut() {
        return this.statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        String source = "Capteur IoT";
        if (this.signalePar != null) {
            source = this.signalePar.getNomComplet();
        }
        return "[" + this.idAlerte + "] (" + this.gravite + " - " + this.statut + ") "
                + this.installation.getNom() + " | Par: " + source + " : " + this.description;
    }
}