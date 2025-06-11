package fr.iutlens.odefrance.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Classe gérant l'ensemble des stocks d'eau de l'entreprise.
 * Utilise une ObservableList pour être compatible avec JavaFX.
 */
public class StockGlobal {
    private final ObservableList<StockEau> stocks;

    /**
     * Constructeur initialisant la liste observable des stocks.
     */
    public StockGlobal() {
        stocks = FXCollections.observableArrayList();
    }

    /**
     * Ajoute un stock d'eau ou augmente la quantité si le stock existe déjà.
     *
     * @param stock Le stock d'eau à ajouter
     */
    public void addStockEau(StockEau stock) {
        int index = stocks.indexOf(stock);
        if (index >= 0) {
            try {
                stocks.get(index).deltaQuantity(stock.getQuantite());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("La quantité résultante ne peut pas être négative");
            }
        } else {
            stocks.add(stock);
        }
    }

    /**
     * Diminuer quantite.
     *
     * @param index    the index
     * @param quantite the quantite
     */
    public void diminuerQuantite(int index, int quantite) {
        if (index < 0 || index >= stocks.size()) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }
        try {
            stocks.get(index).deltaQuantity(-quantite);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Quantité insuffisante en stock ou quantité négative résultante");
        }
    }

    /**
     * Diminuer quantite.
     *
     * @param stock    the stock
     * @param quantite the quantite
     */
    public void diminuerQuantite(StockEau stock, int quantite) {
        int index = stocks.indexOf(stock);
        if (index == -1) {
            throw new IllegalArgumentException("Stock non trouvé");
        }
        try {
            stocks.get(index).deltaQuantity(-quantite);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Quantité insuffisante en stock ou quantité négative résultante");
        }
    }

    /**
     * Diminue la quantité d'un stock à partir de son indice.
     * @param index L'indice du stock dans la liste
     * @param quantite La quantité à soustraire
     * @throws IndexOutOfBoundsException si l'indice est invalide
     * @throws IllegalArgumentException si la quantité demandée est supérieure au stock disponible
     */


    /**
     * Trie les stocks par quantité croissante.
     */
    public void triQuantite() {
        stocks.sort(StockEau.QuantityComparator);
    }

    /**
     * Trouve l'indice d'un stock selon sa catégorie et son entrepôt.
     *
     * @param categorie La catégorie d'eau
     * @param entrepot  L'entrepôt
     * @return L 'indice du stock ou -1 si non trouvé
     */
    public  int getIndex(Categorie categorie, Entrepot entrepot) {
        for (int i = 0; i < stocks.size(); i++) {
            StockEau stock = stocks.get(i);
            if (stock.getCategorie() == categorie && stock.getEntrepot().equals(entrepot)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Diminue la quantité d'un stock spécifique.
     * @param stock Le stock dont on veut diminuer la quantité (doit correspondre à un stock existant)
     * @param quantite La quantité à soustraire
     * @throws IllegalArgumentException si le stock n'existe pas ou si la quantité est insuffisante
     */


    /**
     * Retourne la liste observable des stocks.
     *
     * @return La liste des stocks
     */
    public ObservableList<StockEau> getStocks() {
        return stocks;
    }

    @Override
    public String toString() {
        return "StockGlobal{" +
                "stocks=" + stocks +
                '}';
    }
}