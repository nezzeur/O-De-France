package fr.iutlens.odefrance.model;

/**
 * The type Paiement simple.
 */
public class PaiementSimple extends Paiement implements TraitementPaiement {
    @Override
    public void executePaiement(Paiement p) {
        if (p != null && p.getMethodePaiement() != null) {
            p.getMethodePaiement().payer(p.getMontant());
        }
    }

    @Override
    public void remboursement(Paiement p) {
        if (p != null && p.getMethodePaiement() != null) {
            p.getMethodePaiement().rembourser(p.getMontant());
        }
    }
}