import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/** Ogni caso crea i propri interventi e verifica un comportamento specifico. */
public class InterventiTest {
    @Test
    void interventoEUnaClasseAstratta() {
        assertTrue(Modifier.isAbstract(Intervento.class.getModifiers()));
    }

    @Test
    void interventoImplementaStimabile() {
        assertTrue(Stimabile.class.isAssignableFrom(Intervento.class));
    }

    @Test
    void sanitarioEUnIntervento() {
        assertTrue(Intervento.class.isAssignableFrom(InterventoSanitario.class));
    }

    @Test
    void antincendioEUnIntervento() {
        assertTrue(Intervento.class.isAssignableFrom(InterventoAntincendio.class));
    }

    @Test
    void tecnicoEUnIntervento() {
        assertTrue(Intervento.class.isAssignableFrom(InterventoTecnico.class));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void costruttoreRifiutaCodiceNonValido(String codice) {
        assertThrows(DatoNonValidoException.class,
            () -> new InterventoSanitario(codice, "Nord", 1, 1));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void costruttoreRifiutaZonaNonValida(String zona) {
        assertThrows(DatoNonValidoException.class,
            () -> new InterventoTecnico("T", zona, 1, 1));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 6})
    void costruttoreRifiutaUrgenzaFuoriLimite(int urgenza) {
        assertThrows(DatoNonValidoException.class,
            () -> new InterventoAntincendio("A", "Sud", urgenza, 10));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5})
    void costruttoreAccettaLimitiUrgenza(int urgenza) throws DatoNonValidoException {
        Intervento i = new InterventoSanitario("S", "Nord", urgenza, 1);
        assertEquals(urgenza, i.getUrgenza());
    }

