package fr.iutlens.odefrance.model;


import static fr.iutlens.odefrance.model.TypeClient.PARTICULIER;

/**
 * The type Client particulier.
 */
public class ClientParticulier extends Client {
    private String nom;
    private String prenom;
    private int solde;

    private final TypeClient typeClient = PARTICULIER;


    @Override
    public void ajoutPointsFidelite(double achat) {
        int nbTranches = Double.valueOf(achat).intValue() / 100;
        pointsFidelite += nbTranches * 10;
    }

    @Override
    public String getTypeClient() {
        return typeClient.toString();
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
     * Gets prenom.
     *
     * @return the prenom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Sets prenom.
     *
     * @param prenom the prenom
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Gets solde.
     *
     * @return the solde
     */
    public int getSolde() {
        return solde;
    }

    /**
     * Crediter solde.
     *
     * @param montant the montant
     */
    public void crediterSolde(int montant) {
        this.solde += montant;
    }

    /**
     * Debiter solde.
     *
     * @param montant the montant
     */
    public void debiterSolde(int montant) {
        this.solde -= montant;
    }

    @Override
    public String toString() {
        return "ClientParticulier{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", code=" + code +
                ", dateInscription=" + dateInscription +
                ", adresse=" + adresse +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", pointsFidelite=" + pointsFidelite +
                '}';
    }
}
