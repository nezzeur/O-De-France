package fr.iutlens.odefrance.controller;

import fr.iutlens.odefrance.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * The type Commande form controller.
 */
public class CommandeFormController implements Initializable {
    @FXML private Label titleLabel;
    @FXML private ComboBox<Client> clientComboBox;
    @FXML private ComboBox<Eau> eauComboBox;
    @FXML private TextField quantiteField;
    @FXML private Label messageLabel;
    @FXML private Button ajouterBtn;
    @FXML private Button validerBtn;
    @FXML private Button annulerBtn;
    @FXML private TableView<LigneDeCommande> lignesTableView;
    @FXML private Button supprimerBtn;
    @FXML private Label totalLabel;
    @FXML private Label remiseLabel;
    @FXML private Label montantLabel;
    @FXML private Label gratuitesLabel;

    private Commande commandeEnCours;
    private boolean modeModification = false;
    private CommandeController parentController;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialiser la ComboBox des clients
        clientComboBox.setItems(DataManager.getClients());
        clientComboBox.setCellFactory(param -> new ListCell<Client>() {
            @Override
            protected void updateItem(Client client, boolean empty) {
                super.updateItem(client, empty);
                if (empty || client == null) {
                    setText(null);
                } else {
                    setText(clientToString(client));
                }
            }
        });

        // Initialiser la ComboBox des eaux
        eauComboBox.setItems(FXCollections.observableArrayList(
                new Eau("Cristaline", "Eau de source", 0.50),
                new Eau("Evian", "Eau minérale", 0.80),
                new Eau("Badoit", "Eau gazeuse", 1.20)
        ));

        // Validation de la quantité (nombres seulement)
        quantiteField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                quantiteField.setText(oldValue);
            }
        });

        // Sélection dans la table des lignes
        lignesTableView.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> supprimerBtn.setDisable(newSelection == null));
    }

    private String clientToString(Client client) {
        if (client instanceof ClientParticulier) {
            ClientParticulier cp = (ClientParticulier) client;
            return String.format("%s %s (Particulier)", cp.getPrenom(), cp.getNom());
        } else if (client instanceof ClientEtablissementPublic) {
            ClientEtablissementPublic cep = (ClientEtablissementPublic) client;
            return String.format("%s (%s)", cep.getNom(), cep.getType());
        } else if (client instanceof ClientEntreprise) {
            ClientEntreprise ce = (ClientEntreprise) client;
            return String.format("%s (Entreprise)", ce.getNom());
        }
        return "Client inconnu";
    }

    /**
     * Sets parent controller.
     *
     * @param parentController the parent controller
     */
    public void setParentController(CommandeController parentController) {
        this.parentController = parentController;
    }

    /**
     * Initialiser pour modification.
     *
     * @param commande the commande
     */
    public void initialiserPourModification(Commande commande) {
        this.commandeEnCours = commande;
        this.modeModification = true;
        titleLabel.setText("Modifier la commande #" + commande.getId());

        // Pré-remplir le client
        clientComboBox.setValue(commande.getClient());
        clientComboBox.setDisable(true); // Empêcher de changer le client en modification

        // Pré-remplir les lignes de commande
        lignesTableView.setItems(commande.getLignesDeCommande());
        mettreAJourResume();
    }

    @FXML
    private void handleAjouter() {
        if (!validerSaisieLigne()) return;

        Eau eau = eauComboBox.getValue();
        int quantite = Integer.parseInt(quantiteField.getText());

        if (commandeEnCours == null) {
            Client client = clientComboBox.getValue();
            if (client == null) {
                messageLabel.setText("Veuillez sélectionner un client");
                return;
            }
            commandeEnCours = new Commande(client);
        }

        commandeEnCours.addLigneCommande(eau, quantite);
        lignesTableView.setItems(commandeEnCours.getLignesDeCommande());
        mettreAJourResume();

        // Réinitialiser les champs
        eauComboBox.setValue(null);
        quantiteField.clear();
    }

    @FXML
    private void handleSupprimer() {
        LigneDeCommande ligneSelectionnee = lignesTableView.getSelectionModel().getSelectedItem();
        if (ligneSelectionnee != null && commandeEnCours != null) {
            commandeEnCours.getLignesDeCommande().remove(ligneSelectionnee);
            mettreAJourResume();
        }
    }

    @FXML
    private void handleValider() {
        if (commandeEnCours == null || commandeEnCours.getLignesDeCommande().isEmpty()) {
            messageLabel.setText("Veuillez ajouter au moins une ligne de commande");
            return;
        }

        if (clientComboBox.getValue() == null) {
            messageLabel.setText("Veuillez sélectionner un client");
            return;
        }

        // Appliquer les bouteilles gratuites
        int gratuites = commandeEnCours.appliquerBouteillesGratuites();
        gratuitesLabel.setText("Bouteilles gratuites: " + gratuites);
        mettreAJourResume();

        if (modeModification) {
            parentController.modifierCommande(commandeEnCours);
        } else {
            parentController.ajouterCommande(commandeEnCours);
        }

        fermerFenetre();
    }

    private boolean validerSaisieLigne() {
        if (eauComboBox.getValue() == null) {
            messageLabel.setText("Veuillez sélectionner une eau");
            return false;
        }

        if (quantiteField.getText().isEmpty()) {
            messageLabel.setText("Veuillez saisir une quantité");
            return false;
        }

        try {
            int quantite = Integer.parseInt(quantiteField.getText());
            if (quantite <= 0) {
                messageLabel.setText("La quantité doit être positive");
                return false;
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Veuillez saisir un nombre valide");
            return false;
        }

        messageLabel.setText("");
        return true;
    }

    private void mettreAJourResume() {
        if (commandeEnCours == null) return;

        double total = commandeEnCours.montantTotal();
        double remise = commandeEnCours.montantDeLaRemise();
        double montant = commandeEnCours.montant();

        totalLabel.setText(String.format("Total: %.2f €", total));
        remiseLabel.setText(String.format("Remise: %.2f €", remise));
        montantLabel.setText(String.format("Montant à payer: %.2f €", montant));
    }

    @FXML
    private void handleAnnuler() {
        fermerFenetre();
    }

    private void fermerFenetre() {
        validerBtn.getScene().getWindow().hide();
    }
}