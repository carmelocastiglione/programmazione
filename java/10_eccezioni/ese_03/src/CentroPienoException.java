/** Eccezione checked quando il centro non ha piu posti disponibili. */
public class CentroPienoException extends Exception {
    /** Crea l'eccezione con un messaggio descrittivo. */
    public CentroPienoException(String messaggio) {
        super(messaggio);
    }
}
