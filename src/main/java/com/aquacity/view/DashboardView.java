package com.aquacity.view;

import com.aquacity.controller.GestionnaireAquaCity;
import com.aquacity.model.InstallationHydraulique;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class DashboardView {
    private GestionnaireAquaCity gestionnaire;
    private VBox container;
    private Label lblEauEconomisee;
    private Label lblNbInstallations;
    private Label lblAlertes;
    private Label lblPoints;
    private ListView<InstallationHydraulique> listInstallations;

    public DashboardView(GestionnaireAquaCity gestionnaire) {
        this.gestionnaire = gestionnaire;
        construireInterface();
        rafraichir();
    }

    private void construireInterface() {
        this.container = new VBox(15);
        this.container.setPadding(new Insets(20));

        Label titre = new Label("Tableau de Bord Hydrique & Supervision");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.lblEauEconomisee = new Label();
        this.lblNbInstallations = new Label();
        this.lblAlertes = new Label();
        this.lblPoints = new Label();

        HBox kpiBox = new HBox(20, this.lblEauEconomisee, this.lblNbInstallations, this.lblAlertes, this.lblPoints);

        this.listInstallations = new ListView<InstallationHydraulique>();

        Button btnAudit = new Button("Lancer Audit Fuites (DetectableFuite)");
        btnAudit.setOnAction(e -> {
            String rapport = this.gestionnaire.lancerAuditFuitesReseau();
            rafraichir();
            afficherMessage("Audit Hydraulique", rapport);
        });

        Button btnSecheresse = new Button("Activer Mode Secheresse (Polymorphisme)");
        btnSecheresse.setOnAction(e -> {
            String msg = this.gestionnaire.activerModeSecheresseGlobal();
            rafraichir();
            afficherMessage("Mode Secheresse", msg);
        });

        HBox actions = new HBox(15, btnAudit, btnSecheresse);
        this.container.getChildren().addAll(titre, kpiBox, this.listInstallations, actions);
    }

    public void rafraichir() {
        this.lblEauEconomisee.setText("Eau economisee : " + this.gestionnaire.calculerEconomieTotaleEauM3() + " m3");
        this.lblNbInstallations.setText("Installations : " + this.gestionnaire.getInstallations().size());
        this.lblAlertes.setText("Fuites/Isolees : " + this.gestionnaire.compterFuitesOuAlertes());
        this.lblPoints.setText("AquaPoints : " + this.gestionnaire.calculerTotalAquaPoints());

        this.listInstallations.getItems().clear();
        for (int i = 0; i < this.gestionnaire.getInstallations().size(); i++) {
            this.listInstallations.getItems().add(this.gestionnaire.getInstallations().get(i));
        }
    }

    private void afficherMessage(String titre, String contenu) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(contenu);
        alert.showAndWait();
    }

    public VBox getView() {
        return this.container;
    }
}
