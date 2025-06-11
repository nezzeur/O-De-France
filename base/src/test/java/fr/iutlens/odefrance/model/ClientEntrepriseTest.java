package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class ClientEntrepriseTest {

    @Test
    void testAjoutPointsFidelite() {
        // 2500 € d’achat => 2 tranches de 1000 €, donc 20 points
        ClientEntreprise client = new ClientEntreprise();
        client.ajoutPointsFidelite(2500);

        assertThat(client.getPointsFidelite())
                .as("Un client entreprise devrait obtenir 20 points pour 2500€ d'achat")
                .isEqualTo(20);
    }

    @Test
    void testGetTypeClient() {
        ClientEntreprise client = new ClientEntreprise();
        assertThat(client.getTypeClient()).isEqualTo("ENTREPRISE");
    }
}
