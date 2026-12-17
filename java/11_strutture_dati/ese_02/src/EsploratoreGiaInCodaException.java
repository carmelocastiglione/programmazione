/** Eccezione controllata per un esploratore già in attesa alla strettoia. */
public class EsploratoreGiaInCodaException extends Exception {
    public EsploratoreGiaInCodaException(String messaggio) {
        super(messaggio);
    }
}
