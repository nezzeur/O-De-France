package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

/**
 * Tests unitaires pour la classe Eau.
 * Cette classe teste la génération d'identifiants uniques, l'égalité et les propriétés de base.
 */
class EauTest {

    private Eau eau1;
    private Eau eau2;
    private Eau eau3;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        // Création d'instances de test avec des données variées
        // Utilisation de marques et prix différents pour tester la robustesse
        eau1 = new Eau("Evian", "eau plate", 1.50);
        eau2 = new Eau("Badoit", "eau gazeuse", 2.00);
        eau3 = new Eau("Evian", "eau plate", 1.50); // Même données que eau1 mais instance différente
    }

    /**
     * Test identifiant unique.
     */
    @Test
    @DisplayName("Chaque instance d'Eau doit avoir un identifiant unique")
    void testIdentifiantUnique() {
        // Test de la méthode: génération automatique d'ID dans le constructeur Eau()
        // Contexte: Vérification que le mécanisme d'auto-incrémentation fonctionne correctement
        // Données utilisées: Trois instances créées séquentiellement

        // Les IDs doivent être différents même si les autres propriétés sont identiques
        assertThat(eau1.hashCode()).isNotEqualTo(eau2.hashCode());
        assertThat(eau1.hashCode()).isNotEqualTo(eau3.hashCode());
        assertThat(eau2.hashCode()).isNotEqualTo(eau3.hashCode());

        // Vérification que les objets ne sont pas égaux malgré des propriétés similaires
        assertThat(eau1).isNotEqualTo(eau3);
    }

    /**
     * Test egalite.
     */
    @Test
    @DisplayName("Test d'égalité basé sur l'ID uniquement")
    void testEgalite() {
        // Test de la méthode: equals() et hashCode() redéfinies dans Eau
        // Contexte: L'égalité ne doit dépendre que de l'ID, pas des autres propriétés
        // Données utilisées: Instances avec propriétés identiques mais IDs différents

        // Deux instances avec les mêmes propriétés mais des IDs différents ne sont pas égales
        assertThat(eau1).isNotEqualTo(eau3);

        // Test reflexivité
        assertThat(eau1).isEqualTo(eau1);

        // Test avec null et type différent
        assertThat(eau1).isNotEqualTo(null);
        assertThat(eau1).isNotEqualTo("une chaîne");
    }

    /**
     * Test getters setters.
     */
    @Test
    @DisplayName("Test des getters et setters")
    void testGettersSetters() {
        // Test des méthodes: getMarque(), setMarque(), getCategorie(), setCategorie(), getPrix(), setPrix()
        // Contexte: Vérification de l'encapsulation et des mutations d'état
        // Données utilisées: Nouvelles valeurs pour tester les modifications

        // Test des getters initiaux
        assertThat(eau1.getMarque()).isEqualTo("Evian");
        assertThat(eau1.getCategorie()).isEqualTo("eau plate");
        assertThat(eau1.getPrix()).isEqualTo(1.50);

        // Test des setters
        eau1.setMarque("Perrier");
        eau1.setCategorie("eau gazeuse");
        eau1.setPrix(2.50);

        // Vérification des modifications
        assertThat(eau1.getMarque()).isEqualTo("Perrier");
        assertThat(eau1.getCategorie()).isEqualTo("eau gazeuse");
        assertThat(eau1.getPrix()).isEqualTo(2.50);
    }

    /**
     * Test prix valides.
     *
     * @param prix the prix
     */
    @ParameterizedTest
    @ValueSource(doubles = {0.0, 0.50, 1.99, 5.00, 10.99})
    @DisplayName("Test de prix valides")
    void testPrixValides(double prix) {
        // Test de la méthode: setPrix() avec différentes valeurs de prix
        // Contexte: Vérification que différents prix positifs sont acceptés
        // Données utilisées: Valeurs paramétrées couvrant différents cas de prix réalistes

        Eau eau = new Eau("Test", "eau plate", 1.0);
        eau.setPrix(prix);
        assertThat(eau.getPrix()).isEqualTo(prix);
    }

    /**
     * Test to string.
     */
    @Test
    @DisplayName("Test de la méthode toString")
    void testToString() {
        // Test de la méthode: toString() redéfinie dans Eau
        // Contexte: Vérification que la représentation textuelle contient les informations essentielles
        // Données utilisées: Instance avec des valeurs connues pour validation du format

        String representation = eau1.toString();

        // La représentation doit contenir les propriétés principales
        assertThat(representation)
                .contains("Eau{")
                .contains("marque='Evian'")
                .contains("categorie='eau plate'")
                .contains("prix=1.5");
    }

    /**
     * Test construction avec null.
     */
    @Test
    @DisplayName("Test de construction avec paramètres null")
    void testConstructionAvecNull() {
        // Test de la méthode: constructeur Eau() avec paramètres null
        // Contexte: Vérification du comportement avec des données invalides
        // Données utilisées: null pour tester la robustesse

        // Le constructeur doit accepter null sans lever d'exception
        assertThatCode(() -> {
            Eau eauAvecNull = new Eau(null, null, 1.0);
            assertThat(eauAvecNull.getMarque()).isNull();
            assertThat(eauAvecNull.getCategorie()).isNull();
        }).doesNotThrowAnyException();
    }
}