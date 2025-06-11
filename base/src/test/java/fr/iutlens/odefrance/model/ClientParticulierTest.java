package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

/**
 * The type Client particulier test.
 */
public class ClientParticulierTest {

    /**
     * Test client particulier.
     */
    @Test
    void testClientParticulier() {
        Commune commune = new Commune("Lille", "59000", "Nord");
        Adresse adresse = new Adresse(15, "rue des Lilas", commune);

        ClientParticulier client = new ClientParticulier();
        client.setNom("Durand");
        client.setPrenom("Marie");
        client.setAdresse(adresse);

        assertThat(client.getNom()).isEqualTo("Durand");
        assertThat(client.getPrenom()).isEqualTo("Marie");
        assertThat(client.getAdresse()).isEqualTo(adresse);
    }

    /**
     * Test solde.
     */
    @Test
    void testSolde() {
        Commune commune = new Commune("Roubaix", "59100", "Nord");
        Adresse adresse = new Adresse(8, "rue des Acacias", commune);

        ClientParticulier client = new ClientParticulier();
        client.setAdresse(adresse);

        client.crediterSolde(100);
        assertThat(client.getSolde()).isEqualTo(100);

        client.debiterSolde(50);
        assertThat(client.getSolde()).isEqualTo(50);
    }

    /**
     * Test to string inclut nom.
     */
    @Test
    void testToStringInclutNom() {
        Commune commune = new Commune("Arras", "62000", "Pas-de-Calais");
        Adresse adresse = new Adresse(7, "avenue de la République", commune);

        ClientParticulier client = new ClientParticulier();
        client.setNom("Lemoine");
        client.setPrenom("Claire");
        client.setAdresse(adresse);

        assertThat(client.toString())
                .contains("Lemoine")
                .contains("Claire")
                .contains("62000")
                .contains("Arras");
    }
}
