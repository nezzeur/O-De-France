package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests unitaires pour les classes Adresse et Commune.
 * Ces tests vérifient l'égalité, les propriétés et la composition des objets.
 */
class AdresseTest {

    private Commune commune1;
    private Commune commune2;
    private Commune commune3;
    private Adresse adresse1;
    private Adresse adresse2;
    private Adresse adresse3;

    @BeforeEach
    void setUp() {
        // Création d'instances de test avec des données représentatives
        // Utilisation de vraies données géographiques pour plus de réalisme
        commune1 = new Commune("62498", "Lens", "Pas-de-Calais");
        commune2 = new Commune("59350", "Lille", "Nord");
        commune3 = new Commune("62498", "Lens", "Pas-de-Calais"); // Identique à commune1

        adresse1 = new Adresse(123, "Rue de la Paix", commune1);
        adresse2 = new Adresse(456, "Avenue des Fleurs", commune2);
        adresse3 = new Adresse(123, "Rue de la Paix", commune3); // Identique à adresse1
    }

    @Test
    @DisplayName("Test d'égalité entre communes")
    void testEgaliteCommunes() {
        // Test des méthodes: equals() et hashCode() dans Commune
        // Contexte: Deux communes avec mêmes propriétés doivent être égales
        // Données utilisées: commune1 et commune3 ont les mêmes valeurs

        // Communes avec mêmes propriétés sont égales
        assertThat(commune1).isEqualTo(commune3);
        assertThat(commune1.hashCode()).isEqualTo(commune3.hashCode());

        // Communes différentes ne sont pas égales
        assertThat(commune1).isNotEqualTo(commune2);
        assertThat(commune1.hashCode()).isNotEqualTo(commune2.hashCode());

        // Test réflexivité
        assertThat(commune1).isEqualTo(commune1);

        // Test avec null
        assertThat(commune1).isNotEqualTo(null);
    }

    @Test
    @DisplayName("Test d'égalité entre adresses")
    void testEgaliteAdresses() {
        // Test des méthodes: equals() et hashCode() dans Adresse
        // Contexte: Deux adresses avec mêmes propriétés (y compris commune) doivent être égales
        // Données utilisées: adresse1 et adresse3 ont les mêmes valeurs

        // Adresses avec mêmes propriétés sont égales
        assertThat(adresse1).isEqualTo(adresse3);
        assertThat(adresse1.hashCode()).isEqualTo(adresse3.hashCode());

        // Adresses différentes ne sont pas égales
        assertThat(adresse1).isNotEqualTo(adresse2);
        assertThat(adresse1.hashCode()).isNotEqualTo(adresse2.hashCode());

        // Test réflexivité
        assertThat(adresse1).isEqualTo(adresse1);

        // Test avec null
        assertThat(adresse1).isNotEqualTo(null);
    }

    @Test
    @DisplayName("Test des getters et setters de Commune")
    void testGettersSettersCommune() {
        // Test des méthodes: getCode(), getNom(), getDepartement(), setCode(), setNom(), setDepartement()
        // Contexte: Vérification de l'encapsulation et des mutations d'état
        // Données utilisées: Nouvelles valeurs pour tester les modifications

        // Test des getters initiaux
        assertThat(commune1.getCode()).isEqualTo("62498");
        assertThat(commune1.getNom()).isEqualTo("Lens");
        assertThat(commune1.getDepartement()).isEqualTo("Pas-de-Calais");

        // Test des setters
        commune1.setCode("59350");
        commune1.setNom("Lille");
        commune1.setDepartement("Nord");

        // Vérification des modifications
        assertThat(commune1.getCode()).isEqualTo("59350");
        assertThat(commune1.getNom()).isEqualTo("Lille");
        assertThat(commune1.getDepartement()).isEqualTo("Nord");
    }

    @Test
    @DisplayName("Test des getters et setters d'Adresse")
    void testGettersSettersAdresse() {
        // Test des méthodes: getNumero(), getVoie(), getCommune(), setNumero(), setVoie(), setCommune()
        // Contexte: Vérification de l'encapsulation et des mutations d'état
        // Données utilisées: Nouvelles valeurs pour tester les modifications

        // Test des getters initiaux
        assertThat(adresse1.getNumero()).isEqualTo(123);
        assertThat(adresse1.getVoie()).isEqualTo("Rue de la Paix");
        assertThat(adresse1.getCommune()).isEqualTo(commune1);

        // Test des setters
        adresse1.setNumero(789);
        adresse1.setVoie("Boulevard de la République");
        adresse1.setCommune(commune2);

        // Vérification des modifications
        assertThat(adresse1.getNumero()).isEqualTo(789);
        assertThat(adresse1.getVoie()).isEqualTo("Boulevard de la République");
        assertThat(adresse1.getCommune()).isEqualTo(commune2);
    }

    @Test
    @DisplayName("Test de la méthode toString pour Commune")
    void testToStringCommune() {
        // Test de la méthode: toString() dans Commune
        // Contexte: Vérification que la représentation textuelle contient les informations essentielles
        // Données utilisées: commune1 avec des valeurs connues

        String representation = commune1.toString();

        assertThat(representation)
                .contains("Commune{")
                .contains("code='62498'")
                .contains("nom='Lens'")
                .contains("departement='Pas-de-Calais'");
    }

    @Test
    @DisplayName("Test de la méthode toString pour Adresse")
    void testToStringAdresse() {
        // Test de la méthode: toString() dans Adresse
        // Contexte: Vérification que la représentation textuelle contient les informations essentielles
        // Données utilisées: adresse1 avec des valeurs connues

        String representation = adresse1.toString();

        assertThat(representation)
                .contains("Adresse{")
                .contains("numero=123")
                .contains("voie='Rue de la Paix'")
                .contains("commune=");
    }

    @Test
    @DisplayName("Test de différence entre adresses avec même numéro et voie mais communes différentes")
    void testDifferenceAdressesAvecCommunesDifferentes() {
        // Test des méthodes: equals() dans Adresse avec variation sur la commune
        // Contexte: Deux adresses avec même numéro/voie mais communes différentes ne sont pas égales
        // Données utilisées: Adresses avec mêmes numéro/voie mais communes différentes

        Adresse adresseA = new Adresse(123, "Rue de la Paix", commune1);
        Adresse adresseB = new Adresse(123, "Rue de la Paix", commune2);

        // Les adresses ne doivent pas être égales car les communes sont différentes
        assertThat(adresseA).isNotEqualTo(adresseB);
        assertThat(adresseA.hashCode()).isNotEqualTo(adresseB.hashCode());
    }

    @Test
    @DisplayName("Test avec paramètres null")
    void testAvecParametresNull() {
        // Test des méthodes: constructeurs avec paramètres null
        // Contexte: Vérification du comportement avec des données invalides
        // Données utilisées: null pour commune et voie

        assertThatCode(() -> {
            Commune communeNull = new Commune(null, null, null);
            Adresse adresseNull = new Adresse(0, null, communeNull);

            assertThat(communeNull.getCode()).isNull();
            assertThat(adresseNull.getVoie()).isNull();
        }).doesNotThrowAnyException();
    }
}