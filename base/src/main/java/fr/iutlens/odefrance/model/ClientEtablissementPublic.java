package fr.iutlens.odefrance.model;

import java.util.Date;

import static fr.iutlens.odefrance.model.TypeClient.ETABLISSEMENT_PUBLIC;

/**
 * The type Client etablissement public.
 */
public class ClientEtablissementPublic extends Client {
    private String nom;
    private TypeEtablissement type;
    private final TypeClient typeClient = ETABLISSEMENT_PUBLIC;
    private static int nextCode = 1;
    private int solde;


    private static int generateNextCode() {
        return nextCode++;
    }

    @Override
    public void ajoutPointsFidelite(double achat) {
        int nbTranches = Double.valueOf(achat).intValue() / 500;
        pointsFidelite += nbTranches * 10;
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
     * Gets type.
     *
     * @return the type
     */
    public TypeEtablissement getType() {
        return type;
    }

    /**
     * Sets type.
     *
     * @param type the type
     */
    public void setType(TypeEtablissement type) {
        this.type = type;
    }

    @Override
    public String getTypeClient() {
        return typeClient.toString();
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
        return "ClientEtablissementPublic{" +
                "nom='" + nom + '\'' +
                ", type=" + type +
                ", code=" + code +
                ", dateInscription=" + dateInscription +
                ", adresse=" + adresse +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", pointsFidelite=" + pointsFidelite +
                '}';
    }
}