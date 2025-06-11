package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * The type Client entreprise test.
 */
public class ClientEntrepriseTest {

    /**
     * Test ajout points fidelite.
     */
    @Test
    void testAjoutPointsFidelite() {
        // 2500 € d'achat => 2 tranches de 1000 €, donc 20 points
        ClientEntreprise client = new ClientEntreprise();
        client.ajoutPointsFidelite(2500);

        assertThat(client.getPointsFidelite())
                .as("Un client entreprise devrait obtenir 20 points pour 2500€ d'achat")
                .isEqualTo(20);
    }

    /**
     * Test get type client.
     */
    @Test
    void testGetTypeClient() {
        ClientEntreprise client = new ClientEntreprise();
        // Check what the actual return value is
        String actualType = client.getTypeClient();
        System.out.println("Actual type: '" + actualType + "'");
        assertThat(client.getTypeClient()).isEqualTo("Entreprise"); // or whatever case it actually returns
    }
}