package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

/**
 * Tests unitaires pour la classe StockGlobal.
 * Ces tests vérifient la gestion des stocks, les exceptions et les algorithmes de tri.
 */
class StockGlobalTest {

    private StockGlobal stockGlobal;

    @Mock
    private Entrepot entrepot1;

    @Mock
    private Entrepot entrepot2;

    @Mock
    private StockEau stockEau1;

    @Mock
    private StockEau stockEau2;

    @Mock
    private StockEau stockEau3;

    /**
     * Sets up.
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        stockGlobal = new StockGlobal();

        // Configuration des mocks pour les tests
        when(stockEau1.getCategorie()).thenReturn(Categorie.EAU_PLATE);
        when(stockEau1.getEntrepot()).thenReturn(entrepot1);
        when(stockEau1.getQuantite()).thenReturn(100);

        when(stockEau2.getCategorie()).thenReturn(Categorie.EAU_GAZEUSE);
        when(stockEau2.getEntrepot()).thenReturn(entrepot2);
        when(stockEau2.getQuantite()).thenReturn(50);

        when(stockEau3.getCategorie()).thenReturn(Categorie.EAU_PLATE);
        when(stockEau3.getEntrepot()).thenReturn(entrepot1);
        when(stockEau3.getQuantite()).thenReturn(25);
    }

    /**
     * Test diminuer quantite stock insuffisant.
     */
    @Test
    @DisplayName("Test de la fonction diminuerQuantité avec stock insuffisant")
    void testDiminuerQuantiteStockInsuffisant() {
        // Use real StockEau object
        StockEau realStock = new StockEau(Categorie.EAU_PLATE, entrepot1, 100);
        stockGlobal.addStockEau(realStock);
        int index = stockGlobal.getIndex(Categorie.EAU_PLATE, entrepot1);

        // Cas où on demande plus que disponible
        assertThatThrownBy(() -> stockGlobal.diminuerQuantite(index, 200))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("quantité");
    }

    /**
     * Test add stock eau modifie quantite si deja existant.
     */
    @Test
    @DisplayName("Test de addStockEau : ajout de stock déjà existant modifie la quantité")
    void testAddStockEauModifieQuantiteSiDejaExistant() {
        // Use real objects instead of mocks for this test
        StockEau realStock1 = new StockEau(Categorie.EAU_PLATE, entrepot1, 100);
        stockGlobal.addStockEau(realStock1);

        int initialSize = stockGlobal.getStocks().size();
        int initialQuantity = realStock1.getQuantite();

        // Create another stock with same category and entrepot
        StockEau realStock2 = new StockEau(Categorie.EAU_PLATE, entrepot1, 25);
        stockGlobal.addStockEau(realStock2);

        // Should still have only one stock entry, but with increased quantity
        assertThat(stockGlobal.getStocks()).hasSize(initialSize);
        assertThat(realStock1.getQuantite()).isEqualTo(initialQuantity + 25);
    }

    /**
     * Test tri quantite croissante.
     */
    @Test
    @DisplayName("Test du tri par quantité croissante")
    void testTriQuantiteCroissante() {
        // Use real StockEau objects instead of mocks for sorting test
        StockEau realStockEau1 = new StockEau(Categorie.EAU_PLATE, entrepot1, 100);
        StockEau realStockEau2 = new StockEau(Categorie.EAU_GAZEUSE, entrepot2, 50);
        StockEau realStockEau3 = new StockEau(Categorie.EAU_PLATE, entrepot2, 25); // Different entrepot to avoid equals issue

        stockGlobal.addStockEau(realStockEau1);
        stockGlobal.addStockEau(realStockEau2);
        stockGlobal.addStockEau(realStockEau3);

        stockGlobal.triQuantite();

        List<StockEau> sorted = stockGlobal.getStocks();
        assertThat(sorted.get(0).getQuantite()).isEqualTo(25);
        assertThat(sorted.get(1).getQuantite()).isEqualTo(50);
        assertThat(sorted.get(2).getQuantite()).isEqualTo(100);
    }

    /**
     * Test diminuer quantite stock non trouve.
     */
    @Test
    @DisplayName("Test de la méthode diminuerQuantite(StockEau, quantite) : stock non trouvé")
    void testDiminuerQuantiteStockNonTrouve() {
        assertThatThrownBy(() -> stockGlobal.diminuerQuantite(stockEau1, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Stock non trouvé");
    }

    /**
     * Test diminuer quantite stock objet insuffisant.
     */
    @Test
    @DisplayName("Test de la méthode diminuerQuantite(StockEau, quantite) : quantité insuffisante")
    void testDiminuerQuantiteStockObjetInsuffisant() {
        // Use real StockEau object
        StockEau realStock = new StockEau(Categorie.EAU_GAZEUSE, entrepot2, 50);
        stockGlobal.addStockEau(realStock);

        assertThatThrownBy(() -> stockGlobal.diminuerQuantite(realStock, 100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("quantité");
    }
}