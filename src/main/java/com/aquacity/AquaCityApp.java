package com.aquacity;

import com.aquacity.controller.GestionnaireAquaCity;
import com.aquacity.view.AbonnesView;
import com.aquacity.view.AlertesView;
import com.aquacity.view.DashboardView;
import com.aquacity.view.InstallationsView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AquaCityApp extends Application {
    private GestionnaireAquaCity gestionnaire;
    private BorderPane rootLayout;

    private DashboardView dashboardView;
    private InstallationsView installationsView;
    private AbonnesView abonnesView;
    private AlertesView alertesView;

    @Override
    public void start(Stage primaryStage) {
        this.gestionnaire = new GestionnaireAquaCity();

        this.dashboardView = new DashboardView(this.gestionnaire);
        this.installationsView = new InstallationsView(this.gestionnaire);
        this.abonnesView = new AbonnesView(this.gestionnaire);
        this.alertesView = new AlertesView(this.gestionnaire);

        this.rootLayout = new BorderPane();
        this.rootLayout.setLeft(creerMenuNavigation());
        this.rootLayout.setCenter(this.dashboardView.getView());

        Scene scene = new Scene(this.rootLayout, 1080, 650);
        primaryStage.setTitle("AquaCity Smart Water - Gestion de l'Eau Durable (2BI)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox creerMenuNavigation() {
        VBox menu = new VBox(12);
        menu.setPadding(new Insets(20));
        menu.setPrefWidth(230);
        menu.setStyle("-fx-background-color: #023E8A;");

        Label titre = new Label("AQUACITY 2BI");
        titre.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        Button btnDashboard = creerBouton("1. Tableau de Bord");
        Button btnInstallations = creerBouton("2. Installations");
        Button btnAbonnes = creerBouton("3. Abonnes & Quotas");
        Button btnAlertes = creerBouton("4. Alertes & Fuites");

        btnDashboard.setOnAction(e -> {
            this.dashboardView.rafraichir();
            this.rootLayout.setCenter(this.dashboardView.getView());
        });

        btnInstallations.setOnAction(e -> {
            this.installationsView.rafraichir();
            this.rootLayout.setCenter(this.installationsView.getView());
        });

        btnAbonnes.setOnAction(e -> {
            this.abonnesView.rafraichir();
            this.rootLayout.setCenter(this.abonnesView.getView());
        });

        btnAlertes.setOnAction(e -> {
            this.alertesView.rafraichir();
            this.rootLayout.setCenter(this.alertesView.getView());
        });

        menu.getChildren().addAll(titre, btnDashboard, btnInstallations, btnAbonnes, btnAlertes);
        return menu;
    }

    private Button creerBouton(String texte) {
        Button btn = new Button(texte);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setPadding(new Insets(10));
        btn.setStyle("-fx-background-color: #0077B6; -fx-text-fill: white; -fx-font-weight: bold;");
        return btn;
    }

    public static void main(String[] args) {
        launch(args);
    }
}