/** Eccezione controllata per un'estrazione da coda o pila vuota. */
public class StrutturaVuotaException extends Exception {
    public StrutturaVuotaException(String messaggio) {
        super(messaggio);
    }
}
