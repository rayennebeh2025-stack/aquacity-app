package com.aquacity.controller;

import com.aquacity.interfaces.DetectableFuite;
import com.aquacity.interfaces.Mesurable;
import com.aquacity.model.Abonne;
import com.aquacity.model.AlerteFuite;
import com.aquacity.model.BassinRetentionPluviale;
import com.aquacity.model.CompteurQuartier;
import com.aquacity.model.FontainePubliqueConnectee;
import com.aquacity.model.InstallationHydraulique;
import com.aquacity.model.SystemeIrrigationGoutteAGoutte;
import java.util.ArrayList;

public class GestionnaireAquaCity {
    private ArrayList<InstallationHydraulique> installations = new ArrayList<InstallationHydraulique>();
    private ArrayList<Abonne> abonnes = new ArrayList<Abonne>();
    private ArrayList<AlerteFuite> alertes = new ArrayList<AlerteFuite>();

    public GestionnaireAquaCity() {
        initialiserDonneesDemo();
    }

    public void initialiserDonneesDemo() {
        // Transtypage implicite : ajout d'objets filles dans ArrayList<InstallationHydraulique>
        CompteurQuartier cq1 = new CompteurQuartier("HYD-01", "Compteur Principal La Marsa", "La Marsa", 3.6, 120.0, 200.0, 450, 145.0, 190.0);
        CompteurQuartier cq2 = new CompteurQuartier("HYD-02", "Compteur Secteur Bardo Nord", "Le Bardo", 1.3, 185.0, 180.0, 380, 175.0, 160.0);
        FontainePubliqueConnectee f1 = new FontainePubliqueConnectee("HYD-03", "Fontaine Solaire Avenue Bourguiba", "Tunis Centre", 3.2, 12.0, 25.0, 340, 1.2);
        SystemeIrrigationGoutteAGoutte irr1 = new SystemeIrrigationGoutteAGoutte("HYD-04", "Arrosage Parc du Belvedere", "Belvedere", 2.9, 45.0, 80.0, 2400.0, 42.0, true);
        BassinRetentionPluviale bas1 = new BassinRetentionPluviale("HYD-05", "Bassin Pluvial Carthage-Byrsa", "Carthage", 3.4, 500.0, 320.0, 92.0);
        BassinRetentionPluviale bas2 = new BassinRetentionPluviale("HYD-06", "Reservoir Pluvial Ariana", "Ariana", 3.1, 350.0, 180.0, 58.0);

        this.installations.add(cq1);
        this.installations.add(cq2);
        this.installations.add(f1);
        this.installations.add(irr1);
        this.installations.add(bas1);
        this.installations.add(bas2);

        Abonne a1 = new Abonne("ABO-01", "Amira Khelifi", "La Marsa", 11.5, 18.0, 150);
        Abonne a2 = new Abonne("ABO-02", "Karim Mansouri", "Le Bardo", 21.0, 18.0, 60);
        Abonne a3 = new Abonne("ABO-03", "Ines Bouazizi", "Carthage", 9.8, 16.0, 220);

        this.abonnes.add(a1);
        this.abonnes.add(a2);
        this.abonnes.add(a3);
        this.alertes.add(new AlerteFuite("ALR-01", a2, cq2, "Chute brutale de pression et ecoulement sur chaussee.", "CRITIQUE"));
        this.alertes.add(new AlerteFuite("ALR-02", null, bas2, "Colmatage detecte sur les filtres du bassin pluvial.", "MODEREE"));
    }

    // Operations de gestion de la collection (Ajout, Suppression, Reparation)
    public void ajouterInstallation(InstallationHydraulique inst) {
        this.installations.add(inst);
    }

    public void supprimerInstallation(int index) {
        if (index >= 0 && index < this.installations.size()) {
            this.installations.remove(index);
        }
    }

    public void reparerInstallation(int index) {
        if (index >= 0 && index < this.installations.size()) {
            this.installations.get(index).reparerInstallation();
        }
    }

    // Polymorphisme via l'interface Mesurable
    public double calculerEconomieTotaleEauM3() {
        double total = 0.0;
        for (int i = 0; i < this.installations.size(); i++) {
            Mesurable m = this.installations.get(i);
            total = total + m.calculerEconomieEauM3();
        }
        return total;
    }

