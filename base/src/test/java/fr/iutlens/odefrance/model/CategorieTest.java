package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CategorieTest {

    @Test
    void testToStringReturnsExpectedLabel() {
        // Vérifie que l'enum retourne le bon texte via toString()
        assertThat(Categorie.EAU_PLATE.toString()).isEqualTo("eau plate");
        assertThat(Categorie.EAU_GAZEUSE.toString()).isEqualTo("eau gazeuse");
    }
}
