/** Eccezione checked per i dati di un intervento non validi. */
public class DatoNonValidoException extends Exception {
    /** Crea l'eccezione con un messaggio descrittivo. */
    public DatoNonValidoException(String messaggio) {
        super(messaggio);
    }
}
