package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ClientParticulierTest {

    @Test
    void testAjoutPointsFidelite() {
        // Contexte : test de l'accumulation des points de fidélité par tranche de 100€
        ClientParticulier client = new ClientParticulier();
        client.ajoutPointsFidelite(250); // 2 tranches de 100€, donc 20 points

        assertThat(client.getPointsFidelite())
                .as("Le client particulier devrait obtenir 20 points pour 250€ d'achat")
                .isEqualTo(20);
    }

    @Test
    void testGetTypeClient() {
        // Vérifie que le type retourné est bien "PARTICULIER"
        ClientParticulier client = new ClientParticulier();

        assertThat(client.getTypeClient()).isEqualTo("PARTICULIER");
    }

    @Test
    void testToString() {
        ClientParticulier client = new ClientParticulier();
        client.setNom("Dupont");
        client.setPrenom("Jean");

        assertThat(client.toString()).contains("Dupont", "Jean");
    }
}
