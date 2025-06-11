package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class StockEauTest {

    @Test
    void testDeltaQuantity() {
        Entrepot entrepot = new Entrepot(1, "Nord", null);
        StockEau stock = new StockEau(Categorie.EAU_PLATE, entrepot, 10);

        stock.deltaQuantity(5);
        assertThat(stock.getQuantite()).isEqualTo(15);
    }

    @Test
    void testEquals() {
        Entrepot entrepot = new Entrepot(1, "Nord", null);
        StockEau s1 = new StockEau(Categorie.EAU_GAZEUSE, entrepot, 10);
        StockEau s2 = new StockEau(Categorie.EAU_GAZEUSE, entrepot, 15);

        assertThat(s1).isEqualTo(s2);
    }
}
