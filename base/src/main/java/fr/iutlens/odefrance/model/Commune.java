package fr.iutlens.odefrance.model;

import java.util.Objects;

/**
 * The type Commune.
 */
public class Commune {
    private String code;
    private String nom;
    private String departement;

    /**
     * Instantiates a new Commune.
     *
     * @param code        the code
     * @param nom         the nom
     * @param departement the departement
     */
    public Commune(String code, String nom, String departement) {
        this.code = code;
        this.nom = nom;
        this.departement = departement;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets code.
     *
     * @param code the code
     */
    public void setCode(String code) {
        this.code = code;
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
     * Gets departement.
     *
     * @return the departement
     */
    public String getDepartement() {
        return departement;
    }

    /**
     * Sets departement.
     *
     * @param departement the departement
     */
    public void setDepartement(String departement) {
        this.departement = departement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Commune commune)) return false;
        return Objects.equals(getCode(), commune.getCode()) && Objects.equals(getNom(), commune.getNom()) && Objects.equals(getDepartement(), commune.getDepartement());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCode(), getNom(), getDepartement());
    }

    @Override
    public String toString() {
        return "Commune{" +
                "code='" + code + '\'' +
                ", nom='" + nom + '\'' +
                ", departement='" + departement + '\'' +
                '}';
    }
}
