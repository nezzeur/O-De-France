package fr.iutlens.odefrance.model;

/**
 * The type Methode paiement.
 */
public abstract class MethodePaiement {
    /**
     * Payer.
     *
     * @param montant the montant
     */
    abstract void payer(double montant);

    /**
     * Rembourser.
     *
     * @param montant the montant
     */
    abstract void rembourser(double montant);
}
