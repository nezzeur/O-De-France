package fr.iutlens.odefrance.controller;

import fr.iutlens.odefrance.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import java.util.Date;
import java.util.ResourceBundle;

/**
 * The type Client controller.
 */
public class ClientController implements Initializable {

    @FXML private Button retourBtn;
    @FXML private TextField rechercheField;
    @FXML private Button rechercherBtn;
    @FXML private ListView<Client> clientListView;
    @FXML private Button ajouterBtn;
    @FXML private Button modifierBtn;
    @FXML private Button supprimerBtn;

    @FXML private Label nomLabel;
    @FXML private Label prenomLabel;
    @FXML private Label emailLabel;
    @FXML private Label telephoneLabel;
    @FXML private Label adresseLabel;
    @FXML private Label villeLabel;
    @FXML private Label dateCreationLabel;
    @FXML private ListView<String> commandesListView;

    @FXML private Button actualiserBtn;
    @FXML private Button exportBtn;

    private ObservableList<Client> clientsFiltres = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        DataManager.initialiserDonneesTest();
        clientListView.setItems(clientsFiltres);
        clientListView.setCellFactory(listView -> new ClientListCell());

        clientListView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    afficherDetailsClient(newValue);
                    mettreAJourBoutons(newValue != null);
                }
        );

        rechercheField.textProperty().addListener((observable, oldValue, newValue) -> {
            filtrerClients(newValue);
        });

        filtrerClients("");
        if (!clientsFiltres.isEmpty()) {
            clientListView.getSelectionModel().selectFirst();
        }
    }

    private void filtrerClients(String texteRecherche) {
        clientsFiltres.clear();

        if (texteRecherche == null || texteRecherche.trim().isEmpty()) {
            clientsFiltres.addAll(DataManager.getClients());
        } else {
            String recherche = texteRecherche.toLowerCase().trim();
            DataManager.getClients().stream()
                    .filter(client -> {
                        String nom = "";
                        String prenom = "";

                        if (client instanceof ClientParticulier) {
                            nom = ((ClientParticulier) client).getNom();
                            prenom = ((ClientParticulier) client).getPrenom();
                        } else if (client instanceof ClientEntreprise) {
                            nom = ((ClientEntreprise) client).getNom();
                            prenom = ((ClientEntreprise) client).getPrenom();
                        } else if (client instanceof ClientEtablissementPublic) {
                            nom = ((ClientEtablissementPublic) client).getNom();
                            prenom = "";
                        }

                        return (nom != null && nom.toLowerCase().contains(recherche)) ||
                                (prenom != null && prenom.toLowerCase().contains(recherche)) ||
                                (client.getEmail() != null && client.getEmail().toLowerCase().contains(recherche)) ||
                                (client.getAdresse() != null && client.getAdresse().getCommune().getNom().toLowerCase().contains(recherche));
                    })
                    .forEach(clientsFiltres::add);
        }
    }

    private void afficherDetailsClient(Client client) {
        if (client == null) {
            nomLabel.setText("-");
            prenomLabel.setText("-");
            emailLabel.setText("-");
            telephoneLabel.setText("-");
            adresseLabel.setText("-");
            villeLabel.setText("-");
            dateCreationLabel.setText("-");
            commandesListView.getItems().clear();
        } else {
            String nom = "";
            String prenom = "";

            if (client instanceof ClientParticulier) {
                ClientParticulier cp = (ClientParticulier) client;
                nom = cp.getNom();
                prenom = cp.getPrenom();
            } else if (client instanceof ClientEntreprise) {
                ClientEntreprise ce = (ClientEntreprise) client;
                nom = ce.getNom();
                prenom = ce.getPrenom();
            } else if (client instanceof ClientEtablissementPublic) {
                ClientEtablissementPublic cep = (ClientEtablissementPublic) client;
                nom = cep.getNom();
                prenom = "";
            }

            nomLabel.setText(nom != null ? nom : "-");
            prenomLabel.setText(prenom != null ? prenom : "-");
            emailLabel.setText(client.getEmail() != null ? client.getEmail() : "-");
            telephoneLabel.setText(client.getTelephone() != null ? client.getTelephone() : "-");

            if (client.getAdresse() != null) {
                adresseLabel.setText(client.getAdresse().getNumero() + " " + client.getAdresse().getVoie());
                villeLabel.setText(client.getAdresse().getCommune().getDepartement() + " " +
                        client.getAdresse().getCommune().getNom());
            } else {
                adresseLabel.setText("-");
                villeLabel.setText("-");
            }

            dateCreationLabel.setText(client.getDateInscription() != null ?
                    client.getDateInscription().toString() : "-");

        }
    }

    private void mettreAJourBoutons(boolean clientSelectionne) {
        modifierBtn.setDisable(!clientSelectionne);
        supprimerBtn.setDisable(!clientSelectionne);
    }

    @FXML
    private void handleRetour() {
        Stage stage = (Stage) retourBtn.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void handleRechercher() {
        filtrerClients(rechercheField.getText());
    }

    @FXML
    private void handleAjouter() {
        ouvrirFenetreClientForm(null);
    }

    @FXML
    private void handleModifier() {
        Client clientSelectionne = clientListView.getSelectionModel().getSelectedItem();
        if (clientSelectionne != null) {
            ouvrirFenetreClientForm(clientSelectionne);
        }
    }

    @FXML
    private void handleSupprimer() {
        Client clientSelectionne = clientListView.getSelectionModel().getSelectedItem();
        if (clientSelectionne == null) return;

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer le client ?");

        String nomClient = "";
        if (clientSelectionne instanceof ClientParticulier) {
            ClientParticulier cp = (ClientParticulier) clientSelectionne;
            nomClient = cp.getPrenom() + " " + cp.getNom();
        } else if (clientSelectionne instanceof ClientEntreprise) {
            ClientEntreprise ce = (ClientEntreprise) clientSelectionne;
            nomClient = ce.getPrenom() + " " + ce.getNom();
        } else if (clientSelectionne instanceof ClientEtablissementPublic) {
            ClientEtablissementPublic cep = (ClientEtablissementPublic) clientSelectionne;
            nomClient = cep.getNom();
        }

        confirmation.setContentText("Êtes-vous sûr de vouloir supprimer le client :\n" + nomClient + " ?");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                DataManager.getClients().remove(clientSelectionne);
                filtrerClients(rechercheField.getText());
            }
        });
    }

    @FXML
    private void handleActualiser() {
        filtrerClients(rechercheField.getText());
    }

    @FXML
    private void handleExporter() {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Export");
        info.setHeaderText("Fonctionnalité à venir");
        info.setContentText("L'export des données sera disponible prochainement.");
        info.showAndWait();
    }

    private void ouvrirFenetreClientForm(Client clientAModifier) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ClientForm.fxml"));
            Parent root = loader.load();

            ClientFormController controller = loader.getController();
            controller.setParentController(this);

            if (clientAModifier != null) {
                controller.initialiserPourModification(clientAModifier);
            }

            Stage stage = new Stage();
            stage.setTitle(clientAModifier == null ? "Ajouter un client" : "Modifier le client");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.showAndWait();

        } catch (IOException e) {
            afficherErreur("Erreur interface", "Impossible d'ouvrir la fenêtre : " + e.getMessage());
        }
    }

    /**
     * Ajouter client.
     *
     * @param nouveauClient the nouveau client
     */
    public void ajouterClient(Client nouveauClient) {
        if (nouveauClient.getCode() == 0) {
            int maxCode = DataManager.getClients().stream().mapToInt(Client::getCode).max().orElse(0);
            nouveauClient.setCode(maxCode + 1);
        }

        if (nouveauClient.getDateInscription() == null) {
            nouveauClient.setDateInscription(new Date());
        }

        DataManager.getClients().add(nouveauClient);
        filtrerClients(rechercheField.getText());
        clientListView.getSelectionModel().select(nouveauClient);
    }

    /**
     * Modifier client.
     *
     * @param clientModifie the client modifie
     */
    public void modifierClient(Client clientModifie) {
        clientListView.refresh();
        afficherDetailsClient(clientModifie);
        filtrerClients(rechercheField.getText());
    }

    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static class ClientListCell extends ListCell<Client> {
        @Override
        protected void updateItem(Client client, boolean empty) {
            super.updateItem(client, empty);

            if (empty || client == null) {
                setText(null);
                setGraphic(null);
            } else {
                String nom = "";
                String prenom = "";

                if (client instanceof ClientParticulier) {
                    ClientParticulier cp = (ClientParticulier) client;
                    nom = cp.getNom();
                    prenom = cp.getPrenom();
                } else if (client instanceof ClientEntreprise) {
                    ClientEntreprise ce = (ClientEntreprise) client;
                    nom = ce.getNom();
                    prenom = ce.getPrenom();
                } else if (client instanceof ClientEtablissementPublic) {
                    ClientEtablissementPublic cep = (ClientEtablissementPublic) client;
                    nom = cep.getNom();
                    prenom = "";
                }

                String texte = String.format("%s %s\n%s - %s",
                        prenom != null ? prenom : "",
                        nom != null ? nom : "",
                        client.getEmail() != null ? client.getEmail() : "",
                        client.getAdresse() != null ? client.getAdresse().getCommune().getNom() : ""
                );
                setText(texte);
            }
        }
    }
}