import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Test della gestione degli ordini e delle eccezioni personalizzate. */
public class GestoreRistoranteTest {
    private GestoreRistorante gestore;

    @BeforeEach
    void creaGestoreNuovo() {
        gestore = new GestoreRistorante();
    }

    @Test
    void inserimentoOrdineConservaLoStessoOggetto() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);

        gestore.inserisciOrdine(ordine);

        assertSame(ordine, gestore.preparaProssimoOrdine());
    }

    @Test
    void inserimentoOrdineDuplicatoLanciaEccezione() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        OrdineDuplicatoException errore = assertThrows(
                OrdineDuplicatoException.class,
                () -> gestore.inserisciOrdine(
                        new Ordine(1, 6, "Luca", "Pasta", 1, 10)));

        assertTrue(errore.getMessage().contains("1"));
    }

    @Test
    void preparazioneRispettaOrdineFifo() throws Exception {
        Ordine primo = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine secondo = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(primo);
        gestore.inserisciOrdine(secondo);

        assertSame(primo, gestore.preparaProssimoOrdine());
        assertSame(secondo, gestore.preparaProssimoOrdine());
    }

    @Test
    void annullamentoReinserisceOrdineInTestaAllaCoda() throws Exception {
        Ordine primo = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine secondo = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(primo);
        gestore.inserisciOrdine(secondo);
        gestore.preparaProssimoOrdine();

        assertSame(primo, gestore.annullaUltimaPreparazione());
        assertSame(primo, gestore.preparaProssimoOrdine());
        assertSame(secondo, gestore.preparaProssimoOrdine());
    }

    @Test
    void consegnaTrasferisceOrdineNelloStackConsegna() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        gestore.preparaProssimoOrdine();

        assertSame(ordine, gestore.consegnaOrdine());
    }

    @Test
    void preparazioneConCodaVuotaLanciaEccezione() {
        assertThrows(StrutturaVuotaException.class,
                gestore::preparaProssimoOrdine);
    }

    @Test
    void annullamentoConStackVuotoLanciaEccezione() {
        assertThrows(StrutturaVuotaException.class,
                gestore::annullaUltimaPreparazione);
    }

    @Test
    void consegnaConStackVuotoLanciaEccezione() {
        assertThrows(StrutturaVuotaException.class,
                gestore::consegnaOrdine);
    }

    @Test
    void visualizzazioneDaPreparareNonModificaLaCoda() throws Exception {
        Ordine primo = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine secondo = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(primo);
        gestore.inserisciOrdine(secondo);

        gestore.visualizzaOrdiniDaPreparare();

        assertSame(primo, gestore.preparaProssimoOrdine());
        assertSame(secondo, gestore.preparaProssimoOrdine());
    }

    @Test
    void visualizzazioneProntiNonModificaLoStack() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        gestore.preparaProssimoOrdine();

        gestore.visualizzaOrdiniPronti();

        assertSame(ordine, gestore.consegnaOrdine());
    }

    @Test
    void visualizzazioneConsegnatiNonModificaLoStack() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        gestore.visualizzaOrdiniConsegnati();

        assertSame(ordine, gestore.cercaOrdine(1));
    }

    @Test
    void ricercaOrdineEsistenteRestituisceStessoOrdine() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);

        assertSame(ordine, gestore.cercaOrdine(1));
    }

    @Test
    void ricercaOrdineProntoMostraLoStatoPronto() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;

        try {
            System.setOut(new PrintStream(output));
            gestore.cercaOrdine(1);
        } finally {
            System.setOut(originale);
        }

        assertTrue(output.toString().contains("Pronto"));
    }

    @Test
    void ricercaOrdineConsegnatoMostraLoStatoConsegnato() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;

        try {
            System.setOut(new PrintStream(output));
            gestore.cercaOrdine(1);
        } finally {
            System.setOut(originale);
        }

        assertTrue(output.toString().contains("Consegnato"));
    }

    @Test
    void ricercaOrdineInesistenteLanciaEccezione() {
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.cercaOrdine(99));
    }

    @Test
    void ricercaVisualizzaLoStatoDaPreparare() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;

        try {
            System.setOut(new PrintStream(output));
            gestore.cercaOrdine(1);
        } finally {
            System.setOut(originale);
        }

        assertTrue(output.toString().contains("Da preparare"));
    }

    @Test
    void eliminaOrdineAncoraDaPreparare() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        gestore.eliminaOrdine(1);

        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.cercaOrdine(1));
    }

    @Test
    void eliminazioneOrdineInesistenteLanciaEccezione() {
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.eliminaOrdine(99));
    }

    @Test
    void eliminazioneOrdinePreparatoNonConsentita() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.eliminaOrdine(1));
    }

    @Test
    void eliminazioneOrdineConsegnatoNonConsentita() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.eliminaOrdine(1));
    }

    @Test
    void modificaQuantitaOrdineDaPreparare() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);

        gestore.modificaQuantita(1, 4);

        assertEquals(4, ordine.getQuantita());
        assertEquals(32, ordine.calcolaTotale(), 0.001);
    }

    @Test
    void modificaQuantitaNonValidaLanciaEccezione() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        assertThrows(IllegalArgumentException.class,
                () -> gestore.modificaQuantita(1, 0));
    }

    @Test
    void modificaPiattoEPrezzoOrdineDaPreparare() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);

        gestore.modificaPiatto(1, "Lasagna", 12);

        assertEquals("Lasagna", ordine.getPiatto());
        assertEquals(12, ordine.getPrezzo(), 0.001);
        assertEquals(24, ordine.calcolaTotale(), 0.001);
    }

    @Test
    void modificaOrdineInesistenteLanciaEccezione() {
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.modificaQuantita(99, 3));
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.modificaPiatto(99, "Pasta", 10));
    }

    @Test
    void modificaOrdinePreparatoNonConsentita() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.modificaQuantita(1, 3));
        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.modificaPiatto(1, "Pasta", 10));
    }

    @Test
    void modificaPiattoPrezzoNonValidoLanciaEccezione() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        assertThrows(IllegalArgumentException.class,
                () -> gestore.modificaPiatto(1, "Pasta", 0));
    }

    @Test
    void visualizzazioneOrdiniDelTavoloMostraSoloQuelliAssociati()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 6, "Luca", "Pasta", 1, 10));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originale = System.out;

        try {
            System.setOut(new PrintStream(output));
            gestore.visualizzaOrdiniTavolo(5);
        } finally {
            System.setOut(originale);
        }

        assertTrue(output.toString().contains("Pizza"));
        assertFalse(output.toString().contains("Pasta"));
    }

    @Test
    void calcoloContoTavoloSommaTuttiGliOrdini() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 5, "Anna", "Pasta", 1, 10));
        gestore.inserisciOrdine(
                new Ordine(3, 6, "Luca", "Dolce", 1, 5));

        assertEquals(26, gestore.calcolaContoTavolo(5), 0.001);
        assertEquals(5, gestore.calcolaContoTavolo(6), 0.001);
        assertEquals(0, gestore.calcolaContoTavolo(99), 0.001);
    }

    @Test
    void chiusuraContoConOrdiniNonConsegnatiNonConsentita()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.chiudiContoTavolo(5));
    }

    @Test
    void chiusuraContoDopoConsegnaRimuoveOrdiniDalSistema()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 5, "Anna", "Pasta", 1, 10));

        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        assertEquals(26, gestore.chiudiContoTavolo(5), 0.001);
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.cercaOrdine(1));
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.cercaOrdine(2));
    }

    @Test
    void chiusuraContoTavoloInesistenteNonModificaSistema()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        assertEquals(0, gestore.chiudiContoTavolo(99), 0.001);
        assertSame(1, gestore.cercaOrdine(1).getNumero());
    }

    @Test
    void inserimentoOrdineNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> gestore.inserisciOrdine(null));
    }

    @Test
    void duplicatoNonAggiungeUnSecondoOrdine() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        assertThrows(OrdineDuplicatoException.class,
                () -> gestore.inserisciOrdine(
                        new Ordine(1, 5, "Luca", "Pasta", 1, 10)));

        assertSame(1, gestore.cercaOrdine(1).getNumero());
        assertEquals(16, gestore.calcolaContoTavolo(5), 0.001);
    }

    @Test
    void preparazioneTreOrdiniMantienePrimaInprima() throws Exception {
        Ordine uno = new Ordine(1, 5, "Anna", "Pizza", 1, 8);
        Ordine due = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        Ordine tre = new Ordine(3, 5, "Anna", "Dolce", 1, 5);
        gestore.inserisciOrdine(uno);
        gestore.inserisciOrdine(due);
        gestore.inserisciOrdine(tre);

        assertSame(uno, gestore.preparaProssimoOrdine());
        assertSame(due, gestore.preparaProssimoOrdine());
        assertSame(tre, gestore.preparaProssimoOrdine());
        assertThrows(StrutturaVuotaException.class,
                gestore::preparaProssimoOrdine);
    }

    @Test
    void consegnaConTreOrdiniUsaLogicaLifo() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 1, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 5, "Anna", "Pasta", 1, 10));
        gestore.inserisciOrdine(
                new Ordine(3, 5, "Anna", "Dolce", 1, 5));
        gestore.preparaProssimoOrdine();
        gestore.preparaProssimoOrdine();
        gestore.preparaProssimoOrdine();

        assertEquals(3, gestore.consegnaOrdine().getNumero());
        assertEquals(2, gestore.consegnaOrdine().getNumero());
        assertEquals(1, gestore.consegnaOrdine().getNumero());
        assertThrows(StrutturaVuotaException.class,
                gestore::consegnaOrdine);
    }

    @Test
    void annullamentoOrdinePiuRecenteReinserisceOrdineCorretto()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 1, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 5, "Anna", "Pasta", 1, 10));
        gestore.preparaProssimoOrdine();
        gestore.preparaProssimoOrdine();

        Ordine annullato = gestore.annullaUltimaPreparazione();

        assertEquals(2, annullato.getNumero());
        assertEquals(2, gestore.preparaProssimoOrdine().getNumero());
        assertThrows(StrutturaVuotaException.class,
                gestore::preparaProssimoOrdine);
    }

    @Test
    void eliminazioneOrdineAnnullatoRitornaConsentita() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 1, 8));
        gestore.preparaProssimoOrdine();
        gestore.annullaUltimaPreparazione();

        gestore.eliminaOrdine(1);

        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.cercaOrdine(1));
    }

    @Test
    void modificaOrdineAnnullatoRitornaConsentita() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        gestore.preparaProssimoOrdine();
        gestore.annullaUltimaPreparazione();

        gestore.modificaQuantita(1, 3);
        gestore.modificaPiatto(1, "Lasagna", 12);

        assertEquals(3, ordine.getQuantita());
        assertEquals("Lasagna", ordine.getPiatto());
        assertEquals(36, ordine.calcolaTotale(), 0.001);
    }

    @Test
    void modificaOrdineConsegnatoNonConsentita() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.modificaQuantita(1, 3));
    }

    @Test
    void chiusuraContoConOrdineProntoNonConsentita() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.chiudiContoTavolo(5));
    }

    @Test
    void chiusuraRifiutataDaUnSoloOrdineNonConsegnato() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 5, "Anna", "Pasta", 1, 10));
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.chiudiContoTavolo(5));
        assertSame(1, gestore.cercaOrdine(1).getNumero());
        assertSame(2, gestore.cercaOrdine(2).getNumero());
    }

    @Test
    void chiusuraTavoloRimuoveSoloOrdiniDelTavolo() throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 6, "Luca", "Pasta", 1, 10));
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        Ordine secondo = gestore.cercaOrdine(2);
        assertEquals(16, gestore.chiudiContoTavolo(5), 0.001);
        assertSame(secondo, gestore.cercaOrdine(2));
        assertEquals(10, gestore.calcolaContoTavolo(6), 0.001);
    }

    @Test
    void calcoloContoConsideraAncheOrdiniProntiEConsegnati()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.inserisciOrdine(
                new Ordine(2, 5, "Anna", "Pasta", 1, 10));
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        assertEquals(26, gestore.calcolaContoTavolo(5), 0.001);
        assertEquals(16, gestore.cercaOrdine(1).calcolaTotale(), 0.001);
    }

    @Test
    void visualizzazioneStruttureVuoteNonLanciaEccezioni() {
        assertDoesNotThrow(gestore::visualizzaOrdiniDaPreparare);
        assertDoesNotThrow(gestore::visualizzaOrdiniPronti);
        assertDoesNotThrow(gestore::visualizzaOrdiniConsegnati);
        assertDoesNotThrow(() -> gestore.visualizzaOrdiniTavolo(5));
    }

    @Test
    void stessiIdentifierInTavoliDiversiRimangonoDuplicati()
            throws Exception {
        gestore.inserisciOrdine(
                new Ordine(1, 5, "Anna", "Pizza", 2, 8));

        assertThrows(OrdineDuplicatoException.class,
                () -> gestore.inserisciOrdine(
                        new Ordine(1, 6, "Luca", "Pasta", 1, 10)));
    }
}
