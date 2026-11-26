/**
 * Intervento sanitario: dichiara l'attributo privato int persone.
 * Gli attributi codice, zona e urgenza sono ereditati e non vanno ridichiarati.
 */
public class InterventoSanitario extends Intervento {
    /**
     * Inizializza i dati ereditati tramite super e il numero di persone.
     * @param codice identificativo non null, non vuoto e non composto solo da spazi
     * @param zona zona non null, non vuota e non composta solo da spazi
     * @param urgenza livello da 1 a 5, estremi inclusi
     * @param persone numero di persone coinvolte, da 1 a 10, estremi inclusi
     * @throws DatoNonValidoException se uno dei dati comuni o il numero di persone non e valido
     */
    public InterventoSanitario(String codice, String zona, int urgenza, int persone)
            throws DatoNonValidoException {
        super(codice, zona, urgenza);
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il numero di persone coinvolte. */
    public int getPersone() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il numero di persone coinvolte.
     * @param persone nuovo valore da 1 a 10, estremi inclusi
     * @throws DatoNonValidoException se fuori intervallo; non modificare il valore precedente
     */
    public void setPersone(int persone) throws DatoNonValidoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce "Sanitario". */
    public String getTipo() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce urgenza * 10 + persone * 2, usando i valori correnti. */
    public int calcolaPriorita() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce la durata in minuti: 20 + persone * 5, usando il valore corrente. */
    public int calcolaTempoStimato() {
        throw new UnsupportedOperationException("Da completare");
    }
}
