package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Comparator;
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

    @Test
    @DisplayName("Test de la fonction diminuerQuantité avec stock insuffisant")
    void testDiminuerQuantiteStockInsuffisant() {
        stockGlobal.addStockEau(stockEau1);
        int index = stockGlobal.getIndex(Categorie.EAU_PLATE, entrepot1);

        // Cas où on demande plus que disponible
        assertThatThrownBy(() -> stockGlobal.diminuerQuantite(index, 200))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Quantité insuffisante");
    }

    @Test
    @DisplayName("Test de addStockEau : ajout de stock déjà existant modifie la quantité")
    void testAddStockEauModifieQuantiteSiDejaExistant() {
        stockGlobal.addStockEau(stockEau1);

        // Simule une quantité initiale de 100, puis une demande d'ajout de 25 supplémentaires
        StockEau stockEauDuplicate = mock(StockEau.class);
        when(stockEauDuplicate.getCategorie()).thenReturn(Categorie.EAU_PLATE);
        when(stockEauDuplicate.getEntrepot()).thenReturn(entrepot1);
        when(stockEauDuplicate.getQuantite()).thenReturn(25);
        when(stockEauDuplicate.equals(stockEau1)).thenReturn(true);
        when(stockEau1.equals(stockEauDuplicate)).thenReturn(true);

        stockGlobal.addStockEau(stockEauDuplicate);

        verify(stockEau1).deltaQuantity(25); // Vérifie que la quantité a été modifiée, pas dupliquée
        assertThat(stockGlobal.getStocks()).hasSize(1);
    }

    @Test
    @DisplayName("Test du tri par quantité croissante")
    void testTriQuantiteCroissante() {
        when(stockEau1.getQuantite()).thenReturn(100);
        when(stockEau2.getQuantite()).thenReturn(50);
        when(stockEau3.getQuantite()).thenReturn(25);

        when(stockEau1.equals(any())).thenReturn(false);
        when(stockEau2.equals(any())).thenReturn(false);
        when(stockEau3.equals(any())).thenReturn(false);

        stockGlobal.addStockEau(stockEau1);
        stockGlobal.addStockEau(stockEau2);
        stockGlobal.addStockEau(stockEau3);

        stockGlobal.triQuantite();

        List<StockEau> sorted = stockGlobal.getStocks();
        assertThat(sorted).containsExactly(stockEau3, stockEau2, stockEau1);
    }

    @Test
    @DisplayName("Test de la méthode diminuerQuantite(StockEau, quantite) : stock non trouvé")
    void testDiminuerQuantiteStockNonTrouve() {
        assertThatThrownBy(() -> stockGlobal.diminuerQuantite(stockEau1, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Stock non trouvé");
    }

    @Test
    @DisplayName("Test de la méthode diminuerQuantite(StockEau, quantite) : quantité insuffisante")
    void testDiminuerQuantiteStockObjetInsuffisant() {
        stockGlobal.addStockEau(stockEau2); // Quantité : 50

        assertThatThrownBy(() -> stockGlobal.diminuerQuantite(stockEau2, 100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Quantité insuffisante");
    }
}
