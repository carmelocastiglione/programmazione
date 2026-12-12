import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Test della classe Ordine e delle validazioni dei dati. */
public class OrdineTest {
    @Test
    void creazioneOrdineCorretto() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8.50);

        assertEquals(1, ordine.getNumero());
        assertEquals(5, ordine.getNumeroTavolo());
        assertEquals("Anna", ordine.getNomeCliente());
        assertEquals("Pizza", ordine.getPiatto());
        assertEquals(2, ordine.getQuantita());
        assertEquals(8.50, ordine.getPrezzo(), 0.001);
    }

    @Test
    void calcoloTotaleCorretto() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 3, 8.50);

        assertEquals(25.50, ordine.calcolaTotale(), 0.001);
    }

    @Test
    void toStringContieneTutteLeInformazioni() {
        Ordine ordine = new Ordine(7, 3, "Marco", "Pasta", 2, 10);
        String descrizione = ordine.toString();

        assertTrue(descrizione.contains("7"));
        assertTrue(descrizione.contains("3"));
        assertTrue(descrizione.contains("Marco"));
        assertTrue(descrizione.contains("Pasta"));
        assertTrue(descrizione.contains("2"));
    }

    @Test
    void numeroOrdineNonPositivoLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(0, 5, "Anna", "Pizza", 2, 8));
    }

    @Test
    void numeroTavoloNonPositivoLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 0, "Anna", "Pizza", 2, 8));
    }

    @Test
    void datiTestoVuotiLancianoEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, " ", "Pizza", 2, 8));
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, "Anna", "", 2, 8));
    }

    @Test
    void quantitaNonPositivaLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, "Anna", "Pizza", 0, 8));
    }

    @Test
    void prezzoNonPositivoLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, "Anna", "Pizza", 2, 0));
    }

    @Test
    void setterNumeroAggiornaSoloConValorePositivo() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        ordine.setNumero(12);
        assertEquals(12, ordine.getNumero());
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setNumero(-1));
        assertEquals(12, ordine.getNumero());
    }

    @Test
    void setterTavoloAggiornaSoloConValorePositivo() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        ordine.setNumeroTavolo(9);
        assertEquals(9, ordine.getNumeroTavolo());
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setNumeroTavolo(0));
        assertEquals(9, ordine.getNumeroTavolo());
    }

    @Test
    void setterNomeClienteRifiutaValoriVuoti() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        ordine.setNomeCliente("Luca");
        assertEquals("Luca", ordine.getNomeCliente());
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setNomeCliente(" "));
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setNomeCliente(null));
    }

    @Test
    void setterPiattoAggiornaIlNome() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        ordine.setPiatto("Risotto");
        assertEquals("Risotto", ordine.getPiatto());
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setPiatto(""));
    }

    @Test
    void setterQuantitaAggiornaTotale() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        ordine.setQuantita(5);
        assertEquals(5, ordine.getQuantita());
        assertEquals(40, ordine.calcolaTotale(), 0.001);
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setQuantita(-2));
        assertEquals(5, ordine.getQuantita());
    }

    @Test
    void setterPrezzoAggiornaTotale() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        ordine.setPrezzo(10.5);
        assertEquals(10.5, ordine.getPrezzo(), 0.001);
        assertEquals(21, ordine.calcolaTotale(), 0.001);
        assertThrows(IllegalArgumentException.class,
                () -> ordine.setPrezzo(-0.1));
        assertEquals(10.5, ordine.getPrezzo(), 0.001);
    }

    @Test
    void nomeClienteNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, null, "Pizza", 2, 8));
    }

    @Test
    void piattoNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, "Anna", null, 2, 8));
    }

    @Test
    void prezziENumeriNegativiLancianoEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(-1, -2, "Anna", "Pizza", -3, -4));
    }
}
