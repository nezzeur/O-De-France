package fr.iutlens.odefrance.model;

/**
 * The enum Type client.
 */
public enum TypeClient {

    /**
     * Particulier type client.
     */
    PARTICULIER("Particulier"),
    /**
     * Entreprise type client.
     */
    ENTREPRISE("Entreprise"),
    /**
     * The Etablissement public.
     */
    ETABLISSEMENT_PUBLIC("Établissement public");
    private final String val;


    TypeClient(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return val;
    }
}
