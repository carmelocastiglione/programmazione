import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Test di validazione per la classe Tratta. */
public class TrattaTest {
    @Test
    void creaTrattaValida() {
        Tratta tratta = new Tratta(1, "Galleria delle stalattiti", 125.5);

        assertEquals(1, tratta.getCodice());
        assertEquals("Galleria delle stalattiti", tratta.getNome());
        assertEquals(125.5, tratta.getLunghezzaMetri(), 0.001);
    }

    @Test
    void rifiutaDatiNonValidi() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tratta(0, "Galleria", 12));
        assertThrows(IllegalArgumentException.class,
                () -> new Tratta(1, " ", 12));
        assertThrows(IllegalArgumentException.class,
                () -> new Tratta(1, "Galleria", 0));
    }

    @Test
    void setterRifiutaValoriNonValidiSenzaCambiareLoStato() {
        Tratta tratta = new Tratta(1, "Galleria", 12);

        assertThrows(IllegalArgumentException.class,
                () -> tratta.setCodice(-1));
        assertThrows(IllegalArgumentException.class,
                () -> tratta.setNome(""));
        assertThrows(IllegalArgumentException.class,
                () -> tratta.setLunghezzaMetri(-1));
        assertEquals(1, tratta.getCodice());
        assertEquals("Galleria", tratta.getNome());
        assertEquals(12, tratta.getLunghezzaMetri(), 0.001);
    }
}
