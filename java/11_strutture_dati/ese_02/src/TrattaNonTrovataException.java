/** Eccezione controllata per un tratto assente dal percorso. */
public class TrattaNonTrovataException extends Exception {
    public TrattaNonTrovataException(String messaggio) {
        super(messaggio);
    }
}
