import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** I test del centro usano interventi controllati e uno stato nuovo per ogni caso. */
public class CentroEmergenzeTest {
    private static class InterventoFittizio extends Intervento {
        private final String codice;
        private final String tipo;
        private int priorita;
        private int durata;

        InterventoFittizio(String codice, String tipo, int priorita, int durata)
                throws DatoNonValidoException {
            super(codice, "Zona", 1);
            this.codice = codice;
            this.tipo = tipo;
            this.priorita = priorita;
            this.durata = durata;
        }

        @Override
        public String getCodice() {
            return codice;
        }

        @Override
        public String getTipo() {
            return tipo;
        }

        @Override
        public int calcolaPriorita() {
            return priorita;
        }

        @Override
        public int calcolaTempoStimato() {
            return durata;
        }
    }

    private InterventoFittizio intervento(String codice, String tipo, int priorita, int durata)
            throws DatoNonValidoException {
        return new InterventoFittizio(codice, tipo, priorita, durata);
    }

    private CentroEmergenze centroPieno() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        for (int n = 0; n < 20; n++) {
            centro.aggiungiIntervento(intervento("T" + n, "Tecnico", n, 30));
        }
        return centro;
    }

    @Test
    void nuovoCentroConservaNome() {
        assertEquals("Centrale", new CentroEmergenze("Centrale").getNome());
    }

    @Test
    void nuovoCentroNonContieneInterventi() {
        assertEquals(0, new CentroEmergenze("Centrale").getNumeroInterventi());
    }

    @Test
    void nuovoCentroRestituisceArrayVuoto() {
        assertEquals(0, new CentroEmergenze("Centrale").getInterventi().length);
    }

    @Test
    void aggiuntaIncrementaConteggio() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 20, 30));
        assertEquals(1, centro.getNumeroInterventi());
    }

    @Test
    void aggiuntaConservaOrdineERiferimenti() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento a = intervento("A", "Antincendio", 20, 40);
        Intervento t = intervento("T", "Tecnico", 30, 60);
        centro.aggiungiIntervento(a);
        centro.aggiungiIntervento(t);
        assertArrayEquals(new Intervento[] {a, t}, centro.getInterventi());
    }

    @Test
    void aggiuntaNullLanciaEccezioneSenzaModificareCentro() {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        assertThrows(DatoNonValidoException.class, () -> centro.aggiungiIntervento(null));
        assertEquals(0, centro.getNumeroInterventi());
    }

    @Test
    void duplicatoLanciaEccezioneSenzaModificareCentro() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento originale = intervento("X", "Sanitario", 20, 30);
        centro.aggiungiIntervento(originale);
        Intervento duplicato = intervento(new String("X"), "Tecnico", 40, 50);
        assertThrows(CodiceDuplicatoException.class, () -> centro.aggiungiIntervento(duplicato));
        assertArrayEquals(new Intervento[] {originale}, centro.getInterventi());
    }

    @Test
    void codiciDiversiPerMaiuscoleSonoDistinti() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("X", "Sanitario", 20, 30));
        centro.aggiungiIntervento(intervento("x", "Tecnico", 40, 50));
        assertEquals(2, centro.getNumeroInterventi());
    }

    @Test
    void codiciDiversiPerSpaziSonoDistinti() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("X", "Sanitario", 20, 30));
        centro.aggiungiIntervento(intervento(" X ", "Tecnico", 40, 50));
        assertEquals(2, centro.getNumeroInterventi());
    }

    @Test
    void centroAccettaVentiInterventi() throws Exception {
        assertEquals(20, centroPieno().getNumeroInterventi());
    }

    @Test
    void centroPienoRifiutaNuovoCodiceSenzaModificareStato() throws Exception {
        CentroEmergenze centro = centroPieno();
        Intervento nuovo = intervento("Nuovo", "Tecnico", 1, 30);
        assertThrows(CentroPienoException.class, () -> centro.aggiungiIntervento(nuovo));
        assertEquals(20, centro.getNumeroInterventi());
    }

    @Test
    void duplicatoHaPrecedenzaSulCentroPieno() throws Exception {
        CentroEmergenze centro = centroPieno();
        Intervento duplicato = intervento("T0", "Tecnico", 1, 30);
        assertThrows(CodiceDuplicatoException.class, () -> centro.aggiungiIntervento(duplicato));
    }

    @Test
    void nullHaPrecedenzaSulCentroPieno() throws Exception {
        CentroEmergenze centro = centroPieno();
        assertThrows(DatoNonValidoException.class, () -> centro.aggiungiIntervento(null));
    }

    @Test
    void ricercaUsaIlContenutoDelCodice() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento i = intervento("S1", "Sanitario", 20, 30);
        centro.aggiungiIntervento(i);
        assertSame(i, centro.cercaIntervento(new String("S1")));
    }

    @Test
    void ricercaRifiutaCodiceAssente() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 20, 30));
        assertThrows(InterventoNonTrovatoException.class, () -> centro.cercaIntervento("X"));
    }

    @Test
    void ricercaNullNonTrovaInterventiAncheSeCentroNonVuoto() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 20, 30));
        assertThrows(InterventoNonTrovatoException.class, () -> centro.cercaIntervento(null));
    }

    @Test
    void ricercaDistingueMaiuscoleMinuscoleESpazi() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("X", "Tecnico", 20, 30));
        assertAll(
            () -> assertThrows(InterventoNonTrovatoException.class, () -> centro.cercaIntervento("x")),
            () -> assertThrows(InterventoNonTrovatoException.class, () -> centro.cercaIntervento(" X ")));
    }

    @Test
    void rimozioneEliminaElementoEAggiornaConteggio() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 20, 30));
        centro.rimuoviIntervento(new String("S"));
        assertEquals(0, centro.getNumeroInterventi());
        assertEquals(0, centro.getInterventi().length);
    }

    @Test
    void rimozioneCentraleMantieneOrdine() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento primo = intervento("1", "Tecnico", 1, 30);
        Intervento secondo = intervento("2", "Tecnico", 2, 30);
        Intervento terzo = intervento("3", "Tecnico", 3, 30);
        centro.aggiungiIntervento(primo);
        centro.aggiungiIntervento(secondo);
        centro.aggiungiIntervento(terzo);
        centro.rimuoviIntervento("2");
        assertArrayEquals(new Intervento[] {primo, terzo}, centro.getInterventi());
    }

    @Test
    void rimozionePrimoMantieneOrdine() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento primo = intervento("1", "Tecnico", 1, 30);
        Intervento secondo = intervento("2", "Tecnico", 2, 30);
        Intervento terzo = intervento("3", "Tecnico", 3, 30);
        centro.aggiungiIntervento(primo);
        centro.aggiungiIntervento(secondo);
        centro.aggiungiIntervento(terzo);
        centro.rimuoviIntervento("1");
        assertArrayEquals(new Intervento[] {secondo, terzo}, centro.getInterventi());
    }

    @Test
    void rimozioneAssenteNonModificaCentro() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento i = intervento("S", "Sanitario", 20, 30);
        centro.aggiungiIntervento(i);
        assertThrows(InterventoNonTrovatoException.class, () -> centro.rimuoviIntervento("X"));
        assertArrayEquals(new Intervento[] {i}, centro.getInterventi());
    }

    @Test
    void rimozioneNullNonTrovaInterventi() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 20, 30));
        assertThrows(InterventoNonTrovatoException.class, () -> centro.rimuoviIntervento(null));
    }

    @Test
    void postoLiberatoPuoEssereRiutilizzato() throws Exception {
        CentroEmergenze centro = centroPieno();
        centro.rimuoviIntervento("T10");
        Intervento nuovo = intervento("Nuovo", "Tecnico", 1, 30);
        centro.aggiungiIntervento(nuovo);
        Intervento[] presenti = centro.getInterventi();
        assertEquals(20, presenti.length);
        assertEquals("T11", presenti[10].getCodice());
        assertSame(nuovo, presenti[19]);
    }

    @Test
    void modificaArrayRestituitoNonModificaCentro() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento i = intervento("S", "Sanitario", 20, 30);
        centro.aggiungiIntervento(i);
        Intervento[] copia = centro.getInterventi();
        copia[0] = null;
        assertSame(i, centro.getInterventi()[0]);
    }

    @Test
    void getInterventiRestituisceUnNuovoArrayAncheSeVuoto() {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        assertNotSame(centro.getInterventi(), centro.getInterventi());
    }

    @Test
    void urgenteSuCentroVuotoLanciaEccezione() {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        assertThrows(InterventoNonTrovatoException.class, centro::getInterventoPiuUrgente);
    }

    @Test
    void urgenteUsaPrioritaPolimorfica() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 34, 30));
        Intervento massimo = intervento("T", "Tecnico", 49, 70);
        centro.aggiungiIntervento(massimo);
        centro.aggiungiIntervento(intervento("A", "Antincendio", 25, 45));
        assertSame(massimo, centro.getInterventoPiuUrgente());
    }

    @Test
    void urgenteAPrioritaUgualeSceglieIlPrimo() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento primo = intervento("S", "Sanitario", 40, 30);
        centro.aggiungiIntervento(primo);
        centro.aggiungiIntervento(intervento("A", "Antincendio", 40, 45));
        assertSame(primo, centro.getInterventoPiuUrgente());
    }

    @Test
    void urgenteRicalcolaPrioritaCorrenti() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        InterventoFittizio primo = intervento("S", "Sanitario", 20, 30);
        centro.aggiungiIntervento(primo);
        centro.aggiungiIntervento(intervento("T", "Tecnico", 40, 70));
        primo.priorita = 50;
        assertSame(primo, centro.getInterventoPiuUrgente());
    }

    @Test
    void tempoMedioSuCentroVuotoLanciaEccezione() {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        assertThrows(InterventoNonTrovatoException.class, centro::calcolaTempoMedio);
    }

    @Test
    void tempoMedioUsaDuratePolimorficheSenzaTroncamento() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S", "Sanitario", 34, 30));
        centro.aggiungiIntervento(intervento("A", "Antincendio", 25, 45));
        centro.aggiungiIntervento(intervento("T", "Tecnico", 49, 70));
        assertEquals(145.0 / 3, centro.calcolaTempoMedio(), 0.00001);
    }

    @Test
    void tempoMedioUsaDurateCorrenti() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        InterventoFittizio i = intervento("S", "Sanitario", 20, 30);
        centro.aggiungiIntervento(i);
        i.durata = 70;
        assertEquals(70.0, centro.calcolaTempoMedio(), 0.00001);
    }

    @Test
    void contaPerTipoContaSoloIlTipoRichiesto() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("S1", "Sanitario", 20, 30));
        centro.aggiungiIntervento(intervento("T", "Tecnico", 30, 70));
        centro.aggiungiIntervento(intervento("S2", "Sanitario", 40, 50));
        assertEquals(2, centro.contaPerTipo("Sanitario"));
    }

    @Test
    void contaPerTipoSconosciutoRestituisceZero() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("T", "Tecnico", 30, 70));
        assertEquals(0, centro.contaPerTipo("tecnico"));
    }

    @Test
    void contaPerTipoNullRestituisceZero() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("T", "Tecnico", 30, 70));
        assertEquals(0, centro.contaPerTipo(null));
    }

    @Test
    void descrizioneContieneNomeEConteggio() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        centro.aggiungiIntervento(intervento("T", "Tecnico", 30, 70));
        String descrizione = centro.toString();
        assertAll(
            () -> assertTrue(descrizione.contains("Centrale")),
            () -> assertTrue(descrizione.contains("Interventi totali: 1")));
    }

    @Test
    void centroGestisceInsiemeISottotipiReali() throws Exception {
        CentroEmergenze centro = new CentroEmergenze("Centrale");
        Intervento s = new InterventoSanitario("S", "Nord", 3, 2);
        Intervento a = new InterventoAntincendio("A", "Sud", 2, 50);
        Intervento t = new InterventoTecnico("T", "Centro", 4, 3);
        centro.aggiungiIntervento(s);
        centro.aggiungiIntervento(a);
        centro.aggiungiIntervento(t);
        assertAll(
            () -> assertSame(t, centro.getInterventoPiuUrgente()),
            () -> assertEquals(145.0 / 3, centro.calcolaTempoMedio(), 0.00001),
            () -> assertEquals(1, centro.contaPerTipo("Sanitario")),
            () -> assertEquals(1, centro.contaPerTipo("Antincendio")),
            () -> assertEquals(1, centro.contaPerTipo("Tecnico")));
    }
}
