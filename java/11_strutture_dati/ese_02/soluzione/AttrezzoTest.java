import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Test di validazione per la classe Attrezzo. */
public class AttrezzoTest {
    @Test
    void creaAttrezzoValido() {
        Attrezzo attrezzo = new Attrezzo(3, "Martello", 1.25);

        assertEquals(3, attrezzo.getCodice());
        assertEquals("Martello", attrezzo.getNome());
        assertEquals(1.25, attrezzo.getPesoKg(), 0.001);
    }

    @Test
    void rifiutaDatiNonValidi() {
        assertThrows(IllegalArgumentException.class,
                () -> new Attrezzo(-1, "Martello", 1.25));
        assertThrows(IllegalArgumentException.class,
                () -> new Attrezzo(3, null, 1.25));
        assertThrows(IllegalArgumentException.class,
                () -> new Attrezzo(3, "Martello", -1));
    }
}
