import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/** Gestisce percorso, coda alla strettoia e zaino della spedizione. */
public class SpedizioneSpeleologica {
    private LinkedList<Tratta> percorso;
    private Queue<Esploratore> codaStrettoia;
    private Stack<Attrezzo> zaino;

    /** Inizializza vuote le tre strutture dati della spedizione. */
    public SpedizioneSpeleologica() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Inserisce un tratto nella posizione indicata.
     * @throws TrattaDuplicataException se il codice è già nel percorso
     * @throws IllegalArgumentException se tratta è null
     * @throws IndexOutOfBoundsException se la posizione non è valida
     */
    public void aggiungiTratta(Tratta tratta, int posizione)
            throws TrattaDuplicataException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Restituisce il tratto con il codice indicato.
     * @throws TrattaNonTrovataException se il codice non è nel percorso
     */
    public Tratta cercaTratta(int codice) throws TrattaNonTrovataException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Rimuove dal percorso il tratto con il codice indicato.
     * @throws TrattaNonTrovataException se il codice non è nel percorso
     */
    public Tratta rimuoviTratta(int codice) throws TrattaNonTrovataException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Sposta il tratto alla posizione finale indicata.
     * @throws TrattaNonTrovataException se il codice non è nel percorso
     * @throws IndexOutOfBoundsException se la posizione finale non è valida
     */
    public void spostaTratta(int codice, int nuovaPosizione)
            throws TrattaNonTrovataException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Visualizza il percorso senza modificarlo. */
    public void visualizzaPercorso() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce la somma delle lunghezze dei tratti del percorso. */
    public double calcolaLunghezzaTotale() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Aggiunge un esploratore in fondo alla coda della strettoia.
     * @throws EsploratoreGiaInCodaException se il codice è già in coda
     * @throws IllegalArgumentException se esploratore è null
     */
    public void accodaEsploratore(Esploratore esploratore)
            throws EsploratoreGiaInCodaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Fa passare il primo esploratore in attesa.
     * @throws StrutturaVuotaException se la coda è vuota
     */
    public Esploratore faiPassareProssimoEsploratore()
            throws StrutturaVuotaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Visualizza la coda senza modificarla. */
    public void visualizzaCodaStrettoia() {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Carica un attrezzo in cima allo zaino.
     * @throws AttrezzoDuplicatoException se il codice è già nello zaino
     * @throws IllegalArgumentException se attrezzo è null
     */
    public void caricaAttrezzo(Attrezzo attrezzo)
            throws AttrezzoDuplicatoException {
        throw new UnsupportedOperationException("Da completare");
    }

    /**
     * Rimuove l'attrezzo in cima allo zaino se il codice corrisponde.
     * @throws StrutturaVuotaException se lo zaino è vuoto
     * @throws OperazioneNonConsentitaException se l'attrezzo richiesto non è in cima
     */
    public Attrezzo usaAttrezzo(int codice)
            throws StrutturaVuotaException, OperazioneNonConsentitaException {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Visualizza lo zaino dall'attrezzo in cima a quello in fondo. */
    public void visualizzaZaino() {
        throw new UnsupportedOperationException("Da completare");
    }

    /** Restituisce il peso totale degli attrezzi caricati. */
    public double calcolaPesoZaino() {
        throw new UnsupportedOperationException("Da completare");
    }
}
