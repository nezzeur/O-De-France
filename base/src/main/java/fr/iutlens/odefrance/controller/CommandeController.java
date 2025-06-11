package fr.iutlens.odefrance.controller;

import fr.iutlens.odefrance.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * The type Commande controller.
 */
public class CommandeController {
    @FXML private Button retourBtn;
    @FXML private ListView<Commande> commandesListView;
    @FXML private Button modifierBtn;
    @FXML private Button supprimerBtn;
    @FXML private Label detailClientLabel;
    @FXML private Label detailDateLabel;
    @FXML private TableView<LigneDeCommande> detailLignesTableView;
    @FXML private Label detailTotalLabel;
    @FXML private Label detailRemiseLabel;
    @FXML private Label detailMontantLabel;
    @FXML private Label detailGratuitesLabel;

    /**
     * Initialize.
     */
    @FXML
    public void initialize() {
        commandesListView.setItems(DataManager.getCommandes());
        commandesListView.setCellFactory(param -> new ListCell<Commande>() {
            @Override
            protected void updateItem(Commande commande, boolean empty) {
                super.updateItem(commande, empty);
                if (empty || commande == null) {
                    setText(null);
                } else {
                    setText(String.format("Commande #%d - %s - %.2f€",
                            commande.getId(),
                            getClientDescription(commande.getClient()),
                            commande.montant()));
                }
            }
        });

        // Sélection dans la liste
        commandesListView.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    modifierBtn.setDisable(newSelection == null);
                    supprimerBtn.setDisable(newSelection == null);
                    afficherDetailsCommande(newSelection);
                });
    }

    private String getClientDescription(Client client) {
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

    @FXML
    private void handleNouveau() {
        ouvrirFormulaireCommande(null);
    }

    @FXML
    private void handleModifier() {
        Commande commandeSelectionnee = commandesListView.getSelectionModel().getSelectedItem();
        if (commandeSelectionnee != null) {
            ouvrirFormulaireCommande(commandeSelectionnee);
        }
    }

    @FXML
    private void handleSupprimer() {
        Commande commandeSelectionnee = commandesListView.getSelectionModel().getSelectedItem();
        if (commandeSelectionnee != null) {
            DataManager.getCommandes().remove(commandeSelectionnee);
        }
    }

    /**
     * Ajouter commande.
     *
     * @param commande the commande
     */
    public void ajouterCommande(Commande commande) {
        DataManager.getCommandes().add(commande);
        commandesListView.getSelectionModel().select(commande);
    }

    /**
     * Modifier commande.
     *
     * @param commande the commande
     */
    public void modifierCommande(Commande commande) {
        int index = DataManager.getCommandes().indexOf(commande);
        if (index >= 0) {
            DataManager.getCommandes().set(index, commande);
            commandesListView.getSelectionModel().select(index);
        }
    }

    private void ouvrirFormulaireCommande(Commande commande) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/CommandeForm.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));

            CommandeFormController controller = loader.getController();
            controller.setParentController(this);

            if (commande != null) {
                controller.initialiserPourModification(commande);
                stage.setTitle("Modifier une commande");
            } else {
                stage.setTitle("Nouvelle commande");
            }

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'ouvrir le formulaire de commande", e.getMessage());
        }
    }

    @FXML
    private void handleRetour() {
        Stage stage = (Stage) retourBtn.getScene().getWindow();
        stage.close();
    }


    private void afficherDetailsCommande(Commande commande) {
        if (commande == null) {
            clearDetails();
            return;
        }

        Client client = commande.getClient();
        detailClientLabel.setText("Client: " + getClientDescription(client));
        detailDateLabel.setText("Date: " + commande.getDateCommande());
        detailLignesTableView.setItems(commande.getLignesDeCommande());

        double total = commande.montantTotal();
        double remise = commande.montantDeLaRemise();
        double montant = commande.montant();
        int gratuites = commande.nombreBouteillesGratuites();

        detailTotalLabel.setText(String.format("Total: %.2f €", total));
        detailRemiseLabel.setText(String.format("Remise: %.2f €", remise));
        detailMontantLabel.setText(String.format("Montant à payer: %.2f €", montant));
        detailGratuitesLabel.setText("Bouteilles gratuites: " + gratuites);
    }

    private void clearDetails() {
        detailClientLabel.setText("");
        detailDateLabel.setText("");
        detailLignesTableView.setItems(FXCollections.emptyObservableList());
        detailTotalLabel.setText("");
        detailRemiseLabel.setText("");
        detailMontantLabel.setText("");
        detailGratuitesLabel.setText("");
    }

    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}