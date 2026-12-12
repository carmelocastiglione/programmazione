/** Rappresenta un ordine del ristorante. */
public class Ordine {
    /**
     * Inizializza un nuovo ordine.
     * Il numero dell'ordine e il numero del tavolo devono essere positivi,
     * il nome del cliente e il piatto non devono essere vuoti, la quantità
     * deve essere maggiore di zero e il prezzo deve essere positivo.
     * In caso di dati non validi solleva IllegalArgumentException.
     * @param numero identificativo univoco dell'ordine
     * @param numeroTavolo numero del tavolo
     * @param nomeCliente nome del cliente
     * @param piatto nome del piatto
     * @param quantita numero di porzioni
     * @param prezzo prezzo di una singola porzione
     */
    public Ordine(int numero, int numeroTavolo, String nomeCliente,
                  String piatto, int quantita, double prezzo) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il numero identificativo dell'ordine. */
    public int getNumero() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il numero identificativo dell'ordine.
     * @param numero nuovo numero positivo
     * @throws IllegalArgumentException se il numero non è positivo
     */
    public void setNumero(int numero) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il numero del tavolo associato all'ordine. */
    public int getNumeroTavolo() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il numero del tavolo.
     * @param numeroTavolo nuovo numero positivo
     * @throws IllegalArgumentException se il numero non è positivo
     */
    public void setNumeroTavolo(int numeroTavolo) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il nome del cliente che ha effettuato l'ordine. */
    public String getNomeCliente() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il nome del cliente.
     * @param nomeCliente nuovo nome non vuoto
     * @throws IllegalArgumentException se il nome è null o vuoto
     */
    public void setNomeCliente(String nomeCliente) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il nome del piatto ordinato. */
    public String getPiatto() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il nome del piatto.
     * @param piatto nuovo piatto non vuoto
     * @throws IllegalArgumentException se il piatto è null o vuoto
     */
    public void setPiatto(String piatto) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il numero di porzioni ordinate. */
    public int getQuantita() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna la quantità.
     * @param quantita nuova quantità maggiore di zero
     * @throws IllegalArgumentException se la quantità non è positiva
     */
    public void setQuantita(int quantita) {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il prezzo di una singola porzione. */
    public double getPrezzo() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiorna il prezzo unitario.
     * @param prezzo nuovo prezzo maggiore di zero
     * @throws IllegalArgumentException se il prezzo non è positivo
     */
    public void setPrezzo(double prezzo) {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Calcola il totale dell'ordine moltiplicando la quantità per il prezzo
     * unitario.
     * @return quantità moltiplicata per il prezzo
     */
    public double calcolaTotale() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce una descrizione completa dell'ordine con tutti i suoi dati
     * e il totale calcolato.
     * @return informazioni dell'ordine in forma leggibile
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("Da completare");
    }
}
