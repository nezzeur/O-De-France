package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

/**
 * The type Methode paiement test.
 */
public class MethodePaiementTest {

    /**
     * Test paiement delegue correctement.
     */
    @Test
    void testPaiementDelegueCorrectement() {
        MethodePaiement methodeMock = mock(MethodePaiement.class);

        Paiement paiement = new Paiement(100.0, methodeMock);
        PaiementSimple service = new PaiementSimple();

        service.executePaiement(paiement);
        verify(methodeMock).payer(100.0);

        service.remboursement(paiement);
        verify(methodeMock).rembourser(100.0);
    }
}
