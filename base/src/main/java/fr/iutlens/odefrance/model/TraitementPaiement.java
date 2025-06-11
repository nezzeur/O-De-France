package fr.iutlens.odefrance.model;

public interface TraitementPaiement {
    void executePaiement(Paiement p);
    void remboursement(Paiement p);
}
