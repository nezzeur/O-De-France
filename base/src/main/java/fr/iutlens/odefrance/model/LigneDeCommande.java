package fr.iutlens.odefrance.model;

import java.util.Objects;

public class LigneDeCommande {
    private final Eau eau;
    private final int quantite;

    public LigneDeCommande(Eau eau, int quantite) {
        this.eau = eau;
        this.quantite = quantite;
    }

    public Eau getEau() {
        return eau;
    }

    public int getQuantite() {
        return quantite;
    }

    /**
     * Calcule le montant total de la ligne (prix * quantité)
     * @return Le montant total de la ligne
     */
    public double getMontantTotal() {
        return eau.getPrix() * quantite;
    }

    /**
     * Vérifie si la ligne concerne une eau spécifique
     * @param eau L'eau à comparer
     * @return true si c'est la même eau, false sinon
     */
    public boolean isForEau(Eau eau) {
        return this.eau.equals(eau);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LigneDeCommande that = (LigneDeCommande) o;
        return quantite == that.quantite && Objects.equals(eau, that.eau);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eau, quantite);
    }

    @Override
    public String toString() {
        return "LigneDeCommande{" +
                "eau=" + eau +
                ", quantite=" + quantite +
                '}';
    }
}