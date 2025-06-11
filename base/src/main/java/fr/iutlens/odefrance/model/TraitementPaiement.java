package fr.iutlens.odefrance.model;

/**
 * The interface Traitement paiement.
 */
public interface TraitementPaiement {
    /**
     * Execute paiement.
     *
     * @param p the p
     */
    void executePaiement(Paiement p);

    /**
     * Remboursement.
     *
     * @param p the p
     */
    void remboursement(Paiement p);
}
