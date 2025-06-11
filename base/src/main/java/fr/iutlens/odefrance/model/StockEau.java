package fr.iutlens.odefrance.model;

import java.util.Comparator;
import java.util.Objects;

/**
 * The type Stock eau.
 */
public class StockEau {
    private Categorie categorie;
    private Entrepot entrepot;
    /**
     * Le nombre de caisses de bouteilles.
     */
    private int quantite;

    /**
     * Instantiates a new Stock eau.
     *
     * @param categorie the categorie
     * @param entrepot  the entrepot
     * @param quantite  the quantite
     */
    public StockEau(Categorie categorie, Entrepot entrepot, int quantite) {
        this.categorie = categorie;
        this.entrepot = entrepot;
        this.setQuantite(quantite); // Utilise setQuantite pour la validation
    }

    /**
     * Delta quantity.
     *
     * @param quantite the quantite
     */
    public void deltaQuantity(int quantite) {
        int nouvelleQuantite = this.quantite + quantite;
        this.setQuantite(nouvelleQuantite); // Utilise setQuantite pour la validation
    }

    /**
     * Sets quantite.
     *
     * @param quantite the quantite
     */
    public void setQuantite(int quantite) {
        if (quantite < 0) {
            throw new IllegalArgumentException("La quantité ne peut pas être négative");
        }
        this.quantite = quantite;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StockEau stockEau)) return false;
        return categorie == stockEau.categorie && Objects.equals(entrepot, stockEau.entrepot);
    }

    @Override
    public int hashCode() {
        return Objects.hash(categorie, entrepot);
    }

    /**
     * Gets categorie.
     *
     * @return the categorie
     */
    public Categorie getCategorie() {
        return categorie;
    }

    /**
     * Gets entrepot.
     *
     * @return the entrepot
     */
    public Entrepot getEntrepot() {
        return entrepot;
    }

    /**
     * Gets quantite.
     *
     * @return the quantite
     */
    public int getQuantite() {
        return quantite;
    }


    /**
     * The constant QuantityComparator.
     */
    public static Comparator<StockEau> QuantityComparator = new Comparator<StockEau>() {
        @Override
        public int compare(StockEau o1, StockEau o2) {
            return o1.quantite - o2.quantite;
        }
    };

    @Override
    public String toString() {
        return "StockEau{" +
                "categorie=" + categorie +
                ", entrepot=" + entrepot +
                ", quantite=" + quantite +
                '}';
    }
}
