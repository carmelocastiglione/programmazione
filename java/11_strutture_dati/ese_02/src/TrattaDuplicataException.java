/** Eccezione controllata per un codice di tratta già presente nel percorso. */
public class TrattaDuplicataException extends Exception {
    public TrattaDuplicataException(String messaggio) {
        super(messaggio);
    }
}
