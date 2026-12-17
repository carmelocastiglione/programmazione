/** Eccezione controllata per un'operazione non valida nello stato corrente. */
public class OperazioneNonConsentitaException extends Exception {
    public OperazioneNonConsentitaException(String messaggio) {
        super(messaggio);
    }
}
