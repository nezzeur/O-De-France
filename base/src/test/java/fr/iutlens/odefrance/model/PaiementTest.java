package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * The type Paiement test.
 */
public class PaiementTest {

    /**
     * Test paiement fields.
     */
    @Test
    void testPaiementFields() {
        MethodePaiement m = mock(MethodePaiement.class);
        Paiement p = new Paiement(); // constructeur par défaut
        p.setMontant(125.50);
        p.setMethodePaiement(m);

        assertThat(p.getMontant()).isEqualTo(125.50);
        assertThat(p.getMethodePaiement()).isEqualTo(m);
    }

    /**
     * Test paiement with constructor.
     */
    @Test
    void testPaiementWithConstructor() {
        MethodePaiement mockMethode = mock(MethodePaiement.class);
        Paiement paiement = new Paiement(150.0, mockMethode);

        assertThat(paiement.getMontant()).isEqualTo(150.0);
        assertThat(paiement.getMethodePaiement()).isEqualTo(mockMethode);

        // Test that methods can be called (void methods don't return values)
        paiement.getMethodePaiement().payer(paiement.getMontant());
        paiement.getMethodePaiement().rembourser(paiement.getMontant());

        // Verify the methods were called
        verify(mockMethode).payer(150.0);
        verify(mockMethode).rembourser(150.0);
    }
}