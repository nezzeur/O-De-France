package fr.iutlens.odefrance.model;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class PaiementSimpleTest {

    @Test
    void testExecuteEtRemboursement() {
        MethodePaiement mockMethode = mock(MethodePaiement.class);
        Paiement paiement = new Paiement();
        paiement.setMontant(200.0);
        paiement.setMethodePaiement(mockMethode);

        PaiementSimple ps = new PaiementSimple();
        ps.executePaiement(paiement);
        ps.remboursement(paiement);

        verify(mockMethode).payer(200.0);
        verify(mockMethode).rembourser(200.0);
    }
}
