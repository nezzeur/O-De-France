package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

/**
 * The type Client etablissement public test.
 */
public class ClientEtablissementPublicTest {

    /**
     * Test client etablissement.
     */
    @Test
    void testClientEtablissement() {
        Commune commune = new Commune("Lille", "59000", "Nord");
        Adresse adresse = new Adresse(12, "avenue de l'Université", commune);

        ClientEtablissementPublic client = new ClientEtablissementPublic();
        client.setNom("Université de Lille");
        client.setAdresse(adresse);
        client.crediterSolde(5000);

        assertThat(client.getNom()).isEqualTo("Université de Lille");
        assertThat(client.getAdresse()).isEqualTo(adresse);
        assertThat(client.getSolde()).isEqualTo(5000);
    }

    /**
     * Test to string inclut info.
     */
    @Test
    void testToStringInclutInfo() {
        Commune commune = new Commune("Lille", "59000", "Nord");
        Adresse adresse = new Adresse(12, "avenue de l'Université", commune);

        ClientEtablissementPublic client = new ClientEtablissementPublic();
        client.setNom("Université de Lille");
        client.setAdresse(adresse);
        client.crediterSolde(5000);

        assertThat(client.toString())
                .contains("Université de Lille")
                .contains("59000")
                .contains("Lille");
    }
}
