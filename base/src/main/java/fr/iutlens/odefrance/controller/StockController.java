package fr.iutlens.odefrance.controller;

import fr.iutlens.odefrance.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Contrôleur pour la vue Master-Detail des stocks d'eau
 * Gère l'affichage et les interactions avec la liste des stocks
 */
public class StockController implements Initializable {

    // Composants FXML - Liste principale
    @FXML private ListView<StockEau> stockListView;

    // Labels pour l'affichage des détails
    @FXML private Button retourBtn;

    @FXML private Label categorieLabel;
    @FXML private Label entrepotLabel;
    @FXML private Label villeLabel;
    @FXML private Label quantiteLabel;
    @FXML private Label statusLabel;

    // Boutons d'action
    @FXML private Button ajouterBtn;
    @FXML private Button modifierBtn;
    @FXML private Button supprimerBtn;
    @FXML private Button appliquerDeltaBtn;
    @FXML private Button actualiserBtn;

    // Champ de saisie pour modification quantité
    @FXML private TextField deltaQuantiteField;

    private StockController parentController;  // Référence vers le contrôleur parent
    private StockEau stockEnModification;    // Stock en cours de modification

    // Données
    private static StockGlobal stockGlobal = new StockGlobal(); // Instance statique du stock global

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation des données de test si nécessaire
        initialiserDonneesTest();

        // Configuration de la ListView directement avec la liste du StockGlobal
        stockListView.setItems(stockGlobal.getStocks());
        stockListView.setCellFactory(listView -> new StockEauListCell());

