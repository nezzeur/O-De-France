package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The type Commande test.
 */
public class CommandeTest {

    /**
     * Test montant de la remise particulier limite 10 pourcent.
     */
    @Test
    void testMontantDeLaRemiseParticulierLimite10Pourcent() {
        ClientParticulier client = new ClientParticulier();
        client.ajoutPointsFidelite(10000); // 1000 points → 10%

        Commande commande = new Commande(client);

        // Add some items to the command so there's a total amount to calculate remise from
        Eau eau = new Eau("Evian", Categorie.EAU_PLATE.toString(), 3.0);
        commande.addLigneCommande(eau, 10); // 30€ total

        double remise = commande.montantDeLaRemise();

        // The remise should be 10% of 30€ = 3€, not 0.10
        assertThat(remise).isEqualTo(3.0);
    }

    /**
     * Test ajout ligne commande.
     */
    @Test
    void testAjoutLigneCommande() {
        ClientEntreprise client = new ClientEntreprise();
        Commande commande = new Commande(client);

        Eau eau = new Eau("Evian", Categorie.EAU_PLATE.toString(), 3.0);
        commande.addLigneCommande(eau, 5);

        assertThat(commande.getLignesDeCommande()).hasSize(1);
    }

    /**
     * Test update ligne commande.
     */
    @Test
    void testUpdateLigneCommande() {
        ClientEntreprise client = new ClientEntreprise();
        Commande commande = new Commande(client);

        Eau eau = new Eau("Evian", Categorie.EAU_PLATE.toString(), 3.0);
        commande.addLigneCommande(eau, 2);
        commande.updateLigneCommande(0, 5); // remplacement quantité à l'index 0

        assertThat(commande.getLignesDeCommande()).hasSize(1);
        assertThat(commande.getLignesDeCommande().get(0).getQuantite()).isEqualTo(5);
    }
}