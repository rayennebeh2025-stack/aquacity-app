package com.aquacity.view;

import com.aquacity.controller.GestionnaireAquaCity;
import com.aquacity.model.Abonne;
import com.aquacity.model.InstallationHydraulique;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AbonnesView {
    private GestionnaireAquaCity gestionnaire;
    private VBox container;
    private ListView<Abonne> listAbonnes;
    private ComboBox<Abonne> comboAbonne;
    private ComboBox<InstallationHydraulique> comboInstallation;
    private Label lblResultat;

    public AbonnesView(GestionnaireAquaCity gestionnaire) {
        this.gestionnaire = gestionnaire;
        construireInterface();
        rafraichir();
    }

    private void construireInterface() {
        this.container = new VBox(15);
        this.container.setPadding(new Insets(20));

        Label titre = new Label("Suivi des Abonnes, Quotas et Eco-Gestes");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.listAbonnes = new ListView<Abonne>();
        this.comboAbonne = new ComboBox<Abonne>();
        this.comboInstallation = new ComboBox<InstallationHydraulique>();

        TextField txtValeur = new TextField("10");
        txtValeur.setPrefWidth(70);

        this.lblResultat = new Label();

        Button btnValider = new Button("Enregistrer Action");
        btnValider.setOnAction(e -> {
            Abonne ab = this.comboAbonne.getValue();
            InstallationHydraulique inst = this.comboInstallation.getValue();
            if (ab != null && inst != null) {
                try {
                    double val = Double.parseDouble(txtValeur.getText());
                    String msg = this.gestionnaire.enregistrerUsageEcoCitoyen(ab, inst, val);
                    this.lblResultat.setText(msg);
                    rafraichir();
                } catch (Exception ex) {
                    this.lblResultat.setText("Veuillez saisir un nombre valide.");
                }
            }
        });

        HBox actionBox = new HBox(10, new Label("Abonne :"), this.comboAbonne,
                new Label("Equipement :"), this.comboInstallation, new Label("Volume :"), txtValeur, btnValider);

        this.container.getChildren().addAll(titre, this.listAbonnes, actionBox, this.lblResultat);
    }

    public void rafraichir() {
        this.listAbonnes.getItems().clear();
        this.comboAbonne.getItems().clear();
        for (int i = 0; i < this.gestionnaire.getAbonnes().size(); i++) {
            Abonne ab = this.gestionnaire.getAbonnes().get(i);
            this.listAbonnes.getItems().add(ab);
            this.comboAbonne.getItems().add(ab);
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
