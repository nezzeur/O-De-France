package fr.iutlens.odefrance.model;

/**
 * The type Carte bancaire.
 */
public abstract class CarteBancaire extends MethodePaiement {
    private String type;
    private String numero;

    /**
     * Instantiates a new Carte bancaire.
     *
     * @param type   the type
     * @param numero the numero
     */
    public CarteBancaire(String type, String numero) {
        this.type = type;
        this.numero = numero;
    }

    /**
     * Effectuer paiement boolean.
     *
     * @param montant the montant
     * @return the boolean
     */
    public boolean effectuerPaiement(double montant) {
        // Logique fictive
        return true;
    }
}
