import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

/** Verifica casi limite e operazioni che non devono modificare le strutture. */
public class SpedizioneCasiLimiteTest {
    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    void spostamentiEPosizioniErrateConservanoIlPercorso() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Tratta prima = new Tratta(1, "Prima", 10);
        Tratta seconda = new Tratta(2, "Seconda", 20);
        Tratta terza = new Tratta(3, "Terza", 30);
        spedizione.aggiungiTratta(prima, 0);
        spedizione.aggiungiTratta(seconda, 1);
        spedizione.aggiungiTratta(terza, 2);

        spedizione.spostaTratta(1, 2);
        assertThrows(IndexOutOfBoundsException.class,
                () -> spedizione.spostaTratta(2, 3));
        assertThrows(IndexOutOfBoundsException.class,
                () -> spedizione.spostaTratta(2, -1));
        assertThrows(TrattaNonTrovataException.class,
                () -> spedizione.spostaTratta(99, 0));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;
        try {
            System.setOut(new PrintStream(output));
            spedizione.visualizzaPercorso();
        } finally {
            System.setOut(originale);
        }
        String testo = output.toString();
        assertTrue(testo.contains("Prima"));
        assertTrue(testo.contains("Seconda"));
        assertTrue(testo.contains("Terza"));
        assertTrue(testo.indexOf("Seconda") < testo.indexOf("Terza"));
        assertTrue(testo.indexOf("Terza") < testo.indexOf("Prima"));
        assertEquals(60, spedizione.calcolaLunghezzaTotale(), 0.001);
        assertSame(seconda, spedizione.rimuoviTratta(2));
        assertSame(terza, spedizione.rimuoviTratta(3));
        assertSame(prima, spedizione.rimuoviTratta(1));
        assertThrows(TrattaNonTrovataException.class,
                () -> spedizione.cercaTratta(1));
    }

    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    void visualizzazioniNonModificanoCodaEZaino() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Esploratore primo = new Esploratore(1, "Marta");
        Esploratore secondo = new Esploratore(2, "Luca");
        Attrezzo corda = new Attrezzo(1, "Corda", 4);
        Attrezzo lampada = new Attrezzo(2, "Lampada", 1);
        spedizione.accodaEsploratore(primo);
        spedizione.accodaEsploratore(secondo);
        spedizione.caricaAttrezzo(corda);
        spedizione.caricaAttrezzo(lampada);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;
        try {
            System.setOut(new PrintStream(output));
            spedizione.visualizzaCodaStrettoia();
            spedizione.visualizzaZaino();
        } finally {
            System.setOut(originale);
        }

        String testo = output.toString();
        assertTrue(testo.contains("Marta"));
        assertTrue(testo.contains("Luca"));
        assertTrue(testo.indexOf("Marta") < testo.indexOf("Luca"));
        assertTrue(testo.contains("Lampada"));
        assertTrue(testo.contains("Corda"));
        assertTrue(testo.indexOf("Lampada") < testo.indexOf("Corda"));
        assertSame(primo, spedizione.faiPassareProssimoEsploratore());
        assertSame(secondo, spedizione.faiPassareProssimoEsploratore());
        assertSame(lampada, spedizione.usaAttrezzo(2));
        assertSame(corda, spedizione.usaAttrezzo(1));
    }

    @Test
    void codiciPossonoEssereRiutilizzatiDopoRimozione() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        spedizione.accodaEsploratore(new Esploratore(1, "Marta"));
        spedizione.faiPassareProssimoEsploratore();
        spedizione.accodaEsploratore(new Esploratore(1, "Luca"));
        assertEquals("Luca", spedizione.faiPassareProssimoEsploratore().getNome());
        spedizione.caricaAttrezzo(new Attrezzo(1, "Corda", 2));
        spedizione.usaAttrezzo(1);
        spedizione.caricaAttrezzo(new Attrezzo(1, "Lampada", 1));
        assertEquals("Lampada", spedizione.usaAttrezzo(1).getNome());
    }

    @Test
    void rifiutaOggettiNullESetterInvalidiSenzaModificareIDati() {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        assertThrows(IllegalArgumentException.class,
                () -> spedizione.aggiungiTratta(null, 0));
        assertThrows(IllegalArgumentException.class,
                () -> spedizione.accodaEsploratore(null));
        assertThrows(IllegalArgumentException.class,
                () -> spedizione.caricaAttrezzo(null));
        Esploratore esploratore = new Esploratore(1, "Marta");
        Attrezzo attrezzo = new Attrezzo(1, "Corda", 2);
        assertThrows(IllegalArgumentException.class, () -> esploratore.setNome(null));
        assertThrows(IllegalArgumentException.class, () -> attrezzo.setPesoKg(-1));
        assertEquals("Marta", esploratore.getNome());
        assertEquals(2, attrezzo.getPesoKg(), 0.001);
    }

    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    void inserimentoInTestaCentroECodaRispettaLePosizioni() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        spedizione.aggiungiTratta(new Tratta(1, "Ingresso", 10), 0);
        spedizione.aggiungiTratta(new Tratta(3, "Uscita", 30), 1);
        spedizione.aggiungiTratta(new Tratta(2, "Sala", 20), 1);
        spedizione.aggiungiTratta(new Tratta(4, "Accesso", 5), 0);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;
        try {
            System.setOut(new PrintStream(output));
            spedizione.visualizzaPercorso();
        } finally {
            System.setOut(originale);
        }
        String testo = output.toString();
        assertTrue(testo.contains("Accesso"));
        assertTrue(testo.contains("Ingresso"));
        assertTrue(testo.contains("Sala"));
        assertTrue(testo.contains("Uscita"));
        assertTrue(testo.indexOf("Accesso") < testo.indexOf("Ingresso"));
        assertTrue(testo.indexOf("Ingresso") < testo.indexOf("Sala"));
        assertTrue(testo.indexOf("Sala") < testo.indexOf("Uscita"));
        assertEquals(65, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    void inserimentoConPosizioneNegativaNonAggiungeLaTratta() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        spedizione.aggiungiTratta(new Tratta(1, "Ingresso", 10), 0);

        assertThrows(IndexOutOfBoundsException.class,
                () -> spedizione.aggiungiTratta(new Tratta(2, "Sala", 20), -1));
        assertThrows(TrattaNonTrovataException.class, () -> spedizione.cercaTratta(2));
        assertEquals(10, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    void spostamentoAllaStessaPosizioneNonCambiaIlPercorso() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Tratta tratta = new Tratta(1, "Ingresso", 10);
        spedizione.aggiungiTratta(tratta, 0);

        spedizione.spostaTratta(1, 0);

        assertSame(tratta, spedizione.cercaTratta(1));
        assertEquals(10, spedizione.calcolaLunghezzaTotale(), 0.001);
        assertThrows(IndexOutOfBoundsException.class, () -> spedizione.spostaTratta(1, 1));
        assertSame(tratta, spedizione.cercaTratta(1));
    }

    @Test
    void rimuovereUnaTrattaAggiornaLaLunghezzaERendeRiutilizzabileIlCodice()
            throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Tratta tratta = new Tratta(1, "Ingresso", 10);
        spedizione.aggiungiTratta(tratta, 0);
        spedizione.aggiungiTratta(new Tratta(2, "Sala", 20), 1);

        assertSame(tratta, spedizione.rimuoviTratta(1));
        assertEquals(20, spedizione.calcolaLunghezzaTotale(), 0.001);
        assertThrows(TrattaNonTrovataException.class, () -> spedizione.cercaTratta(1));
        Tratta nuova = new Tratta(1, "Pozzo", 15);
        spedizione.aggiungiTratta(nuova, 0);
        assertSame(nuova, spedizione.cercaTratta(1));
        assertEquals(35, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    void visualizzarePercorsoVuotoNonImpedisceInserimenti() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;
        try {
            System.setOut(new PrintStream(output));
            spedizione.visualizzaPercorso();
        } finally {
            System.setOut(originale);
        }
        assertTrue(output.toString().contains("vuoto"));
        assertEquals(0, spedizione.calcolaLunghezzaTotale(), 0.001);
        spedizione.aggiungiTratta(new Tratta(1, "Ingresso", 10), 0);
        assertEquals(10, spedizione.calcolaLunghezzaTotale(), 0.001);
    }

    @Test
    void rifiutoDuplicatoInFondoAllaCodaNonAlteraOrdine() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Esploratore primo = new Esploratore(1, "Marta");
        Esploratore secondo = new Esploratore(2, "Luca");
        spedizione.accodaEsploratore(primo);
        spedizione.accodaEsploratore(secondo);

        assertThrows(EsploratoreGiaInCodaException.class,
                () -> spedizione.accodaEsploratore(new Esploratore(2, "Anna")));
        assertSame(primo, spedizione.faiPassareProssimoEsploratore());
        assertSame(secondo, spedizione.faiPassareProssimoEsploratore());
        assertThrows(StrutturaVuotaException.class, spedizione::faiPassareProssimoEsploratore);
    }

    @Test
    void codiciUgualiInStruttureDiverseNonSonoDuplicati() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        spedizione.aggiungiTratta(new Tratta(1, "Sala", 10), 0);
        spedizione.accodaEsploratore(new Esploratore(1, "Marta"));
        spedizione.caricaAttrezzo(new Attrezzo(1, "Corda", 2));

        assertEquals("Sala", spedizione.cercaTratta(1).getNome());
        assertEquals("Marta", spedizione.faiPassareProssimoEsploratore().getNome());
        assertEquals("Corda", spedizione.usaAttrezzo(1).getNome());
    }

    @Test
    void rifiutoDiCodiceAssenteNelloZainoNonRimuoveAttrezzi() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Attrezzo corda = new Attrezzo(1, "Corda", 4);
        Attrezzo lampada = new Attrezzo(2, "Lampada", 1);
        spedizione.caricaAttrezzo(corda);
        spedizione.caricaAttrezzo(lampada);

        assertThrows(OperazioneNonConsentitaException.class, () -> spedizione.usaAttrezzo(99));
        assertSame(lampada, spedizione.usaAttrezzo(2));
        assertSame(corda, spedizione.usaAttrezzo(1));
        assertThrows(StrutturaVuotaException.class, () -> spedizione.usaAttrezzo(99));
    }

    @Test
    void attrezzoDuplicatoInFondoNonAlteraLoZaino() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        Attrezzo corda = new Attrezzo(1, "Corda", 4);
        Attrezzo lampada = new Attrezzo(2, "Lampada", 1);
        spedizione.caricaAttrezzo(corda);
        spedizione.caricaAttrezzo(lampada);

        assertThrows(AttrezzoDuplicatoException.class,
                () -> spedizione.caricaAttrezzo(new Attrezzo(1, "Altra corda", 3)));
        assertEquals(5, spedizione.calcolaPesoZaino(), 0.001);
        assertSame(lampada, spedizione.usaAttrezzo(2));
        assertSame(corda, spedizione.usaAttrezzo(1));
    }

    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    void visualizzazioniVuoteNonImpedisconoUsoSuccessivo() throws Exception {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;
        try {
            System.setOut(new PrintStream(output));
            spedizione.visualizzaCodaStrettoia();
            spedizione.visualizzaZaino();
        } finally {
            System.setOut(originale);
        }
        assertTrue(output.toString().contains("coda alla strettoia"));
        assertTrue(output.toString().contains("zaino"));
        Esploratore esploratore = new Esploratore(1, "Marta");
        Attrezzo attrezzo = new Attrezzo(1, "Corda", 2);
        spedizione.accodaEsploratore(esploratore);
        spedizione.caricaAttrezzo(attrezzo);
        assertSame(esploratore, spedizione.faiPassareProssimoEsploratore());
        assertSame(attrezzo, spedizione.usaAttrezzo(1));
    }
}
