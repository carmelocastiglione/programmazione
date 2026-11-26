/**
 * Intervento antincendio: dichiara l'attributo privato int area, in metri quadrati.
 * Gli attributi codice, zona e urgenza sono ereditati e non vanno ridichiarati.
 */
public class InterventoAntincendio extends Intervento {
    /**
     * Inizializza i dati ereditati tramite super e l'area interessata.
     * @param codice identificativo non null, non vuoto e non composto solo da spazi
     * @param zona zona non null, non vuota e non composta solo da spazi
     * @param urgenza livello da 1 a 5, estremi inclusi
     * @param area area in metri quadrati da 1 a 100, estremi inclusi
     * @throws DatoNonValidoException se uno dei dati comuni o l'area non e valida
     */
    public InterventoAntincendio(String codice, String zona, int urgenza, int area)
            throws DatoNonValidoException {
        super(codice, zona, urgenza);
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce l'area interessata in metri quadrati. */
    public int getArea() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna l'area interessata.
     * @param area nuova area in metri quadrati da 1 a 100, estremi inclusi
     * @throws DatoNonValidoException se fuori intervallo; non modificare il valore precedente
     */
    public void setArea(int area) throws DatoNonValidoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce "Antincendio". */
    public String getTipo() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce urgenza * 10 + area / 10, usando i valori correnti.
     * La divisione e intera e scarta la parte decimale.
     */
    public int calcolaPriorita() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce la durata in minuti: 20 + area / 2, usando l'area corrente.
     * La divisione e intera e scarta la parte decimale.
     */
    public int calcolaTempoStimato() {
        throw new UnsupportedOperationException("Da completare");
    }
}
