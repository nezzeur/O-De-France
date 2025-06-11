package fr.iutlens.odefrance.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class EntrepriseVenteEau {

    private StockGlobal stockGlobal = new StockGlobal(); // initialisé pour éviter les null
    private ObservableList<Client> clients = FXCollections.observableArrayList();

    public void ajouterClient(Client client) {
        clients.add(client);
    }

    public ObservableList<Client> getClients() {
        return clients;
    }

    public void ajouterStockEau(StockEau stock) {
        stockGlobal.addStockEau(stock);
    }

    public void vendreEau(Categorie categorie, Entrepot entrepot, int quantite) {
        int index = stockGlobal.getIndex(categorie, entrepot);
        if (index >= 0) {
            stockGlobal.diminuerQuantite(index, quantite);
        } else {
            throw new IllegalArgumentException("Stock introuvable pour cette catégorie et cet entrepôt");
        }
    }

    public StockGlobal getStockGlobal() {
        return stockGlobal;
    }

}
