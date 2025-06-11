package fr.iutlens.odefrance.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Comparator;
import java.util.Date;
import java.util.Objects;

/**
 * The type Commande.
 */
public class Commande implements RemisesPossibles {
    private final int id;
    private static int nextId = 0;
    private final ObservableList<LigneDeCommande> lignesDeCommande;
    private final Client client;
    private final Date dateCommande;

    /**
     * Instantiates a new Commande.
     *
     * @param client the client
     */
    public Commande(Client client) {
        this.id = nextId++;
        this.client = client;
        this.dateCommande = new Date();
        this.lignesDeCommande = FXCollections.observableArrayList();
    }

    @Override
    public double montantDeLaRemise() {
        double pourcentageRemise = 0;
        String typeClient = client.getTypeClient();

        if ("Particulier".equals(typeClient)) {
            pourcentageRemise = Math.min(client.getPointsFidelite() / 1000.0, 0.10);
        } else {
            pourcentageRemise = Math.min(client.getPointsFidelite() / 1000.0, 0.05);
        }

        return montantTotal() * pourcentageRemise;
    }

    /**
     * Montant total double.
     *
     * @return the double
     */
    public double montantTotal() {
        return lignesDeCommande.stream()
                .mapToDouble(LigneDeCommande::getMontantTotal)
                .sum();
    }

    /**
     * Montant double.
     *
     * @return the double
     */
    public double montant() {
        return montantTotal() - montantDeLaRemise();
    }

    @Override
    public int nombreBouteillesGratuites() {
        String typeClient = client.getTypeClient();

        if ("Particulier".equals(typeClient)) {
            return nombreBouteillesGratuites(12);
        } else if ("Établissement public".equals(typeClient)) {
            return nombreBouteillesGratuites(60);
        } else if ("Entreprise".equals(typeClient)) {
            return nombreBouteillesGratuites(120);
        }
        return 0;
    }

    private int nombreBouteillesGratuites(int bloc) {
        return lignesDeCommande.stream()
                .mapToInt(ligne -> ligne.getQuantite() / bloc)
                .sum();
    }

    /**
     * Add ligne commande.
     *
     * @param eau      the eau
     * @param quantite the quantite
     */
    public void addLigneCommande(Eau eau, int quantite) {
        lignesDeCommande.add(new LigneDeCommande(eau, quantite));
    }

    /**
     * Update ligne commande.
     *
     * @param index    the index
     * @param quantite the quantite
     */
    public void updateLigneCommande(int index, int quantite) {
        if (index >= 0 && index < lignesDeCommande.size()) {
            LigneDeCommande ancienneLigne = lignesDeCommande.get(index);
            lignesDeCommande.set(index, new LigneDeCommande(ancienneLigne.getEau(), quantite));
        }
    }

    /**
     * Supprime une ligne de commande
     *
     * @param index L'indice de la ligne à supprimer
     */
    public void removeLigneCommande(int index) {
        if (index >= 0 && index < lignesDeCommande.size()) {
            lignesDeCommande.remove(index);
        }
    }

    /**
     * Calcule le nombre total de bouteilles dans la commande
     *
     * @return Le nombre total de bouteilles
     */
    public int getTotalBouteilles() {
        return lignesDeCommande.stream()
                .mapToInt(LigneDeCommande::getQuantite)
                .sum();
    }

    /**
     * Applique les bouteilles gratuites à la commande
     *
     * @return Le nombre de bouteilles gratuites appliquées
     */
    public int appliquerBouteillesGratuites() {
        int gratuites = nombreBouteillesGratuites();
        if (gratuites > 0) {
            Eau eauGratuite = trouverEauLaMoinsChere();
            addLigneCommande(eauGratuite, -gratuites);
        }
        return gratuites;
    }

    private Eau trouverEauLaMoinsChere() {
        return lignesDeCommande.stream()
                .map(LigneDeCommande::getEau)
                .min(Comparator.comparingDouble(Eau::getPrix))
                .orElseThrow(() -> new IllegalStateException("Aucune eau dans la commande"));
    }

    /**
     * Gets client.
     *
     * @return the client
     */
// Getters
    public Client getClient() {
        return client;
    }

    /**
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Gets date commande.
     *
     * @return the date commande
     */
    public Date getDateCommande() {
        return dateCommande;
    }

    /**
     * Gets lignes de commande.
     *
     * @return the lignes de commande
     */
    public ObservableList<LigneDeCommande> getLignesDeCommande() {
        return lignesDeCommande;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Commande)) return false;
        Commande commande = (Commande) o;
        return id == commande.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", client=" + client +
                ", dateCommande=" + dateCommande +
                ", lignesDeCommande=" + lignesDeCommande +
                '}';
    }
}