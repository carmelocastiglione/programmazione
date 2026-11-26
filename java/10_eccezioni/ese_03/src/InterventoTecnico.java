/**
 * Intervento tecnico: dichiara l'attributo privato int livelloGuasto.
 * Gli attributi codice, zona e urgenza sono ereditati e non vanno ridichiarati.
 */
public class InterventoTecnico extends Intervento {
    /**
     * Inizializza i dati ereditati tramite super e il livello del guasto.
     * @param codice identificativo non null, non vuoto e non composto solo da spazi
     * @param zona zona non null, non vuota e non composta solo da spazi
     * @param urgenza livello da 1 a 5, estremi inclusi
     * @param livelloGuasto livello da 1 a 3, estremi inclusi
     * @throws DatoNonValidoException se uno dei dati comuni o il livello del guasto non e valido
     */
    public InterventoTecnico(String codice, String zona, int urgenza, int livelloGuasto)
            throws DatoNonValidoException {
        super(codice, zona, urgenza);
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il livello del guasto. */
    public int getLivelloGuasto() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il livello del guasto.
     * @param livelloGuasto nuovo livello da 1 a 3, estremi inclusi
     * @throws DatoNonValidoException se fuori intervallo; non modificare il valore precedente
     */
    public void setLivelloGuasto(int livelloGuasto) throws DatoNonValidoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce "Tecnico". */
    public String getTipo() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce urgenza * 10 + livelloGuasto * 3, usando i valori correnti. */
    public int calcolaPriorita() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce la durata in minuti: 10 + livelloGuasto * 20, usando il valore corrente. */
    public int calcolaTempoStimato() {
        throw new UnsupportedOperationException("Da completare");
    }
}
