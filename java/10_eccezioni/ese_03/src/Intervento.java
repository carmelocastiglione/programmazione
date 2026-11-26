/**
 * Classe astratta che implementa Stimabile e rappresenta i dati comuni.
 * Dichiara gli attributi privati String codice, String zona e int urgenza.
 */
public abstract class Intervento implements Stimabile {
    /**
     * Inizializza codice, zona e urgenza. Conserva codice e zona esattamente
     * come ricevuti, senza rimuovere spazi.
     *
     * @param codice identificativo non null, non vuoto e non composto solo da spazi
     * @param zona zona non null, non vuota e non composta solo da spazi
     * @param urgenza livello da 1 a 5, estremi inclusi
     * @throws DatoNonValidoException se uno dei parametri non rispetta queste condizioni
     */
    public Intervento(String codice, String zona, int urgenza) throws DatoNonValidoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il codice originale dell'intervento, inclusi eventuali spazi. */
    public String getCodice() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce la zona originale dell'intervento, inclusi eventuali spazi. */
    public String getZona() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il livello di urgenza corrente, compreso tra 1 e 5. */
    public int getUrgenza() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il livello di urgenza.
     * @param urgenza nuovo livello da 1 a 5, estremi inclusi
     * @throws DatoNonValidoException se il valore e fuori intervallo; non modificare l'urgenza precedente
     */
    public void setUrgenza(int urgenza) throws DatoNonValidoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce il tipo definito dalla sottoclasse: "Sanitario",
     * "Antincendio" oppure "Tecnico".
     */
    public abstract String getTipo();

    /**
     * Restituisce la priorita calcolata sui valori correnti dalla sottoclasse:
     * sanitario: urgenza * 10 + persone * 2;
     * antincendio: urgenza * 10 + area / 10;
     * tecnico: urgenza * 10 + livelloGuasto * 3.
     * Le divisioni tra interi scartano la parte decimale.
     */
    public abstract int calcolaPriorita();

    /**
     * Restituisce la durata in minuti calcolata sui valori correnti:
     * sanitario: 20 + persone * 5;
     * antincendio: 20 + area / 2;
     * tecnico: 10 + livelloGuasto * 20.
     * La divisione intera di area scarta la parte decimale.
     */
    public abstract int calcolaTempoStimato();

    /** Restituisce una descrizione che include almeno codice, zona, urgenza e tipo corrente. */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("Da completare");
    }
}
