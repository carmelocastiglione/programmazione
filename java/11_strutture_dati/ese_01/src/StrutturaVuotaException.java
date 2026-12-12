/** Eccezione controllata sollevata quando si estrae da una struttura vuota. */
public class StrutturaVuotaException extends Exception {
    /**
     * Crea l'eccezione con un messaggio descrittivo.
     * @param messaggio descrizione della struttura dati vuota
     */
    public StrutturaVuotaException(String messaggio) {
        super(messaggio);
    }
}
