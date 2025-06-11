package fr.iutlens.odefrance.model;

import java.util.Objects;

/**
 * The type Adresse.
 */
public class Adresse {
    private int numero;
    private String voie;
    private Commune commune;

    /**
     * Instantiates a new Adresse.
     *
     * @param numero  the numero
     * @param voie    the voie
     * @param commune the commune
     */
    public Adresse(int numero, String voie, Commune commune) {
        this.numero = numero;
        this.voie = voie;
        this.commune = commune;
    }

    /**
     * Gets numero.
     *
     * @return the numero
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Sets numero.
     *
     * @param numero the numero
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /**
     * Gets voie.
     *
     * @return the voie
     */
    public String getVoie() {
        return voie;
    }

    /**
     * Sets voie.
     *
     * @param voie the voie
     */
    public void setVoie(String voie) {
        this.voie = voie;
    }

    /**
     * Gets commune.
     *
     * @return the commune
     */
    public Commune getCommune() {
        return commune;
    }

    /**
     * Sets commune.
     *
     * @param commune the commune
     */
    public void setCommune(Commune commune) {
        this.commune = commune;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Adresse adresse)) return false;
        return getNumero() == adresse.getNumero() && Objects.equals(getVoie(), adresse.getVoie()) && Objects.equals(getCommune(), adresse.getCommune());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNumero(), getVoie(), getCommune());
    }

    @Override
    public String toString() {
        return "Adresse{" +
                "numero=" + numero +
                ", voie='" + voie + '\'' +
                ", commune=" + commune +
                '}';
    }
}
