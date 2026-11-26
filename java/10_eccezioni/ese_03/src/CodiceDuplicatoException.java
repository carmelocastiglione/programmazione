/** Eccezione checked per un codice gia presente nel centro. */
public class CodiceDuplicatoException extends Exception {
    /** Crea l'eccezione con un messaggio descrittivo. */
    public CodiceDuplicatoException(String messaggio) {
        super(messaggio);
    }
}
