/** Eccezione controllata sollevata quando un ordine non esiste. */
public class OrdineNonTrovatoException extends Exception {
    /**
     * Crea l'eccezione con un messaggio descrittivo.
     * @param messaggio descrizione dell'ordine inesistente o dell'errore
     */
    public OrdineNonTrovatoException(String messaggio) {
        super(messaggio);
    }
}
