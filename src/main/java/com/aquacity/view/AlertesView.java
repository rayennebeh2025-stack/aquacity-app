package com.aquacity.view;

import com.aquacity.controller.GestionnaireAquaCity;
import com.aquacity.model.Abonne;
import com.aquacity.model.AlerteFuite;
import com.aquacity.model.InstallationHydraulique;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AlertesView {
    private GestionnaireAquaCity gestionnaire;
    private VBox container;
    private ListView<AlerteFuite> listAlertes;
    private ComboBox<Abonne> comboAbonne;
    private ComboBox<InstallationHydraulique> comboInstallation;

    public AlertesView(GestionnaireAquaCity gestionnaire) {
        this.gestionnaire = gestionnaire;
        construireInterface();
        rafraichir();
    }

    private void construireInterface() {
        this.container = new VBox(15);
        this.container.setPadding(new Insets(20));

        Label titre = new Label("Signalements de Fuites & Interventions");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.listAlertes = new ListView<AlerteFuite>();
        this.comboAbonne = new ComboBox<Abonne>();
        this.comboInstallation = new ComboBox<InstallationHydraulique>();

        TextField txtDesc = new TextField();
        txtDesc.setPromptText("Description de la fuite...");

        Button btnSignaler = new Button("Signaler Fuite");
        btnSignaler.setOnAction(e -> {
            if (this.comboInstallation.getValue() != null && !txtDesc.getText().isEmpty()) {
                this.gestionnaire.creerAlerte(this.comboAbonne.getValue(), this.comboInstallation.getValue(), txtDesc.getText(), "CRITIQUE");
                txtDesc.clear();
                rafraichir();
            }
        });

        Button btnResoudre = new Button("Reparer & Cloturer (+60 pts)");
        btnResoudre.setOnAction(e -> {
            int index = this.listAlertes.getSelectionModel().getSelectedIndex();
            this.gestionnaire.resoudreAlerte(index);
            rafraichir();
        });

        HBox formBox = new HBox(10, this.comboAbonne, this.comboInstallation, txtDesc, btnSignaler, btnResoudre);
        this.container.getChildren().addAll(titre, this.listAlertes, formBox);
    }

    public void rafraichir() {
        this.listAlertes.getItems().clear();
        for (int i = 0; i < this.gestionnaire.getAlertes().size(); i++) {
            this.listAlertes.getItems().add(this.gestionnaire.getAlertes().get(i));
        }

        this.comboAbonne.getItems().clear();
        for (int i = 0; i < this.gestionnaire.getAbonnes().size(); i++) {
            this.comboAbonne.getItems().add(this.gestionnaire.getAbonnes().get(i));
        }
        if (this.gestionnaire.getAbonnes().size() > 0) {
            this.comboAbonne.setValue(this.gestionnaire.getAbonnes().get(0));
        }

        this.comboInstallation.getItems().clear();
        for (int i = 0; i < this.gestionnaire.getInstallations().size(); i++) {
            this.comboInstallation.getItems().add(this.gestionnaire.getInstallations().get(i));
        }
        if (this.gestionnaire.getInstallations().size() > 0) {
            this.comboInstallation.setValue(this.gestionnaire.getInstallations().get(0));
        }
    }

    public VBox getView() {
        return this.container;
    }
}