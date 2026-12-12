/**
 * Persona
 */
public class Persona implements Comparable<Persona> {
    private String nome;
    private String cognome;
    private int eta;

    public Persona(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
    }

    public Persona(String nome, String cognome, int eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getEta() {
        return eta;
    }

    @Override
    public String toString() {
        return nome + " " + cognome + " (" + eta + ")";
    }

    // Il metodo compareTo confronta prima per cognome e poi per nome se i cognomi sono uguali. Ritorna un valore negativo, zero o positivo a seconda dell'ordine.
    @Override
    public int compareTo(Persona other) {
        // Confronta prima per cognome. CompareTo restituisce un valore negativo, zero o positivo a seconda dell'ordine (0 se uguali, negativo se this < other, positivo se this > other. Ricorda, è come fare una sottrazione)
        int confronto = this.cognome.compareTo(other.cognome);
        if (confronto != 0) {
            return confronto;
        }
        // Se i cognomi sono uguali, confronta per nome. Se avessi voluto ordinare solamente per nome, avrei potuto restituire direttamente il confronto tra i nomi senza controllare i cognomi.
        return this.nome.compareTo(other.nome);
    }

    
}