        // Listener pour la sélection
        stockListView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    afficherDetailsStock(newValue);
                    mettreAJourBoutons(newValue != null);
                }
        );

        // Configuration du champ quantité (nombres seulement)
        deltaQuantiteField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("-?\\d*")) {
                deltaQuantiteField.setText(oldValue);
            }
        });

        // Sélection du premier élément si disponible
        if (!stockGlobal.getStocks().isEmpty()) {
            stockListView.getSelectionModel().selectFirst();
        }
    }

    /**
     * Initialise des données de test si le stock est vide
     */
    private void initialiserDonneesTest() {
        if (stockGlobal.getStocks().isEmpty()) {
            // Création de communes
            Commune communeLens = new Commune("62300", "Lens", "Pas-de-Calais");
            Commune communeArras = new Commune("62000", "Arras", "Pas-de-Calais");
            Commune communeLille = new Commune("59000", "Lille", "Nord");

            // Création d'adresses
            Adresse adresseLens = new Adresse(1, "Rue de l'Industrie", communeLens);
            Adresse adresseArras = new Adresse(10, "Avenue des Entrepôts", communeArras);
            Adresse adresseLille = new Adresse(5, "Boulevard Logistique", communeLille);

            // Création d'entrepôts
            Entrepot entrepotLens = new Entrepot(1, "Entrepôt Lens", adresseLens);
            Entrepot entrepotArras = new Entrepot(2, "Entrepôt Arras", adresseArras);
            Entrepot entrepotLille = new Entrepot(3, "Entrepôt Lille", adresseLille);

            // Ajout de stocks de test
            stockGlobal.addStockEau(new StockEau(Categorie.EAU_GAZEUSE, entrepotLens, 75));
            stockGlobal.addStockEau(new StockEau(Categorie.EAU_PLATE, entrepotLens, 45));
            stockGlobal.addStockEau(new StockEau(Categorie.EAU_PLATE, entrepotArras, 120));
            stockGlobal.addStockEau(new StockEau(Categorie.EAU_GAZEUSE, entrepotArras, 15));  // Stock faible
            stockGlobal.addStockEau(new StockEau(Categorie.EAU_PLATE, entrepotLille, 35));   // Stock moyen
        }
    }

    /**
     * Charge/recharge les données depuis le StockGlobal
     */
    private void chargerDonnees() {
        try {
            // Rafraîchir la sélection
            if (!stockGlobal.getStocks().isEmpty()) {
                stockListView.getSelectionModel().selectFirst();
            }
        } catch (Exception e) {
            afficherErreur("Erreur lors du chargement des données", e.getMessage());
        }
    }

    /**
     * Affiche les détails du stock sélectionné
     */
    private void afficherDetailsStock(StockEau stock) {
        if (stock == null) {
            // Réinitialiser l'affichage
            categorieLabel.setText("-");
            entrepotLabel.setText("-");
            villeLabel.setText("-");
            quantiteLabel.setText("0");
            deltaQuantiteField.clear();
            statusLabel.setText("");
        } else {
            // Afficher les détails
            categorieLabel.setText(stock.getCategorie().toString());
            entrepotLabel.setText(stock.getEntrepot().getNom());
            villeLabel.setText(stock.getEntrepot().getAdresse().getCommune().getNom());
            quantiteLabel.setText(String.valueOf(stock.getQuantite()));
            statusLabel.setText("");

            // Couleur selon niveau de stock
            if (stock.getQuantite() < 20) {
                quantiteLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                statusLabel.setText("⚠ Stock faible !");
                statusLabel.setStyle("-fx-text-fill: red;");
            } else if (stock.getQuantite() < 50) {
                quantiteLabel.setStyle("-fx-text-fill: orange; -fx-font-weight: bold;");
                statusLabel.setText("⚡ Stock moyen");
                statusLabel.setStyle("-fx-text-fill: orange;");
            } else {
                quantiteLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                statusLabel.setText("✓ Stock suffisant");
                statusLabel.setStyle("-fx-text-fill: green;");
            }
        }
    }

    /**
     * Met à jour l'état des boutons selon la sélection
     */
    private void mettreAJourBoutons(boolean stockSelectionne) {
        modifierBtn.setDisable(!stockSelectionne);
        supprimerBtn.setDisable(!stockSelectionne);
        appliquerDeltaBtn.setDisable(!stockSelectionne);
        deltaQuantiteField.setDisable(!stockSelectionne);
    }

    // === HANDLERS D'ÉVÉNEMENTS ===

    @FXML
    private void handleAjouter() {
        ouvrirFenetreAjoutModification(null);
    }

    @FXML
    private void handleModifier() {
        StockEau stockSelectionne = stockListView.getSelectionModel().getSelectedItem();
        if (stockSelectionne != null) {
            ouvrirFenetreAjoutModification(stockSelectionne);
        }
    }

    @FXML
    private void handleSupprimer() {
        StockEau stockSelectionne = stockListView.getSelectionModel().getSelectedItem();
        if (stockSelectionne == null) return;

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer le stock ?");
        confirmation.setContentText(
                "Êtes-vous sûr de vouloir supprimer le stock :\n" +
                        stockSelectionne.getCategorie() + " - " + stockSelectionne.getEntrepot().getNom() + " ?"
        );

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    stockGlobal.getStocks().remove(stockSelectionne);
                    statusLabel.setText("Stock supprimé avec succès");
                    statusLabel.setStyle("-fx-text-fill: green;");
                } catch (Exception e) {
                    afficherErreur("Erreur lors de la suppression", e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleAppliquerDelta() {
        StockEau stockSelectionne = stockListView.getSelectionModel().getSelectedItem();
        String deltaText = deltaQuantiteField.getText().trim();

        if (stockSelectionne == null || deltaText.isEmpty()) {
            return;
        }

        try {
            int delta = Integer.parseInt(deltaText);
            int ancienneQuantite = stockSelectionne.getQuantite();

            stockSelectionne.deltaQuantity(delta);

            // Rafraîchir l'affichage
            afficherDetailsStock(stockSelectionne);
            stockListView.refresh();
            deltaQuantiteField.clear();

            String message = String.format(
                    "Quantité mise à jour : %d → %d (%+d)",
                    ancienneQuantite, stockSelectionne.getQuantite(), delta
            );
            statusLabel.setText(message);
            statusLabel.setStyle("-fx-text-fill: blue;");

        } catch (NumberFormatException e) {
            afficherErreur("Erreur de saisie", "Veuillez saisir un nombre entier valide");
        } catch (Exception e) {
            afficherErreur("Erreur lors de la mise à jour", e.getMessage());
        }
    }

    @FXML
    private void handleActualiser() {
        chargerDonnees();
        statusLabel.setText("Données actualisées");
        statusLabel.setStyle("-fx-text-fill: blue;");
    }

    /**
     * Configure le contrôleur parent pour permettre la communication entre fenêtres
     *
     * @param parentController le contrôleur de la fenêtre principale
     */
    public void setStockEauController(StockController parentController) {
        // Garde une référence vers le contrôleur parent
        this.parentController = parentController;
    }

    /**
     * Initialise les champs du formulaire avec les valeurs du stock à modifier
     *
     * @param stockAModifier le stock à modifier
     */
    public void initialiserPourModification(StockEau stockAModifier) {
        // Sauvegarde le stock en cours de modification
        this.stockEnModification = stockAModifier;

        // Pré-remplit les champs du formulaire avec les valeurs existantes
        if (stockAModifier != null) {
            categorieLabel.setText(stockAModifier.getCategorie().toString());
            entrepotLabel.setText(stockAModifier.getEntrepot().getNom());
            villeLabel.setText(stockAModifier.getEntrepot().getAdresse().getCommune().getNom());
            quantiteLabel.setText(String.valueOf(stockAModifier.getQuantite()));
        }
    }

    /**
     * Ouvre la fenêtre d'ajout/modification
     */

    private void ouvrirFenetreAjoutModification(StockEau stockAModifier) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/StockForm.fxml"));
            Parent root = loader.load();

            StockFormController controller = loader.getController();
            controller.setParentController(this); // Passez 'this' comme parent
            if (stockAModifier != null) {
                controller.initialiserPourModification(stockAModifier);
            }

            Stage stage = new Stage();
            stage.setTitle(stockAModifier == null ? "Ajouter un stock" : "Modifier le stock");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace(); // Affichez l'erreur
            afficherErreur("Erreur interface", "Impossible d'ouvrir la fenêtre : " + e.getMessage());
        }
    }

    /**
     * Méthode appelée par le formulaire pour ajouter un nouveau stock
     *
     * @param nouveauStock the nouveau stock
     */
    public void ajouterStock(StockEau nouveauStock) {
        try {
            stockGlobal.addStockEau(nouveauStock);
            stockListView.getSelectionModel().select(nouveauStock);

            statusLabel.setText("Stock ajouté avec succès");
            statusLabel.setStyle("-fx-text-fill: green;");
        } catch (Exception e) {
            afficherErreur("Erreur lors de l'ajout", e.getMessage());
        }
    }

    /**
     * Méthode appelée par le formulaire pour modifier un stock
     *
     * @param stockModifie the stock modifie
     */
    public void modifierStock(StockEau stockModifie) {
        try {
            stockListView.refresh();
            afficherDetailsStock(stockModifie);

            statusLabel.setText("Stock modifié avec succès");
            statusLabel.setStyle("-fx-text-fill: green;");
        } catch (Exception e) {
            afficherErreur("Erreur lors de la modification", e.getMessage());
        }
    }

    /**
     * Affiche une boîte de dialogue d'erreur
     */
    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleRetour() {
        Stage stage = (Stage) retourBtn.getScene().getWindow();
        stage.close();
    }

    /**
     * Cellule personnalisée pour la ListView
     */
    private static class StockEauListCell extends ListCell<StockEau> {
        @Override
        protected void updateItem(StockEau stock, boolean empty) {
            super.updateItem(stock, empty);

            if (empty || stock == null) {
                setText(null);
                setGraphic(null);
                setStyle("");
            } else {
                setText(String.format("%s - %s (%d caisses)",
                        stock.getCategorie(),
                        stock.getEntrepot().getNom(),
                        stock.getQuantite()
                ));

                // Style selon niveau de stock
                if (stock.getQuantite() < 20) {
                    setStyle("-fx-background-color: #ffebee;");
                } else if (stock.getQuantite() < 50) {
                    setStyle("-fx-background-color: #fff3e0;");
                } else {
                    setStyle("-fx-background-color: #e8f5e8;");
                }
            }
        }
    }
}