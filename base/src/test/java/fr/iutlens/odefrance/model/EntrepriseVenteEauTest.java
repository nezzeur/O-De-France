package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class EntrepriseVenteEauTest {

    @Test
    void testAjouterClientEtStock() {
        EntrepriseVenteEau entreprise = new EntrepriseVenteEau();

        ClientParticulier client = new ClientParticulier();
        entreprise.ajouterClient(client);
        assertThat(entreprise.getClients()).contains(client);

        Entrepot entrepot = new Entrepot(1, "Lens", null);
        StockEau stock = new StockEau(Categorie.EAU_PLATE, entrepot, 12);
        entreprise.ajouterStockEau(stock);
        assertThat(entreprise.getStockGlobal().getStocks()).contains(stock);
    }
}
