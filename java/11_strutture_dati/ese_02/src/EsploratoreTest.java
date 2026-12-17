import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Test di validazione per la classe Esploratore. */
public class EsploratoreTest {
    @Test
    void creaEsploratoreValido() {
        Esploratore esploratore = new Esploratore(7, "Marta");

        assertEquals(7, esploratore.getCodice());
        assertEquals("Marta", esploratore.getNome());
    }

    @Test
    void rifiutaCodiceENomeNonValidi() {
        assertThrows(IllegalArgumentException.class,
                () -> new Esploratore(0, "Marta"));
        assertThrows(IllegalArgumentException.class,
                () -> new Esploratore(7, " "));
    }
}
