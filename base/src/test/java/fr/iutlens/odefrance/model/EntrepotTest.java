package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class EntrepotTest {

    @Test
    void testEqualsAndHashCode() {
        Adresse adresse = new Adresse(5, "rue des Lilas", new Commune("62100", "Calais", "62"));
        Entrepot e1 = new Entrepot(101, "Nord Entrepôt", adresse);
        Entrepot e2 = new Entrepot(101, "Nord Entrepôt", adresse);

        // Même code => égalité logique
        assertThat(e1).isEqualTo(e2);
        assertThat(e1.hashCode()).isEqualTo(e2.hashCode());
    }

    @Test
    void testToStringContainsNom() {
        Adresse adresse = new Adresse(10, "Av. République", new Commune("59000", "Lille", "59"));
        Entrepot e = new Entrepot(200, "Central", adresse);

        assertThat(e.toString()).contains("Central");
    }
}
