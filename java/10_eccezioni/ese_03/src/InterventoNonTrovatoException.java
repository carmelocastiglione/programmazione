/** Eccezione checked quando non esiste un intervento richiesto. */
public class InterventoNonTrovatoException extends Exception {
    /** Crea l'eccezione con un messaggio descrittivo. */
    public InterventoNonTrovatoException(String messaggio) {
        super(messaggio);
    }
}
