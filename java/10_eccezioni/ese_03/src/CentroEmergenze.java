/**
 * Gestisce fino a 20 interventi, anche di sottoclassi diverse.
 * Dichiara gli attributi privati String nome, Intervento[] interventi e
 * int numeroInterventi. Usa un array a dimensione fissa, non collezioni.
 */
public class CentroEmergenze {
    /**
     * Salva il nome senza richiedere validazione, crea un array di 20 interventi
     * e inizializza a zero il numero di interventi effettivamente presenti.
     * @param nome nome del centro
     */
    public CentroEmergenze(String nome) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il nome del centro. */
    public String getNome() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il numero di interventi effettivamente presenti, non la capacita. */
    public int getNumeroInterventi() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce un nuovo array contenente i soli interventi presenti,
     * nello stesso ordine. Copia i riferimenti, non gli oggetti; se il centro
     * e vuoto restituisce un nuovo array vuoto, non null.
     */
    public Intervento[] getInterventi() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiunge in fondo l'intervento e aggiorna il conteggio. Verifica
     * nell'ordine: non null, codice non duplicato e spazio disponibile.
     * Confronta i codici con String.equals: maiuscole, minuscole e spazi
     * sono significativi. Se una verifica fallisce, il centro non cambia.
     *
     * @param intervento intervento da aggiungere
     * @throws DatoNonValidoException se l'intervento e null
     * @throws CodiceDuplicatoException se esiste gia un intervento con lo stesso codice
     * @throws CentroPienoException se sono gia presenti 20 interventi
     */
    public void aggiungiIntervento(Intervento intervento)
            throws DatoNonValidoException, CodiceDuplicatoException, CentroPienoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce l'intervento con il codice indicato, confrontato con
     * String.equals: maiuscole, minuscole e spazi sono significativi.
     * Un codice null non corrisponde a nessun intervento.
     * @param codice codice da cercare
     * @throws InterventoNonTrovatoException se non esiste un intervento corrispondente
     */
    public Intervento cercaIntervento(String codice) throws InterventoNonTrovatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Rimuove l'intervento con il codice indicato, confrontato con
     * String.equals: maiuscole, minuscole e spazi sono significativi.
     * Sposta gli elementi successivi mantenendo l'ordine, libera l'ultima
     * posizione occupata e aggiorna il conteggio. Un codice null non trova
     * alcun intervento; se la ricerca fallisce il centro non cambia.
     * @param codice codice da rimuovere
     * @throws InterventoNonTrovatoException se non esiste un intervento corrispondente
     */
    public void rimuoviIntervento(String codice) throws InterventoNonTrovatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce l'intervento con la priorita calcolata maggiore, invocando
     * polimorficamente calcolaPriorita sui valori correnti. A parita restituisce
     * il primo nell'ordine corrente.
     * @throws InterventoNonTrovatoException se il centro e vuoto
     */
    public Intervento getInterventoPiuUrgente() throws InterventoNonTrovatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce come double la media delle durate correnti, ottenute
     * invocando polimorficamente calcolaTempoStimato, senza troncare
     * la parte decimale della media.
     * @throws InterventoNonTrovatoException se il centro e vuoto
     */
    public double calcolaTempoMedio() throws InterventoNonTrovatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Conta gli interventi il cui getTipo coincide con tipo tramite
     * String.equals, distinguendo maiuscole e minuscole.
     * @param tipo tipo da cercare; se e null o sconosciuto restituisce zero
     * @return numero di interventi corrispondenti
     */
    public int contaPerTipo(String tipo) {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce una descrizione che include il nome del centro e il numero
     * effettivo di interventi nel formato "Interventi totali: 3".
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("Da completare");
    }
}
