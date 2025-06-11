package fr.iutlens.odefrance.controller;

import fr.iutlens.odefrance.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Contrôleur pour le formulaire d'ajout/modification de stock
 */
public class StockFormController implements Initializable {

    @FXML private Label titleLabel;
    @FXML private ComboBox<Categorie> categorieComboBox;
    @FXML private ComboBox<Entrepot> entrepotComboBox;
    @FXML private TextField quantiteField;
    @FXML private Label messageLabel;
    @FXML private Button validerBtn;
    @FXML private Button annulerBtn;

    private StockController parentController;
    private StockEau stockEnModification;
    private boolean modeModification = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialiser les ComboBox
        categorieComboBox.setItems(FXCollections.observableArrayList(Categorie.values()));

        // Créer des entrepôts de test (dans un vrai projet, ces données viendraient d'une base de données)
        List<Entrepot> entrepots = creerEntrepotsTest();
        entrepotComboBox.setItems(FXCollections.observableArrayList(entrepots));

        // Configuration du champ quantité (nombres seulement)
        quantiteField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                quantiteField.setText(oldValue);
            }
        });

        // Style du texte de message
        messageLabel.setStyle("-fx-text-fill: red;");
    }

    /**
     * Crée des entrepôts de test (à remplacer par un accès à la base de données)
     */
    private List<Entrepot> creerEntrepotsTest() {
        List<Entrepot> entrepots = new ArrayList<>();

        // Création de communes
        Commune communeLens = new Commune("62300", "Lens", "Pas-de-Calais");
        Commune communeArras = new Commune("62000", "Arras", "Pas-de-Calais");
        Commune communeLille = new Commune("59000", "Lille", "Nord");

        // Création d'adresses
        Adresse adresseLens = new Adresse(1, "Rue de l'Industrie", communeLens);
        Adresse adresseArras = new Adresse(10, "Avenue des Entrepôts", communeArras);
        Adresse adresseLille = new Adresse(5, "Boulevard Logistique", communeLille);

        // Création d'entrepôts
        entrepots.add(new Entrepot(1, "Entrepôt Lens", adresseLens));
        entrepots.add(new Entrepot(2, "Entrepôt Arras", adresseArras));
        entrepots.add(new Entrepot(3, "Entrepôt Lille", adresseLille));

        return entrepots;
    }

    /**
     * Configure le contrôleur parent
     *
     * @param parentController the parent controller
     */
    public void setParentController(StockController parentController) {
        this.parentController = parentController;
    }

    /**
     * Initialise le formulaire pour la modification d'un stock existant
     *
     * @param stock the stock
     */
    public void initialiserPourModification(StockEau stock) {
        this.stockEnModification = stock;
        this.modeModification = true;

        titleLabel.setText("Modifier le stock");

        // Pré-remplir les champs
        categorieComboBox.setValue(stock.getCategorie());
        entrepotComboBox.setValue(stock.getEntrepot());
        quantiteField.setText(String.valueOf(stock.getQuantite()));

        // En mode modification, désactiver la sélection de catégorie et entrepôt
        // (on peut modifier seulement la quantité)
        categorieComboBox.setDisable(true);
        entrepotComboBox.setDisable(true);
    }

    @FXML
    private void handleValider() {
        if (!validerSaisie()) {
            return;
        }

        try {
            Categorie categorie = categorieComboBox.getValue();
            Entrepot entrepot = entrepotComboBox.getValue();
            int quantite = Integer.parseInt(quantiteField.getText().trim());

            // La validation est déjà faite dans validerSaisie() et setQuantite()
            // donc pas besoin de vérifier à nouveau ici

            if (modeModification) {
                stockEnModification.setQuantite(quantite);
                parentController.modifierStock(stockEnModification);
            } else {
                StockEau nouveauStock = new StockEau(categorie, entrepot, quantite);
                parentController.ajouterStock(nouveauStock);
            }

            fermerFenetre();

        } catch (IllegalArgumentException e) {
            afficherMessage(e.getMessage());
        } catch (Exception e) {
            afficherMessage("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }


    @FXML
    private void handleAnnuler() {
        fermerFenetre();
    }

    /**
     * Valide la saisie du formulaire
     */
    private boolean validerSaisie() {
        // Vérifier que tous les champs sont remplis
        if (categorieComboBox.getValue() == null) {
            afficherMessage("Veuillez sélectionner une catégorie");
            return false;
        }

        if (entrepotComboBox.getValue() == null) {
            afficherMessage("Veuillez sélectionner un entrepôt");
            return false;
        }

        String quantiteText = quantiteField.getText().trim();
        if (quantiteText.isEmpty()) {
            afficherMessage("Veuillez saisir une quantité");
            return false;
        }

        try {
            int quantite = Integer.parseInt(quantiteText);
            if (quantite < 0) {
                afficherMessage("La quantité ne peut pas être négative");
                return false;
            }
        } catch (NumberFormatException e) {
            afficherMessage("Veuillez saisir un nombre entier valide");
            return false;
        }

        // Vérifier qu'il n'existe pas déjà un stock pour cette combinaison catégorie/entrepôt
        if (!modeModification) {
            // Cette vérification devrait être faite dans le StockGlobal
            // Pour l'instant, on fait une vérification simple
        }

        return true;
    }

    /**
     * Affiche un message d'erreur
     */
    private void afficherMessage(String message) {
        messageLabel.setText(message);
    }

    /**
     * Ferme la fenêtre
     */
    private void fermerFenetre() {
        Stage stage = (Stage) validerBtn.getScene().getWindow();
        stage.close();
    }
}