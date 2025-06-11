package fr.iutlens.odefrance.model;

/**
 * The type Paiement.
 */
public class Paiement {
    private double montant;
    private MethodePaiement methodePaiement;

    /**
     * Instantiates a new Paiement.
     */
// Default constructor
    public Paiement() {}

    /**
     * Instantiates a new Paiement.
     *
     * @param montant         the montant
     * @param methodePaiement the methode paiement
     */
// Constructor with parameters
    public Paiement(double montant, MethodePaiement methodePaiement) {
        this.montant = montant;
        this.methodePaiement = methodePaiement;
    }

    /**
     * Gets montant.
     *
     * @return the montant
     */
// Getters and setters
    public double getMontant() {
        return montant;
    }

    /**
     * Sets montant.
     *
     * @param montant the montant
     */
    public void setMontant(double montant) {
        this.montant = montant;
    }

    /**
     * Gets methode paiement.
     *
     * @return the methode paiement
     */
    public MethodePaiement getMethodePaiement() {
        return methodePaiement;
    }

    /**
     * Sets methode paiement.
     *
     * @param methodePaiement the methode paiement
     */
    public void setMethodePaiement(MethodePaiement methodePaiement) {
        this.methodePaiement = methodePaiement;
    }
}