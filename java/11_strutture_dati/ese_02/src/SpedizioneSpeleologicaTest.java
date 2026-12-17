import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

/** Test delle strutture dati e delle regole della spedizione. */
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class SpedizioneSpeleologicaTest {
    private SpedizioneSpeleologica spedizione;

    @BeforeEach
    void creaSpedizione() {
        spedizione = new SpedizioneSpeleologica();
    }

    @Test
    void percorsoSupportaInserimentoPerPosizioneERicerca()
            throws Exception {
        Tratta ingresso = new Tratta(1, "Ingresso", 20);
        Tratta sala = new Tratta(2, "Sala grande", 35);
        Tratta galleria = new Tratta(3, "Galleria stretta", 12);
        spedizione.aggiungiTratta(ingresso, 0);
        spedizione.aggiungiTratta(sala, 1);
        spedizione.aggiungiTratta(galleria, 1);

        assertSame(ingresso, spedizione.cercaTratta(1));
        assertSame(galleria, spedizione.cercaTratta(3));
        assertEquals(67, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    void percorsoRifiutaCodiciDuplicatiEIndiciNonValidi() throws Exception {
        spedizione.aggiungiTratta(new Tratta(1, "Ingresso", 20), 0);

        assertThrows(TrattaDuplicataException.class,
                () -> spedizione.aggiungiTratta(
                        new Tratta(1, "Sala", 35), 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> spedizione.aggiungiTratta(
                        new Tratta(2, "Sala", 35), 2));
        assertEquals(20, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    void spostamentoPercorsoCambiaOrdineSenzaPerdereTratti()
            throws Exception {
        spedizione.aggiungiTratta(new Tratta(1, "Ingresso", 20), 0);
        spedizione.aggiungiTratta(new Tratta(2, "Sala", 35), 1);
        spedizione.aggiungiTratta(new Tratta(3, "Pozzo", 12), 2);

        spedizione.spostaTratta(3, 0);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;
        try {
            System.setOut(new PrintStream(output));
            spedizione.visualizzaPercorso();
        } finally {
            System.setOut(originale);
        }

        String visualizzazione = output.toString();
        assertTrue(visualizzazione.indexOf("Pozzo")
                < visualizzazione.indexOf("Ingresso"));
        assertTrue(visualizzazione.indexOf("Ingresso")
                < visualizzazione.indexOf("Sala"));
        assertEquals(67, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    void rimozioneTrattaInesistenteLanciaEccezione() {
        assertThrows(TrattaNonTrovataException.class,
                () -> spedizione.rimuoviTratta(99));
    }

    @Test
    void codaStrettoiaUsaOrdineFifo() throws Exception {
        Esploratore primo = new Esploratore(1, "Marta");
        Esploratore secondo = new Esploratore(2, "Luca");
        spedizione.accodaEsploratore(primo);
        spedizione.accodaEsploratore(secondo);

        assertSame(primo, spedizione.faiPassareProssimoEsploratore());
        assertSame(secondo, spedizione.faiPassareProssimoEsploratore());
    }

    @Test
    void codaRifiutaCodiceGiaInAttesaESollevaEccezioneSeVuota()
            throws Exception {
        spedizione.accodaEsploratore(new Esploratore(1, "Marta"));

        assertThrows(EsploratoreGiaInCodaException.class,
                () -> spedizione.accodaEsploratore(
                        new Esploratore(1, "Luca")));
        assertEquals("Marta",
                spedizione.faiPassareProssimoEsploratore().getNome());
        assertThrows(StrutturaVuotaException.class,
                spedizione::faiPassareProssimoEsploratore);
    }

    @Test
    void zainoUsaOrdineLifo() throws Exception {
        Attrezzo corda = new Attrezzo(1, "Corda", 4.5);
        Attrezzo martello = new Attrezzo(2, "Martello", 1.25);
        spedizione.caricaAttrezzo(corda);
        spedizione.caricaAttrezzo(martello);

        assertSame(martello, spedizione.usaAttrezzo(2));
        assertSame(corda, spedizione.usaAttrezzo(1));
        assertEquals(0, spedizione.calcolaPesoZaino(), 0.001);
    }

    @Test
    void attrezzoNonInCimaNonVieneRimosso() throws Exception {
        Attrezzo corda = new Attrezzo(1, "Corda", 4.5);
        Attrezzo martello = new Attrezzo(2, "Martello", 1.25);
        spedizione.caricaAttrezzo(corda);
        spedizione.caricaAttrezzo(martello);

        assertThrows(OperazioneNonConsentitaException.class,
                () -> spedizione.usaAttrezzo(1));
        assertEquals(5.75, spedizione.calcolaPesoZaino(), 0.001);
        assertSame(martello, spedizione.usaAttrezzo(2));
        assertSame(corda, spedizione.usaAttrezzo(1));
    }

    @Test
    void zainoVuotoECodiciDuplicatiSonoGestiti() throws Exception {
        assertThrows(StrutturaVuotaException.class,
                () -> spedizione.usaAttrezzo(1));
        spedizione.caricaAttrezzo(new Attrezzo(1, "Corda", 4.5));

        assertThrows(AttrezzoDuplicatoException.class,
                () -> spedizione.caricaAttrezzo(
                        new Attrezzo(1, "Corda di riserva", 3.0)));
        assertEquals(4.5, spedizione.calcolaPesoZaino(), 0.001);
    }
}
