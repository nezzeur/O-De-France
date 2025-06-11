package fr.iutlens.odefrance.model;

import java.util.Objects;

/**
 * The type Eau.
 */
public class Eau {
    private int id;
    private String marque;
    private String categorie;
    private double prix;

    private static int nextId = 0;

    /**
     * Instantiates a new Eau.
     *
     * @param marque    the marque
     * @param categorie the categorie
     * @param prix      the prix
     */
    public Eau(String marque, String categorie, double prix) {
        this.id = nextId++;
        this.marque = marque;
        this.categorie = categorie;
        this.prix = prix;
    }

    /**
     * Gets marque.
     *
     * @return the marque
     */
    public String getMarque() {
        return marque;
    }

    /**
     * Sets marque.
     *
     * @param marque the marque
     */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /**
     * Gets categorie.
     *
     * @return the categorie
     */
    public String getCategorie() {
        return categorie;
    }

    /**
     * Sets categorie.
     *
     * @param categorie the categorie
     */
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    /**
     * Gets prix.
     *
     * @return the prix
     */
    public double getPrix() {
        return prix;
    }

    /**
     * Sets prix.
     *
     * @param prix the prix
     */
    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Eau eau)) return false;
        return id == eau.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Eau{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", categorie='" + categorie + '\'' +
                ", prix=" + prix +
                '}';
    }
}
