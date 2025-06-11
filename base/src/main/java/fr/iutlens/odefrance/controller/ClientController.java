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
import java.time.LocalDate;
import java.util.Date;
import java.util.ResourceBundle;

public class ClientController implements Initializable {

    // Composants FXML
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

    private ObservableList<Client> clients = FXCollections.observableArrayList();
    private ObservableList<Client> clientsFiltres = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initialiserDonneesTest();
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

    private void initialiserDonneesTest() {
        Commune communeLens = new Commune("62300", "Lens", "Pas-de-Calais");
        Commune communeArras = new Commune("62000", "Arras", "Pas-de-Calais");
        Commune communeLille = new Commune("59000", "Lille", "Nord");

        Adresse adresse1 = new Adresse(15, "Rue de la Paix", communeLens);
        Adresse adresse2 = new Adresse(23, "Avenue Victor Hugo", communeArras);
        Adresse adresse3 = new Adresse(8, "Boulevard Carnot", communeLille);

        // Client Particulier
        ClientParticulier particulier = new ClientParticulier();
        particulier.setCode(1);
        particulier.setNom("Dupont");
        particulier.setPrenom("Pierre");
        particulier.setEmail("pierre.dupont@email.com");
        particulier.setTelephone("03.21.12.34.56");
        particulier.setAdresse(adresse1);
        particulier.setDateInscription(new Date());
        clients.add(particulier);

        // Client Entreprise
        ClientEntreprise entreprise = new ClientEntreprise();
        entreprise.setCode(2);
        entreprise.setNom("SARL TechSolutions");
        entreprise.setPrenom("M. Directeur");
        entreprise.setEmail("contact@techsolutions.fr");
        entreprise.setTelephone("03.21.65.43.21");
        entreprise.setAdresse(adresse2);
        entreprise.setDateInscription(new Date());
        clients.add(entreprise);

        // Client Établissement Public
        ClientEtablissementPublic etablissement = new ClientEtablissementPublic();
        etablissement.setCode(3);
        etablissement.setNom("Hôpital de Lens");
        etablissement.setType(TypeEtablissement.EPSCT);
        etablissement.setEmail("contact@hopital-lens.fr");
        etablissement.setTelephone("03.20.98.76.54");
        etablissement.setAdresse(adresse3);
        etablissement.setDateInscription(new Date());
        clients.add(etablissement);
    }

    private void filtrerClients(String texteRecherche) {
        clientsFiltres.clear();

        if (texteRecherche == null || texteRecherche.trim().isEmpty()) {
            clientsFiltres.addAll(clients);
        } else {
            String recherche = texteRecherche.toLowerCase().trim();
            clients.stream()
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

            // Commandes simulées
            ObservableList<String> commandesSimulees = FXCollections.observableArrayList();
            commandesSimulees.add("Commande #001 - 50 caisses eau plate - 15/11/2024");
            commandesSimulees.add("Commande #005 - 25 caisses eau gazeuse - 28/11/2024");
            commandesListView.setItems(commandesSimulees);
        }
    }

    private void mettreAJourBoutons(boolean clientSelectionne) {
        modifierBtn.setDisable(!clientSelectionne);
        supprimerBtn.setDisable(!clientSelectionne);
    }

    // Handlers d'événements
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
                clients.remove(clientSelectionne);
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

    public void ajouterClient(Client nouveauClient) {
        // Générer un nouveau code si nécessaire
        if (nouveauClient.getCode() == 0) {
            int maxCode = clients.stream().mapToInt(Client::getCode).max().orElse(0);
            nouveauClient.setCode(maxCode + 1);
        }

        // Définir la date d'inscription si elle n'est pas définie
        if (nouveauClient.getDateInscription() == null) {
            nouveauClient.setDateInscription(new Date());
        }

        clients.add(nouveauClient);
        filtrerClients(rechercheField.getText());
        clientListView.getSelectionModel().select(nouveauClient);
    }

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