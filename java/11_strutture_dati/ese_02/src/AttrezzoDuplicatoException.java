/** Eccezione controllata per un attrezzo già caricato nello zaino. */
public class AttrezzoDuplicatoException extends Exception {
    public AttrezzoDuplicatoException(String messaggio) {
        super(messaggio);
    }
}
