package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CommandeTest {

    @Test
    void testMontantDeLaRemiseParticulierLimite10Pourcent() {
        ClientParticulier client = new ClientParticulier();
        client.ajoutPointsFidelite(10000); // 1000 points → 10%

        Commande commande = new Commande(client);
        double remise = commande.montantDeLaRemise();

        assertThat(remise).isEqualTo(0.10);
    }

    @Test
    void testAjoutLigneCommande() {
        ClientEntreprise client = new ClientEntreprise();
        Commande commande = new Commande(client);

        Eau eau = new Eau("Evian", Categorie.EAU_PLATE.toString(), 3.0);
        commande.addLigneCommande(eau, 5);

        assertThat(commande.getLignesDeCommande()).hasSize(1);
    }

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
