package fr.iutlens.odefrance.controller;

import fr.iutlens.odefrance.model.*;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Date;
import java.util.ResourceBundle;

/**
 * The type Client form controller.
 */
public class ClientFormController implements Initializable {

    @FXML private Label titleLabel;
    @FXML private ComboBox<String> typeClientCombo;
    @FXML private TextField codeField;
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField emailField;
    @FXML private TextField telephoneField;

    // Champs pour l'adresse
    @FXML private TextField numeroField;
    @FXML private TextField rueField;
    @FXML private TextField codePostalField;
    @FXML private TextField villeField;
    @FXML private TextField departementField;

    // Champ spécifique pour les établissements publics
    @FXML private ComboBox<TypeEtablissement> typeEtablissementCombo;
    @FXML private Label typeEtablissementLabel;

    @FXML private Button validerBtn;
    @FXML private Button annulerBtn;

    private ClientController parentController;
    private Client clientEnModification;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialiser le ComboBox des types de clients
        typeClientCombo.getItems().addAll("Particulier", "Entreprise", "Établissement Public");
        typeClientCombo.getSelectionModel().selectFirst();

        // Initialiser le ComboBox des types d'établissements
        typeEtablissementCombo.getItems().addAll(TypeEtablissement.values());
        typeEtablissementCombo.getSelectionModel().selectFirst();

        // Masquer les champs spécifiques aux établissements publics par défaut
        typeEtablissementCombo.setVisible(false);
        typeEtablissementLabel.setVisible(false);

