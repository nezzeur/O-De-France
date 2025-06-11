package fr.iutlens.odefrance.model;

import java.util.Objects;

/**
 * The type Entrepot.
 */
public class Entrepot {
    private int code;
    private String nom;
    private Adresse adresse;

    /**
     * Instantiates a new Entrepot.
     *
     * @param code    the code
     * @param nom     the nom
     * @param adresse the adresse
     */
    public Entrepot(int code, String nom, Adresse adresse) {
        this.code = code;
        this.nom = nom;
        this.adresse = adresse;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public int getCode() {
        return code;
    }

    /**
     * Gets nom.
     *
     * @return the nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Sets nom.
     *
     * @param nom the nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Gets adresse.
     *
     * @return the adresse
     */
    public Adresse getAdresse() {
        return adresse;
    }

    /**
     * Sets adresse.
     *
     * @param adresse the adresse
     */
    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Entrepot entrepot)) return false;
        return getCode() == entrepot.getCode();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCode());
    }

    @Override
    public String toString() {
        return "Entrepot{" +
                "code=" + code +
                ", nom='" + nom + '\'' +
                ", adresse=" + adresse +
                '}';
    }
}
