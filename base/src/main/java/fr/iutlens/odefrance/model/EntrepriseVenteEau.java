package fr.iutlens.odefrance.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * The type Entreprise vente eau.
 */
public class EntrepriseVenteEau {

    private StockGlobal stockGlobal = new StockGlobal(); // initialisé pour éviter les null
    private ObservableList<Client> clients = FXCollections.observableArrayList();

    /**
     * Ajouter client.
     *
     * @param client the client
     */
    public void ajouterClient(Client client) {
        clients.add(client);
    }

    /**
     * Gets clients.
     *
     * @return the clients
     */
    public ObservableList<Client> getClients() {
        return clients;
    }

    /**
     * Ajouter stock eau.
     *
     * @param stock the stock
     */
    public void ajouterStockEau(StockEau stock) {
        stockGlobal.addStockEau(stock);
    }

    /**
     * Vendre eau.
     *
     * @param categorie the categorie
     * @param entrepot  the entrepot
     * @param quantite  the quantite
     */
    public void vendreEau(Categorie categorie, Entrepot entrepot, int quantite) {
        int index = stockGlobal.getIndex(categorie, entrepot);
        if (index >= 0) {
            stockGlobal.diminuerQuantite(index, quantite);
        } else {
            throw new IllegalArgumentException("Stock introuvable pour cette catégorie et cet entrepôt");
        }
    }

    /**
     * Gets stock global.
     *
     * @return the stock global
     */
    public StockGlobal getStockGlobal() {
        return stockGlobal;
    }

}
