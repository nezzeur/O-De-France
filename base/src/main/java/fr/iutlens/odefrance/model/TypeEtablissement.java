package fr.iutlens.odefrance.model;

/**
 * The enum Type etablissement.
 */
public enum TypeEtablissement {
    /**
     * Epic type etablissement.
     */
    EPIC("EPIC"),
    /**
     * Epa type etablissement.
     */
    EPA("EPA"),
    /**
     * Epsct type etablissement.
     */
    EPSCT("EPSCT");

    private final String val;


    TypeEtablissement(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return val;
    }

}
