/** Gestisce gli ordini usando LinkedList, Queue e Stack. */
public class GestoreRistorante {
    /**
     * Inizializza le strutture dati vuote: una LinkedList per tutti gli ordini,
     * una Queue implementata come LinkedList per gli ordini da preparare,
     * uno Stack per gli ordini pronti e uno Stack per gli ordini consegnati.
     */
    public GestoreRistorante() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Inserisce un nuovo ordine nel sistema.
     * Prima verifica che il numero dell'ordine non sia già presente nella
     * lista generale. Se è duplicato solleva OrdineDuplicatoException.
     * Se è valido, aggiunge lo stesso oggetto alla lista generale e alla coda
     * degli ordini da preparare, senza crearne una copia.
     * @param ordine ordine da inserire
     * @throws OrdineDuplicatoException se il numero dell'ordine è già presente
     * @throws IllegalArgumentException se l'ordine è null
     */
    public void inserisciOrdine(Ordine ordine)
            throws OrdineDuplicatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Estrae il primo ordine dalla coda degli ordini da preparare, seguendo
     * la logica FIFO, e lo inserisce nello Stack degli ordini pronti.
     * Se la coda è vuota solleva StrutturaVuotaException.
     * @return l'ordine appena preparato
     * @throws StrutturaVuotaException se non ci sono ordini da preparare
     */
    public Ordine preparaProssimoOrdine()
            throws StrutturaVuotaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Estrae l'ultimo ordine preparato dallo Stack degli ordini pronti e lo
     * reinserisce all'inizio della coda degli ordini da preparare.
     * Se lo Stack è vuoto solleva StrutturaVuotaException.
     * @return l'ordine riportato in coda
     * @throws StrutturaVuotaException se non ci sono ordini pronti
     */
    public Ordine annullaUltimaPreparazione()
            throws StrutturaVuotaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Estrae l'ultimo ordine preparato dallo Stack degli ordini pronti e lo
     * inserisce nello Stack degli ordini consegnati.
     * Se non ci sono ordini pronti solleva StrutturaVuotaException.
     * @return l'ordine consegnato
     * @throws StrutturaVuotaException se lo Stack degli ordini pronti è vuoto
     */
    public Ordine consegnaOrdine()
            throws StrutturaVuotaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Visualizza gli ordini attualmente in attesa di preparazione.
     * La coda deve essere mostrata senza modificarne il contenuto.
     */
    public void visualizzaOrdiniDaPreparare() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Visualizza gli ordini pronti partendo dal più recente, senza modificare
     * lo Stack degli ordini pronti.
     */
    public void visualizzaOrdiniPronti() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Visualizza gli ordini consegnati partendo dal più recente, senza
     * modificare lo Stack degli ordini consegnati.
     */
    public void visualizzaOrdiniConsegnati() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Cerca un ordine tramite il suo numero identificativo.
     * Se l'ordine esiste visualizza i dati dell'ordine e lo stato attuale:
     * Da preparare, Pronto oppure Consegnato.
     * Se non esiste solleva OrdineNonTrovatoException.
     * @param numero numero dell'ordine da cercare
     * @return l'ordine trovato
     * @throws OrdineNonTrovatoException se nessun ordine ha quel numero
     */
    public Ordine cercaOrdine(int numero)
            throws OrdineNonTrovatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Elimina un ordine solo se si trova ancora nella coda degli ordini da
     * preparare. Rimuove lo stesso riferimento dalla lista generale e dalla
     * coda. Gli ordini già preparati o consegnati non possono essere eliminati.
     * @param numero numero dell'ordine da eliminare
     * @throws OrdineNonTrovatoException se l'ordine non esiste
     * @throws OperazioneNonConsentitaException se l'ordine non è da preparare
     */
    public void eliminaOrdine(int numero)
            throws OrdineNonTrovatoException, OperazioneNonConsentitaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Modifica la quantità di un ordine ancora da preparare.
     * L'ordine deve esistere e la nuova quantità deve essere maggiore di zero.
     * @param numero numero dell'ordine da modificare
     * @param nuovaQuantita nuova quantità di porzioni
     * @throws OrdineNonTrovatoException se l'ordine non esiste
     * @throws OperazioneNonConsentitaException se l'ordine non è da preparare
     * @throws IllegalArgumentException se la nuova quantità non è positiva
     */
    public void modificaQuantita(int numero, int nuovaQuantita)
            throws OrdineNonTrovatoException,
                   OperazioneNonConsentitaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Modifica il piatto e il relativo prezzo unitario di un ordine ancora da
     * preparare. Il nuovo prezzo deve essere maggiore di zero.
     * @param numero numero dell'ordine da modificare
     * @param nuovoPiatto nuovo nome del piatto
     * @param nuovoPrezzo nuovo prezzo di una singola porzione
     * @throws OrdineNonTrovatoException se l'ordine non esiste
     * @throws OperazioneNonConsentitaException se l'ordine non è da preparare
     * @throws IllegalArgumentException se i nuovi dati non sono validi
     */
    public void modificaPiatto(int numero, String nuovoPiatto, double nuovoPrezzo)
            throws OrdineNonTrovatoException,
                   OperazioneNonConsentitaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Visualizza tutti gli ordini associati al tavolo indicato, indipendente-
     * mente dallo stato in cui si trovano. Se non esistono ordini mostra un
     * messaggio appropriato.
     * @param numeroTavolo numero del tavolo da visualizzare
     */
    public void visualizzaOrdiniTavolo(int numeroTavolo) {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Somma i totali di tutti gli ordini ancora presenti nel sistema che
     * appartengono al tavolo indicato.
     * @param numeroTavolo numero del tavolo da considerare
     * @return totale del conto del tavolo
     */
    public double calcolaContoTavolo(int numeroTavolo) {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Chiude il conto di un tavolo solo se tutti i suoi ordini sono stati
     * consegnati. Se esistono ordini da preparare o pronti solleva
     * OperazioneNonConsentitaException.
     * Quando la chiusura è possibile visualizza il totale e rimuove tutti gli
     * ordini del tavolo dalla lista generale e dalle strutture dati appropriate.
     * @param numeroTavolo numero del tavolo da chiudere
     * @return totale pagato dal tavolo
     * @throws OperazioneNonConsentitaException se esistono ordini non consegnati
     */
    public double chiudiContoTavolo(int numeroTavolo)
            throws OperazioneNonConsentitaException {
        throw new UnsupportedOperationException("Da completare");
    }
}
