package fr.iutlens.odefrance.model;

import java.util.Date;

import static fr.iutlens.odefrance.model.TypeClient.ETABLISSEMENT_PUBLIC;

public class ClientEtablissementPublic extends Client {
    private String nom;
    private TypeEtablissement type;
    private final TypeClient typeClient = ETABLISSEMENT_PUBLIC;
    private static int nextCode = 1;


    private static int generateNextCode() {
        return nextCode++;
    }

    @Override
    public void ajoutPointsFidelite(double achat) {
        int nbTranches = Double.valueOf(achat).intValue() / 500;
        pointsFidelite += nbTranches * 10;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public TypeEtablissement getType() {
        return type;
    }

    public void setType(TypeEtablissement type) {
        this.type = type;
    }

    @Override
    public String getTypeClient() {
        return typeClient.toString();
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