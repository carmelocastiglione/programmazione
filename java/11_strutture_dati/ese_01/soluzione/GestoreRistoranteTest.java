import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GestoreRistoranteTest {
    private GestoreRistorante gestore;

    @BeforeEach
    void nuovoGestore() {
        gestore = new GestoreRistorante();
    }

    @Test
    void creazioneOrdineCorretto() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8.50);
        assertEquals(1, ordine.getNumero());
        assertEquals(5, ordine.getNumeroTavolo());
        assertEquals("Anna", ordine.getNomeCliente());
        assertEquals("Pizza", ordine.getPiatto());
        assertEquals(2, ordine.getQuantita());
        assertEquals(8.50, ordine.getPrezzo());
    }

    @Test
    void calcoloTotale() {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 3, 8.50);
        assertEquals(25.50, ordine.calcolaTotale(), 0.001);
    }

    @Test
    void creazioneOrdineDatiInvalidiLanciaEccezione() {
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(0, 5, "Anna", "Pizza", 2, 8));
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, "Anna", "Pizza", 0, 8));
        assertThrows(IllegalArgumentException.class,
                () -> new Ordine(1, 5, "Anna", "Pizza", 2, 0));
    }

    @Test
    void inserimentoConservaLoStessoOggetto() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        assertSame(ordine, gestore.getTuttiOrdini().getFirst());
        assertSame(ordine, gestore.getOrdiniDaPreparare().getFirst());
    }

    @Test
    void duplicatoLanciaEccezione() throws Exception {
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        assertThrows(OrdineDuplicatoException.class,
                () -> gestore.inserisciOrdine(
                        new Ordine(1, 6, "Luca", "Pasta", 1, 10)));
        assertEquals(1, gestore.getTuttiOrdini().size());
    }

    @Test
    void preparazioneRispettaFifo() throws Exception {
        Ordine primo = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine secondo = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(primo);
        gestore.inserisciOrdine(secondo);
        assertSame(primo, gestore.preparaProssimoOrdine());
        assertSame(secondo, gestore.preparaProssimoOrdine());
        assertEquals(0, gestore.getOrdiniDaPreparare().size());
    }

    @Test
    void annullamentoReinserisceInTestaAllaCoda() throws Exception {
        Ordine primo = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine secondo = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(primo);
        gestore.inserisciOrdine(secondo);
        gestore.preparaProssimoOrdine();
        gestore.annullaUltimaPreparazione();
        assertSame(primo, gestore.getOrdiniDaPreparare().getFirst());
    }

    @Test
    void consegnaSpostaOrdineNelStackConsegna() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        gestore.preparaProssimoOrdine();
        assertSame(ordine, gestore.consegnaOrdine());
        assertTrue(gestore.getOrdiniPronti().isEmpty());
        assertSame(ordine, gestore.getOrdiniConsegnati().getFirst());
    }

    @Test
    void struttureVuoteLancianoEccezioni() {
        assertThrows(StrutturaVuotaException.class,
                gestore::preparaProssimoOrdine);
        assertThrows(StrutturaVuotaException.class,
                gestore::annullaUltimaPreparazione);
        assertThrows(StrutturaVuotaException.class,
                gestore::consegnaOrdine);
    }

    @Test
    void ricercaOrdineEsistenteRestituisceRiferimento() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        assertSame(ordine, gestore.cercaOrdine(1));
    }

    @Test
    void ricercaOrdineInesistenteLanciaEccezione() {
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.cercaOrdine(99));
    }

    @Test
    void eliminaOrdineDaPreparare() throws Exception {
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.eliminaOrdine(1);
        assertTrue(gestore.getTuttiOrdini().isEmpty());
        assertTrue(gestore.getOrdiniDaPreparare().isEmpty());
    }

    @Test
    void eliminaInesistenteLanciaEccezione() {
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.eliminaOrdine(99));
    }

    @Test
    void impossibileEliminareOrdinePreparato() throws Exception {
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();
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
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        assertThrows(IllegalArgumentException.class,
                () -> gestore.modificaQuantita(1, 0));
    }

    @Test
    void modificaPiattoPrezzoOrdineDaPreparare() throws Exception {
        Ordine ordine = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        gestore.inserisciOrdine(ordine);
        gestore.modificaPiatto(1, "Lasagna", 12);
        assertEquals("Lasagna", ordine.getPiatto());
        assertEquals(12, ordine.getPrezzo(), 0.001);
    }

    @Test
    void modificaInesistenteLanciaEccezione() {
        assertThrows(OrdineNonTrovatoException.class,
                () -> gestore.modificaQuantita(99, 3));
    }

    @Test
    void modificaOrdinePreparatoNonConsentita() throws Exception {
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        gestore.preparaProssimoOrdine();
        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.modificaQuantita(1, 3));
        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.modificaPiatto(1, "Pasta", 10));
    }

    @Test
    void ordiniDelTavoloRestanoAssociatiAiTreStati() throws Exception {
        Ordine uno = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine due = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(uno);
        gestore.inserisciOrdine(due);
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();
        assertEquals(26, gestore.calcolaContoTavolo(5), 0.001);
    }

    @Test
    void chiusuraRifiutataConOrdiniNonConsegnati() throws Exception {
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        assertThrows(OperazioneNonConsentitaException.class,
                () -> gestore.chiudiContoTavolo(5));
    }

    @Test
    void chiusuraTavoloTuttiConsegnatiRimuoveTutto() throws Exception {
        Ordine uno = new Ordine(1, 5, "Anna", "Pizza", 2, 8);
        Ordine due = new Ordine(2, 5, "Anna", "Pasta", 1, 10);
        gestore.inserisciOrdine(uno);
        gestore.inserisciOrdine(due);
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();
        gestore.preparaProssimoOrdine();
        gestore.consegnaOrdine();

        assertEquals(26, gestore.chiudiContoTavolo(5), 0.001);
        assertTrue(gestore.getTuttiOrdini().isEmpty());
        assertTrue(gestore.getOrdiniDaPreparare().isEmpty());
        assertTrue(gestore.getOrdiniPronti().isEmpty());
        assertTrue(gestore.getOrdiniConsegnati().isEmpty());
    }

    @Test
    void chiusuraTavoloInesistenteNonModificaStato() throws Exception {
        gestore.inserisciOrdine(new Ordine(1, 5, "Anna", "Pizza", 2, 8));
        assertEquals(0, gestore.chiudiContoTavolo(99), 0.001);
        assertEquals(1, gestore.getTuttiOrdini().size());
    }
}
