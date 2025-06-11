package fr.iutlens.odefrance.model;

import java.util.Date;
import java.util.Objects;

/**
 * The type Client.
 */
public abstract class Client {
    /**
     * The Code.
     */
    protected int code;
    /**
     * The Date inscription.
     */
    protected Date dateInscription;
    /**
     * The Adresse.
     */
    protected Adresse adresse;
    /**
     * The Telephone.
     */
    protected String telephone;
    /**
     * The Email.
     */
    protected String email;
    /**
     * The Points fidelite.
     */
    protected int pointsFidelite;

    /**
     * Ajout points fidelite.
     *
     * @param achat the achat
     */
    public abstract void ajoutPointsFidelite(double achat);

    /**
     * Gets type client.
     *
     * @return the type client
     */
    public abstract String getTypeClient();

    /**
     * Gets code.
     *
     * @return the code
     */
    public int getCode() {
        return code;
    }

    /**
     * Gets date inscription.
     *
     * @return the date inscription
     */
    public Date getDateInscription() {
        return dateInscription;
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
     * Gets telephone.
     *
     * @return the telephone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Gets email.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets points fidelite.
     *
     * @return the points fidelite
     */
    public int getPointsFidelite() {
        return pointsFidelite;
    }

    /**
     * Sets adresse.
     *
     * @param adresse the adresse
     */
    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    /**
     * Sets telephone.
     *
     * @param telephone the telephone
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Sets email.
     *
     * @param email the email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets code.
     *
     * @param code the code
     */
    public void setCode(int code) {
        this.code = code;
    }

    /**
     * Sets date inscription.
     *
     * @param dateInscription the date inscription
     */
    public void setDateInscription(Date dateInscription) {
        this.dateInscription = dateInscription;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Client client)) return false;
        return getCode() == client.getCode();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCode());
    }
}