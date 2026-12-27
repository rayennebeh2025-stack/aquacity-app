package com.aquacity.view;

import com.aquacity.controller.GestionnaireAquaCity;
import com.aquacity.model.BassinRetentionPluviale;
import com.aquacity.model.CompteurQuartier;
import com.aquacity.model.FontainePubliqueConnectee;
import com.aquacity.model.InstallationHydraulique;
import com.aquacity.model.SystemeIrrigationGoutteAGoutte;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class InstallationsView {
    private GestionnaireAquaCity gestionnaire;
    private VBox container;
    private ListView<InstallationHydraulique> listView;

    public InstallationsView(GestionnaireAquaCity gestionnaire) {
        this.gestionnaire = gestionnaire;
        construireInterface();
        rafraichir();
    }

    private void construireInterface() {
        this.container = new VBox(15);
        this.container.setPadding(new Insets(20));

        Label titre = new Label("Gestion du Parc d'Installations Hydrauliques");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.listView = new ListView<InstallationHydraulique>();

        ComboBox<String> comboType = new ComboBox<String>();
        comboType.getItems().addAll("Compteur Quartier", "Fontaine Publique", "Irrigation Goutte-a-Goutte", "Bassin Pluvial");
        comboType.setValue("Compteur Quartier");

        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom de l'installation");

        TextField txtQuartier = new TextField();
        txtQuartier.setPromptText("Quartier");

        Button btnAjouter = new Button("Ajouter");
        btnAjouter.setOnAction(e -> {
            if (!txtNom.getText().isEmpty() && !txtQuartier.getText().isEmpty()) {
                String id = "HYD-0" + (this.gestionnaire.getInstallations().size() + 1);
                String choix = comboType.getValue();
                InstallationHydraulique inst;

                if (choix.equals("Fontaine Publique")) {
                    inst = new FontainePubliqueConnectee(id, txtNom.getText(), txtQuartier.getText(), 3.2, 10.0, 25.0, 100, 1.0);
                } else if (choix.equals("Irrigation Goutte-a-Goutte")) {
                    inst = new SystemeIrrigationGoutteAGoutte(id, txtNom.getText(), txtQuartier.getText(), 3.0, 35.0, 70.0, 1200.0, 30.0, true);
                } else if (choix.equals("Bassin Pluvial")) {
                    inst = new BassinRetentionPluviale(id, txtNom.getText(), txtQuartier.getText(), 3.3, 400.0, 200.0, 90.0);
                } else {
                    inst = new CompteurQuartier(id, txtNom.getText(), txtQuartier.getText(), 3.5, 95.0, 180.0, 300, 110.0, 150.0);
                }

                this.gestionnaire.ajouterInstallation(inst);
                txtNom.clear();
                txtQuartier.clear();
                rafraichir();
            }
        });

        Button btnReparer = new Button("Reparer Selection");
        btnReparer.setOnAction(e -> {
            int index = this.listView.getSelectionModel().getSelectedIndex();
            this.gestionnaire.reparerInstallation(index);
            rafraichir();
        });

        Button btnSupprimer = new Button("Supprimer Selection");
        btnSupprimer.setOnAction(e -> {
            int index = this.listView.getSelectionModel().getSelectedIndex();
            this.gestionnaire.supprimerInstallation(index);
            rafraichir();
        });

        HBox formulaire = new HBox(10, comboType, txtNom, txtQuartier, btnAjouter, btnReparer, btnSupprimer);
        this.container.getChildren().addAll(titre, this.listView, formulaire);
    }

    public void rafraichir() {
        this.listView.getItems().clear();
        for (int i = 0; i < this.gestionnaire.getInstallations().size(); i++) {
            this.listView.getItems().add(this.gestionnaire.getInstallations().get(i));
        }
    }

    public VBox getView() {
        return this.container;
    }
}
