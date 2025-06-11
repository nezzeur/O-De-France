package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class LigneDeCommandeTest {

    @Test
    void testCreationImmuable() {
        Eau eau = new Eau("Cristaline", Categorie.EAU_PLATE.toString(), 2.0);
        LigneDeCommande ldc = new LigneDeCommande(eau, 6);

        assertThat(ldc.getEau()).isEqualTo(eau);
        assertThat(ldc.getQuantite()).isEqualTo(6);
    }

    @Test
    void testToStringContainsEauAndQuantite() {
        Eau eau = new Eau("Vittel", Categorie.EAU_GAZEUSE.toString(), 3.5);
        LigneDeCommande ldc = new LigneDeCommande(eau, 3);

        assertThat(ldc.toString()).contains("Vittel", "3");
    }
}