    // Polymorphisme via l'interface DetectableFuite
    public String lancerAuditFuitesReseau() {
        String rapport = "=== AUDIT HYDRAULIQUE DU RESEAU ===\n\n";
        int anomalies = 0;

        for (int i = 0; i < this.installations.size(); i++) {
            InstallationHydraulique inst = this.installations.get(i);
            DetectableFuite capteur = inst;
            if (capteur.detecterAnomaliePression()) {
                anomalies = anomalies + 1;
                capteur.isolerSection();
                rapport = rapport + "[ALERTE ISOLEE] " + inst.getNom() + " -> " + capteur.obtenirDiagnosticHydraulique() + "\n";
            } else {
                rapport = rapport + "[OK] " + inst.getNom() + " -> " + capteur.obtenirDiagnosticHydraulique() + "\n";
            }
        }
        rapport = rapport + "\nTotal sections isolees : " + anomalies;
        return rapport;
    }

    // Polymorphisme de methode sur la classe mere InstallationHydraulique
    public String activerModeSecheresseGlobal() {
        for (int i = 0; i < this.installations.size(); i++) {
            this.installations.get(i).appliquerModeSecheresse();
        }
        return "Mode Secheresse active sur les " + this.installations.size() + " installations.";
    }

    // Polymorphisme d'objet : instanceof + transtypage explicite ((ClasseFille) obj).methode()
    public String enregistrerUsageEcoCitoyen(Abonne abonne, InstallationHydraulique inst, double valeur) {
        if (inst instanceof BassinRetentionPluviale) {
            boolean ok = ((BassinRetentionPluviale) inst).collecterEauPluie(valeur);
            if (ok) {
                abonne.ajouterAquaPoints((int) (valeur * 5));
                return "Collecte pluviale enregistree (+AquaPoints).";
            }
            return "Erreur : capacite du bassin depassee ou valeur invalide.";
        } else if (inst instanceof FontainePubliqueConnectee) {
            boolean ok = ((FontainePubliqueConnectee) inst).utiliserFontaine();
            if (ok) {
                abonne.ajouterAquaPoints(15);
                return "Utilisation de la fontaine IoT enregistree (+15 AquaPoints).";
            }
            return "Erreur : cette fontaine est isolee.";
        } else if (inst instanceof CompteurQuartier) {
            boolean ok = ((CompteurQuartier) inst).enregistrerConsommation(valeur);
            if (ok) {
                abonne.consommerEau(valeur);
                if (!abonne.estEnDepassementQuota()) {
                    abonne.ajouterAquaPoints(10);
                }
                return "Consommation enregistree sur le compteur.";
            }
            return "Erreur : vanne isolee ou volume invalide.";
        }
        return "Action non applicable sur cet equipement.";
    }

    public void creerAlerte(Abonne signalePar, InstallationHydraulique inst, String description, String gravite) {
        String id = "ALR-0" + (this.alertes.size() + 1);
        inst.setStatut("FUITE_DETECTEE");
        this.alertes.add(new AlerteFuite(id, signalePar, inst, description, gravite));
    }

    public void resoudreAlerte(int index) {
        if (index >= 0 && index < this.alertes.size()) {
            AlerteFuite alerte = this.alertes.get(index);
            if (!alerte.getStatut().equals("RESOLUE")) {
                alerte.getInstallation().reparerInstallation();
                alerte.setStatut("RESOLUE");
                if (alerte.getSignalePar() != null) {
                    alerte.getSignalePar().ajouterAquaPoints(60);
                }
            }
        }
    }

    public int compterFuitesOuAlertes() {
        int compteur = 0;
        for (int i = 0; i < this.installations.size(); i++) {
            String st = this.installations.get(i).getStatut();
            if (st.equals("FUITE_DETECTEE") || st.equals("ISOLE")) {
                compteur = compteur + 1;
            }
        }
        return compteur;
    }

    public int calculerTotalAquaPoints() {
        int total = 0;
        for (int i = 0; i < this.abonnes.size(); i++) {
            total = total + this.abonnes.get(i).getAquaPoints();
        }
        return total;
    }

    public ArrayList<InstallationHydraulique> getInstallations() {
        return this.installations;
    }

    public ArrayList<Abonne> getAbonnes() {
        return this.abonnes;
    }

    public ArrayList<AlerteFuite> getAlertes() {
        return this.alertes;
    }
}