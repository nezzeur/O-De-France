package fr.iutlens.odefrance.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Date;

/**
 * The type Data manager.
 */
public class DataManager {
    private static final ObservableList<Client> clients = FXCollections.observableArrayList();
    private static final ObservableList<Commande> commandes = FXCollections.observableArrayList();

    /**
     * Gets clients.
     *
     * @return the clients
     */
    public static ObservableList<Client> getClients() {
        return clients;
    }

    /**
     * Gets commandes.
     *
     * @return the commandes
     */
    public static ObservableList<Commande> getCommandes() {
        return commandes;
    }

    /**
     * Ajouter client.
     *
     * @param client the client
     */
    public static void ajouterClient(Client client) {
        // Vérifie si le client existe déjà avant d'ajouter
        if (!clientExiste(client)) {
            clients.add(client);
        }
    }

    /**
     * Ajouter commande.
     *
     * @param commande the commande
     */
    public static void ajouterCommande(Commande commande) {
        commandes.add(commande);
    }

    private static boolean clientExiste(Client client) {
        return clients.stream().anyMatch(c -> c.getCode() == client.getCode());
    }

    /**
     * Initialiser donnees test.
     */
    public static void initialiserDonneesTest() {
        // Ne fait rien si des données existent déjà
        if (!clients.isEmpty()) return;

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
        ajouterClient(particulier);

        // Client Entreprise
        ClientEntreprise entreprise = new ClientEntreprise();
        entreprise.setCode(2);
        entreprise.setNom("SARL TechSolutions");
        entreprise.setPrenom("M. Directeur");
        entreprise.setEmail("contact@techsolutions.fr");
        entreprise.setTelephone("03.21.65.43.21");
        entreprise.setAdresse(adresse2);
        entreprise.setDateInscription(new Date());
        ajouterClient(entreprise);

        // Client Établissement Public
        ClientEtablissementPublic etablissement = new ClientEtablissementPublic();
        etablissement.setCode(3);
        etablissement.setNom("Hôpital de Lens");
        etablissement.setType(TypeEtablissement.EPSCT);
        etablissement.setEmail("contact@hopital-lens.fr");
        etablissement.setTelephone("03.20.98.76.54");
        etablissement.setAdresse(adresse3);
        etablissement.setDateInscription(new Date());
        ajouterClient(etablissement);
    }

    /**
     * Reinitialiser donnees.
     */
// Méthode optionnelle pour réinitialiser complètement les données
    public static void reinitialiserDonnees() {
        clients.clear();
        commandes.clear();
        initialiserDonneesTest();
    }
}