    @Test
    void codiceEZonaSonoConservatiSenzaModifiche() throws DatoNonValidoException {
        Intervento i = new InterventoTecnico(" T ", " Centro ", 1, 1);
        assertAll(
            () -> assertEquals(" T ", i.getCodice()),
            () -> assertEquals(" Centro ", i.getZona()));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5})
    void setterUrgenzaAccettaLimiti(int urgenza) throws DatoNonValidoException {
        Intervento i = new InterventoTecnico("T", "Centro", 3, 1);
        i.setUrgenza(urgenza);
        assertEquals(urgenza, i.getUrgenza());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 6})
    void setterUrgenzaRifiutaValoreESenzaCambiareStato(int urgenza)
            throws DatoNonValidoException {
        Intervento i = new InterventoTecnico("T", "Centro", 3, 1);
        assertThrows(DatoNonValidoException.class, () -> i.setUrgenza(urgenza));
        assertEquals(3, i.getUrgenza());
    }

    @Test
    void descrizioneContieneDatiComuniETipo() throws DatoNonValidoException {
        Intervento i = new InterventoSanitario("S1", "Nord", 3, 2);
        String descrizione = i.toString();
        assertAll(
            () -> assertTrue(descrizione.contains("S1")),
            () -> assertTrue(descrizione.contains("Nord")),
            () -> assertTrue(descrizione.contains("3")),
            () -> assertTrue(descrizione.contains("Sanitario")));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10})
    void sanitarioAccettaLimitiPersone(int persone) throws DatoNonValidoException {
        InterventoSanitario i = new InterventoSanitario("S", "Nord", 1, persone);
        assertEquals(persone, i.getPersone());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 11})
    void sanitarioRifiutaPersoneNonValideNelCostruttore(int persone) {
        assertThrows(DatoNonValidoException.class,
            () -> new InterventoSanitario("S", "Nord", 1, persone));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10})
    void sanitarioAggiornaPersoneValide(int persone) throws DatoNonValidoException {
        InterventoSanitario i = new InterventoSanitario("S", "Nord", 1, 5);
        i.setPersone(persone);
        assertEquals(persone, i.getPersone());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 11})
    void sanitarioNonModificaPersoneNonValide(int persone) throws DatoNonValidoException {
        InterventoSanitario i = new InterventoSanitario("S", "Nord", 1, 5);
        assertThrows(DatoNonValidoException.class, () -> i.setPersone(persone));
        assertEquals(5, i.getPersone());
    }

    @Test
    void sanitarioRestituisceTipo() throws DatoNonValidoException {
        Intervento i = new InterventoSanitario("S", "Nord", 3, 2);
        assertEquals("Sanitario", i.getTipo());
    }

    @Test
    void sanitarioCalcolaPriorita() throws DatoNonValidoException {
        Intervento i = new InterventoSanitario("S", "Nord", 3, 2);
        assertEquals(34, i.calcolaPriorita());
    }

    @Test
    void sanitarioCalcolaDurataTramiteInterfaccia() throws DatoNonValidoException {
        Stimabile i = new InterventoSanitario("S", "Nord", 3, 2);
        assertEquals(30, i.calcolaTempoStimato());
    }

    @Test
    void sanitarioRicalcolaPrioritaDopoModifica() throws DatoNonValidoException {
        InterventoSanitario i = new InterventoSanitario("S", "Nord", 1, 1);
        i.setUrgenza(5);
        i.setPersone(10);
        assertEquals(70, i.calcolaPriorita());
    }

    @Test
    void sanitarioRicalcolaDurataDopoModifica() throws DatoNonValidoException {
        InterventoSanitario i = new InterventoSanitario("S", "Nord", 1, 1);
        i.setPersone(10);
        assertEquals(70, i.calcolaTempoStimato());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 100})
    void antincendioAccettaLimitiArea(int area) throws DatoNonValidoException {
        InterventoAntincendio i = new InterventoAntincendio("A", "Sud", 1, area);
        assertEquals(area, i.getArea());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 101})
    void antincendioRifiutaAreaNonValidaNelCostruttore(int area) {
        assertThrows(DatoNonValidoException.class,
            () -> new InterventoAntincendio("A", "Sud", 1, area));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 100})
    void antincendioAggiornaAreaValida(int area) throws DatoNonValidoException {
        InterventoAntincendio i = new InterventoAntincendio("A", "Sud", 1, 50);
        i.setArea(area);
        assertEquals(area, i.getArea());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 101})
    void antincendioNonModificaAreaNonValida(int area) throws DatoNonValidoException {
        InterventoAntincendio i = new InterventoAntincendio("A", "Sud", 1, 50);
        assertThrows(DatoNonValidoException.class, () -> i.setArea(area));
        assertEquals(50, i.getArea());
    }

    @Test
    void antincendioRestituisceTipo() throws DatoNonValidoException {
        Intervento i = new InterventoAntincendio("A", "Sud", 2, 50);
        assertEquals("Antincendio", i.getTipo());
    }

    @Test
    void antincendioCalcolaPrioritaConDivisioneIntera() throws DatoNonValidoException {
        Intervento i = new InterventoAntincendio("A", "Sud", 2, 59);
        assertEquals(25, i.calcolaPriorita());
    }

    @Test
    void antincendioCalcolaDurataConDivisioneIntera() throws DatoNonValidoException {
        Stimabile i = new InterventoAntincendio("A", "Sud", 2, 51);
        assertEquals(45, i.calcolaTempoStimato());
    }

    @Test
    void antincendioRicalcolaPrioritaDopoModifica() throws DatoNonValidoException {
        InterventoAntincendio i = new InterventoAntincendio("A", "Sud", 1, 1);
        i.setArea(100);
        assertEquals(20, i.calcolaPriorita());
    }

    @Test
    void antincendioRicalcolaDurataDopoModifica() throws DatoNonValidoException {
        InterventoAntincendio i = new InterventoAntincendio("A", "Sud", 1, 1);
        i.setArea(99);
        assertEquals(69, i.calcolaTempoStimato());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3})
    void tecnicoAccettaLimitiGuasto(int livello) throws DatoNonValidoException {
        InterventoTecnico i = new InterventoTecnico("T", "Centro", 1, livello);
        assertEquals(livello, i.getLivelloGuasto());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 4})
    void tecnicoRifiutaGuastoNonValidoNelCostruttore(int livello) {
        assertThrows(DatoNonValidoException.class,
            () -> new InterventoTecnico("T", "Centro", 1, livello));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3})
    void tecnicoAggiornaGuastoValido(int livello) throws DatoNonValidoException {
        InterventoTecnico i = new InterventoTecnico("T", "Centro", 1, 2);
        i.setLivelloGuasto(livello);
        assertEquals(livello, i.getLivelloGuasto());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 4})
    void tecnicoNonModificaGuastoNonValido(int livello) throws DatoNonValidoException {
        InterventoTecnico i = new InterventoTecnico("T", "Centro", 1, 2);
        assertThrows(DatoNonValidoException.class, () -> i.setLivelloGuasto(livello));
        assertEquals(2, i.getLivelloGuasto());
    }

    @Test
    void tecnicoRestituisceTipo() throws DatoNonValidoException {
        Intervento i = new InterventoTecnico("T", "Centro", 4, 3);
        assertEquals("Tecnico", i.getTipo());
    }

    @Test
    void tecnicoCalcolaPriorita() throws DatoNonValidoException {
        Intervento i = new InterventoTecnico("T", "Centro", 4, 3);
        assertEquals(49, i.calcolaPriorita());
    }

    @Test
    void tecnicoCalcolaDurataTramiteInterfaccia() throws DatoNonValidoException {
        Stimabile i = new InterventoTecnico("T", "Centro", 4, 3);
        assertEquals(70, i.calcolaTempoStimato());
    }

    @Test
    void tecnicoRicalcolaPrioritaDopoModifica() throws DatoNonValidoException {
        InterventoTecnico i = new InterventoTecnico("T", "Centro", 1, 1);
        i.setLivelloGuasto(3);
        assertEquals(19, i.calcolaPriorita());
    }

    @Test
    void tecnicoRicalcolaDurataDopoModifica() throws DatoNonValidoException {
        InterventoTecnico i = new InterventoTecnico("T", "Centro", 1, 1);
        i.setLivelloGuasto(3);
        assertEquals(70, i.calcolaTempoStimato());
    }
}
