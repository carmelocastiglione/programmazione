/** Eccezione controllata sollevata per operazioni vietate nello stato attuale. */
public class OperazioneNonConsentitaException extends Exception {
    /**
     * Crea l'eccezione con un messaggio descrittivo.
     * @param messaggio descrizione dell'operazione non consentita
     */
    public OperazioneNonConsentitaException(String messaggio) {
        super(messaggio);
    }
}
