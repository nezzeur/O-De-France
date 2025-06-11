package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

public class PaiementTest {

    @Test
    void testPaiementFields() {
        MethodePaiement m = mock(MethodePaiement.class);
        Paiement p = new Paiement(); // constructeur par défaut
        p.setMontant(125.50);
        p.setMethodePaiement(m);

        assertThat(p.getMontant()).isEqualTo(125.50);
        assertThat(p.getMethodePaiement()).isEqualTo(m);
    }
}
