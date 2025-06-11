package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class ClientEtablissementPublicTest {

    @Test
    void testAjoutPointsFidelite() {
        // 1300 € d’achat => 2 tranches de 500 €, donc 20 points
        ClientEtablissementPublic client = new ClientEtablissementPublic();
        client.ajoutPointsFidelite(1300);

        assertThat(client.getPointsFidelite())
                .as("Un établissement public doit obtenir 20 points pour 1300€ d'achat")
                .isEqualTo(20);
    }

    @Test
    void testGetTypeClient() {
        ClientEtablissementPublic client = new ClientEtablissementPublic();
        assertThat(client.getTypeClient()).isEqualTo("ETABLISSEMENTPUBLIC");
    }
}