        // Listener pour adapter l'interface selon le type de client
        typeClientCombo.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> adapterInterface(newValue)
        );

        // Générer automatiquement un code pour les nouveaux clients
        if (clientEnModification == null) {
            codeField.setText("Auto");
            codeField.setDisable(true);
        }
    }

    private void adapterInterface(String typeClient) {
        if ("Établissement Public".equals(typeClient)) {
            typeEtablissementCombo.setVisible(true);
            typeEtablissementLabel.setVisible(true);
            prenomField.setVisible(false);
            prenomField.getParent().lookup(".label").setVisible(false);
        } else {
            typeEtablissementCombo.setVisible(false);
            typeEtablissementLabel.setVisible(false);
            prenomField.setVisible(true);
            if (prenomField.getParent().lookup(".label") != null) {
                prenomField.getParent().lookup(".label").setVisible(true);
            }
        }
    }

    /**
     * Sets parent controller.
     *
     * @param parentController the parent controller
     */
    public void setParentController(ClientController parentController) {
        this.parentController = parentController;
    }

    /**
     * Initialiser pour modification.
     *
     * @param client the client
     */
    public void initialiserPourModification(Client client) {
        this.clientEnModification = client;
        titleLabel.setText("Modifier le client");

        // Remplir les champs communs
        codeField.setText(String.valueOf(client.getCode()));
        codeField.setDisable(true);
        emailField.setText(client.getEmail());
        telephoneField.setText(client.getTelephone());

        // Remplir l'adresse si elle existe
        if (client.getAdresse() != null) {
            numeroField.setText(String.valueOf(client.getAdresse().getNumero()));
            rueField.setText(client.getAdresse().getVoie());
            codePostalField.setText(client.getAdresse().getCommune().getDepartement());
            villeField.setText(client.getAdresse().getCommune().getNom());
            departementField.setText(client.getAdresse().getCommune().getDepartement());
        }

        // Remplir les champs spécifiques selon le type
        if (client instanceof ClientParticulier) {
            ClientParticulier cp = (ClientParticulier) client;
            typeClientCombo.setValue("Particulier");
            nomField.setText(cp.getNom());
            prenomField.setText(cp.getPrenom());
        } else if (client instanceof ClientEntreprise) {
            ClientEntreprise ce = (ClientEntreprise) client;
            typeClientCombo.setValue("Entreprise");
            nomField.setText(ce.getNom());
            prenomField.setText(ce.getPrenom());
        } else if (client instanceof ClientEtablissementPublic) {
            ClientEtablissementPublic cep = (ClientEtablissementPublic) client;
            typeClientCombo.setValue("Établissement Public");
            nomField.setText(cep.getNom());
            typeEtablissementCombo.setValue(cep.getType());
        }

        adapterInterface(typeClientCombo.getValue());
    }

    @FXML
    private void handleValider() {
        try {
            // Validation des champs obligatoires
            if (!validerChamps()) {
                return;
            }

            Client client;
            String type = typeClientCombo.getValue();

            if (clientEnModification != null) {
                // Modification d'un client existant
                client = clientEnModification;
                mettreAJourClient(client, type);
            } else {
                // Création d'un nouveau client
                client = creerNouveauClient(type);
            }

            // Créer et définir l'adresse
            Commune commune = new Commune(
                    codePostalField.getText().trim(),
                    villeField.getText().trim(),
                    departementField.getText().trim()
            );

            Adresse adresse = new Adresse(
                    Integer.parseInt(numeroField.getText().trim()),
                    rueField.getText().trim(),
                    commune
            );

            client.setAdresse(adresse);
            client.setEmail(emailField.getText().trim());
            client.setTelephone(telephoneField.getText().trim());

            // Appeler la méthode appropriée du contrôleur parent
            if (clientEnModification != null) {
                parentController.modifierClient(client);
            } else {
                parentController.ajouterClient(client);
            }

            fermerFenetre();

        } catch (NumberFormatException e) {
            afficherErreur("Erreur de saisie", "Le numéro de rue doit être un nombre valide.");
        } catch (Exception e) {
            afficherErreur("Erreur", "Une erreur est survenue : " + e.getMessage());
        }
    }

    private boolean validerChamps() {
        StringBuilder erreurs = new StringBuilder();

        if (nomField.getText().trim().isEmpty()) {
            erreurs.append("- Le nom est obligatoire\n");
        }

        if (!"Établissement Public".equals(typeClientCombo.getValue()) &&
                prenomField.getText().trim().isEmpty()) {
            erreurs.append("- Le prénom est obligatoire\n");
        }

        if (emailField.getText().trim().isEmpty()) {
            erreurs.append("- L'email est obligatoire\n");
        } else if (!emailField.getText().contains("@")) {
            erreurs.append("- L'email doit contenir un @\n");
        }

        if (numeroField.getText().trim().isEmpty()) {
            erreurs.append("- Le numéro de rue est obligatoire\n");
        }

        if (rueField.getText().trim().isEmpty()) {
            erreurs.append("- La rue est obligatoire\n");
        }

        if (codePostalField.getText().trim().isEmpty()) {
            erreurs.append("- Le code postal est obligatoire\n");
        }

        if (villeField.getText().trim().isEmpty()) {
            erreurs.append("- La ville est obligatoire\n");
        }

        if (departementField.getText().trim().isEmpty()) {
            erreurs.append("- Le département est obligatoire\n");
        }

        try {
            Integer.parseInt(numeroField.getText().trim());
        } catch (NumberFormatException e) {
            erreurs.append("- Le numéro de rue doit être un nombre\n");
        }

        if (erreurs.length() > 0) {
            afficherErreur("Erreurs de validation", erreurs.toString());
            return false;
        }

        return true;
    }

    private Client creerNouveauClient(String type) {
        Client client;

        switch (type) {
            case "Particulier":
                ClientParticulier particulier = new ClientParticulier();
                particulier.setNom(nomField.getText().trim());
                particulier.setPrenom(prenomField.getText().trim());
                client = particulier;
                break;

            case "Entreprise":
                ClientEntreprise entreprise = new ClientEntreprise();
                entreprise.setNom(nomField.getText().trim());
                entreprise.setPrenom(prenomField.getText().trim());
                client = entreprise;
                break;

            case "Établissement Public":
                ClientEtablissementPublic etablissement = new ClientEtablissementPublic();
                etablissement.setNom(nomField.getText().trim());
                etablissement.setType(typeEtablissementCombo.getValue());
                client = etablissement;
                break;

            default:
                throw new IllegalArgumentException("Type de client inconnu : " + type);
        }

        client.setDateInscription(new Date());
        return client;
    }

    private void mettreAJourClient(Client client, String type) {
        if (client instanceof ClientParticulier && "Particulier".equals(type)) {
            ClientParticulier cp = (ClientParticulier) client;
            cp.setNom(nomField.getText().trim());
            cp.setPrenom(prenomField.getText().trim());
        } else if (client instanceof ClientEntreprise && "Entreprise".equals(type)) {
            ClientEntreprise ce = (ClientEntreprise) client;
            ce.setNom(nomField.getText().trim());
            ce.setPrenom(prenomField.getText().trim());
        } else if (client instanceof ClientEtablissementPublic && "Établissement Public".equals(type)) {
            ClientEtablissementPublic cep = (ClientEtablissementPublic) client;
            cep.setNom(nomField.getText().trim());
            cep.setType(typeEtablissementCombo.getValue());
        } else {
            throw new IllegalStateException("Incompatibilité entre le type de client et le type sélectionné");
        }
    }

    @FXML
    private void handleAnnuler() {
        fermerFenetre();
    }

    private void fermerFenetre() {
        Stage stage = (Stage) nomField.getScene().getWindow();
        stage.close();
    }

    private void afficherErreur(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}