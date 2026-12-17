import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Test aggiuntivi per la validazione dei modelli della spedizione. */
public class ModelliCasiLimiteTest {
    @Test
    void trattaRifiutaNomeNulloEConservaValorePrecedente() {
        Tratta tratta = new Tratta(1, "Ingresso", 10);
        assertThrows(IllegalArgumentException.class, () -> tratta.setNome(null));
        assertEquals("Ingresso", tratta.getNome());
        assertThrows(IllegalArgumentException.class, () -> new Tratta(1, null, 10));
    }

    @Test
    void trattaRifiutaLunghezzeNulleENegative() {
        Tratta tratta = new Tratta(1, "Ingresso", 10);
        assertThrows(IllegalArgumentException.class, () -> tratta.setLunghezzaMetri(0));
        assertThrows(IllegalArgumentException.class, () -> tratta.setLunghezzaMetri(-1));
        assertEquals(10, tratta.getLunghezzaMetri(), 0.001);
    }

    @Test
    void trattaAccettaModificheValideELeIncludeNellaDescrizione() {
        Tratta tratta = new Tratta(1, "Ingresso", 10);
        tratta.setCodice(2);
        tratta.setNome("Sala");
        tratta.setLunghezzaMetri(24.5);

        assertEquals(2, tratta.getCodice());
        assertEquals("Sala", tratta.getNome());
        assertEquals(24.5, tratta.getLunghezzaMetri(), 0.001);
        assertTrue(tratta.toString().contains("Sala"));
        assertTrue(tratta.toString().contains("24.5"));
    }

    @Test
    void esploratoreRifiutaCodiceNonPositivoSenzaCambiareIlPrecedente() {
        Esploratore esploratore = new Esploratore(1, "Marta");
        assertThrows(IllegalArgumentException.class, () -> esploratore.setCodice(0));
        assertThrows(IllegalArgumentException.class, () -> esploratore.setCodice(-3));
        assertEquals(1, esploratore.getCodice());
    }

    @Test
    void esploratoreAccettaModificheValide() {
        Esploratore esploratore = new Esploratore(1, "Marta");
        esploratore.setCodice(2);
        esploratore.setNome("Luca");
        assertEquals(2, esploratore.getCodice());
        assertEquals("Luca", esploratore.getNome());
        assertTrue(esploratore.toString().contains("Luca"));
    }

    @Test
    void attrezzoRifiutaPesiNulliENegativi() {
        Attrezzo attrezzo = new Attrezzo(1, "Corda", 2);
        assertThrows(IllegalArgumentException.class, () -> attrezzo.setPesoKg(0));
        assertThrows(IllegalArgumentException.class, () -> attrezzo.setPesoKg(-1));
        assertEquals(2, attrezzo.getPesoKg(), 0.001);
    }

    @Test
    void attrezzoRifiutaCodiceENomeInvalidiSenzaCambiareIDati() {
        Attrezzo attrezzo = new Attrezzo(1, "Corda", 2);
        assertThrows(IllegalArgumentException.class, () -> attrezzo.setCodice(0));
        assertThrows(IllegalArgumentException.class, () -> attrezzo.setNome("   "));
        assertEquals(1, attrezzo.getCodice());
        assertEquals("Corda", attrezzo.getNome());
    }

    @Test
    void attrezzoAccettaModificheValideELeIncludeNellaDescrizione() {
        Attrezzo attrezzo = new Attrezzo(1, "Corda", 2);
        attrezzo.setCodice(2);
        attrezzo.setNome("Lampada");
        attrezzo.setPesoKg(1.5);
        assertEquals(2, attrezzo.getCodice());
        assertEquals("Lampada", attrezzo.getNome());
        assertEquals(1.5, attrezzo.getPesoKg(), 0.001);
        assertTrue(attrezzo.toString().contains("Lampada"));
        assertTrue(attrezzo.toString().contains("1.5"));
    }
}
