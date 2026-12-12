/** Eccezione controllata sollevata quando il numero di un ordine e duplicato. */
public class OrdineDuplicatoException extends Exception {
    /**
     * Crea l'eccezione con un messaggio descrittivo.
     * @param messaggio descrizione del numero di ordine duplicato
     */
    public OrdineDuplicatoException(String messaggio) {
        super(messaggio);
    }
}
