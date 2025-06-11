package fr.iutlens.odefrance.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

/**
 * Contrôleur pour la vue d'accueil
 * Gère la navigation vers les différents modules de l'application
 */
public class AccueilController implements Initializable {

    @FXML private Button clientsBtn;
    @FXML private Button stockBtn;
    @FXML private Button commandesBtn;
    @FXML private Button rapportsBtn;
    @FXML private Button quitterBtn;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation si nécessaire
    }

    @FXML
    private void handleClients() {
        ouvrirModule("/Client.fxml", "Gestion des Clients");
    }

    @FXML
    private void handleStock() {
        ouvrirModule("/Stock.fxml", "Gestion des Stocks");
    }

    @FXML
    private void handleCommandes() {
        ouvrirModule("/Commandes.fxml", "Gestion des Commandes");
    }

    @FXML
    private void handleRapports() {
        // Module à implémenter plus tard
        afficherMessage("Module Rapports", "Ce module sera disponible prochainement.", Alert.AlertType.INFORMATION);
    }

    @FXML
    private void handleQuitter() {
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Quitter l'application");
        confirmation.setContentText("Êtes-vous sûr de vouloir quitter l'application ?");

        Optional<ButtonType> result = confirmation.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            Stage stage = (Stage) quitterBtn.getScene().getWindow();
            stage.close();
        }
    }

    /**
     * Ouvre un module dans une nouvelle fenêtre
     * @param fxmlPath chemin vers le fichier FXML
     * @param title titre de la fenêtre
     */
    private void ouvrirModule(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(title + " - ODE France");
            stage.setScene(new Scene(root));
            stage.setMaximized(true);
            stage.show();

        } catch (IOException e) {
            afficherMessage("Erreur", "Impossible d'ouvrir le module : " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    /**
     * Affiche un message à l'utilisateur
     */
    private void afficherMessage(String titre, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}