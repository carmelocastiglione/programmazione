import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/** Gestisce percorso, coda alla strettoia e zaino della spedizione. */
public class SpedizioneSpeleologica {
    private final LinkedList<Tratta> percorso;
    private final Queue<Esploratore> codaStrettoia;
    private final Stack<Attrezzo> zaino;

    public SpedizioneSpeleologica() {
        percorso = new LinkedList<>();
        codaStrettoia = new LinkedList<>();
        zaino = new Stack<>();
    }

    public void aggiungiTratta(Tratta tratta, int posizione)
            throws TrattaDuplicataException {
        if (tratta == null) {
            throw new IllegalArgumentException("La tratta non può essere null.");
        }
        if (posizione < 0 || posizione > percorso.size()) {
            throw new IndexOutOfBoundsException("Posizione di inserimento non valida: " + posizione);
        }
        for (Tratta presente : percorso) {
            if (presente.getCodice() == tratta.getCodice()) {
                throw new TrattaDuplicataException("Tratta già presente: " + tratta.getCodice());
            }
        }
        percorso.add(posizione, tratta);
    }

    public Tratta cercaTratta(int codice) throws TrattaNonTrovataException {
        for (Tratta tratta : percorso) {
            if (tratta.getCodice() == codice) {
                return tratta;
            }
        }
        throw new TrattaNonTrovataException("Tratta non trovata: " + codice);
    }

    public Tratta rimuoviTratta(int codice) throws TrattaNonTrovataException {
        Tratta tratta = cercaTratta(codice);
        percorso.remove(tratta);
        return tratta;
    }

    public void spostaTratta(int codice, int nuovaPosizione)
            throws TrattaNonTrovataException {
        Tratta tratta = cercaTratta(codice);
        if (nuovaPosizione < 0 || nuovaPosizione >= percorso.size()) {
            throw new IndexOutOfBoundsException("Posizione finale non valida: " + nuovaPosizione);
        }
        percorso.remove(tratta);
        percorso.add(nuovaPosizione, tratta);
    }

    public void visualizzaPercorso() {
        if (percorso.isEmpty()) {
            System.out.println("Il percorso è vuoto.");
            return;
        }
        for (int i = 0; i < percorso.size(); i++) {
            System.out.println(i + ": " + percorso.get(i));
        }
    }

    public double calcolaLunghezzaTotale() {
        double totale = 0;
        for (Tratta tratta : percorso) {
            totale += tratta.getLunghezzaMetri();
        }
        return totale;
    }

    public void accodaEsploratore(Esploratore esploratore)
            throws EsploratoreGiaInCodaException {
        if (esploratore == null) {
            throw new IllegalArgumentException("L'esploratore non può essere null.");
        }
        for (Esploratore presente : codaStrettoia) {
            if (presente.getCodice() == esploratore.getCodice()) {
                throw new EsploratoreGiaInCodaException(
                        "Esploratore già in coda: " + esploratore.getCodice());
            }
        }
        codaStrettoia.add(esploratore);
    }

    public Esploratore faiPassareProssimoEsploratore()
            throws StrutturaVuotaException {
        if (codaStrettoia.isEmpty()) {
            throw new StrutturaVuotaException("Non ci sono esploratori in coda.");
        }
        return codaStrettoia.remove();
    }

    public void visualizzaCodaStrettoia() {
        if (codaStrettoia.isEmpty()) {
            System.out.println("La coda alla strettoia è vuota.");
            return;
        }
        for (Esploratore esploratore : codaStrettoia) {
            System.out.println(esploratore);
        }
    }

    public void caricaAttrezzo(Attrezzo attrezzo)
            throws AttrezzoDuplicatoException {
        if (attrezzo == null) {
            throw new IllegalArgumentException("L'attrezzo non può essere null.");
        }
        for (Attrezzo presente : zaino) {
            if (presente.getCodice() == attrezzo.getCodice()) {
                throw new AttrezzoDuplicatoException("Attrezzo già nello zaino: " + attrezzo.getCodice());
            }
        }
        zaino.push(attrezzo);
    }

    public Attrezzo usaAttrezzo(int codice)
            throws StrutturaVuotaException, OperazioneNonConsentitaException {
        if (zaino.empty()) {
            throw new StrutturaVuotaException("Lo zaino è vuoto.");
        }
        if (zaino.peek().getCodice() != codice) {
            throw new OperazioneNonConsentitaException(
                    "L'attrezzo richiesto non è in cima allo zaino: " + codice);
        }
        return zaino.pop();
    }

    public void visualizzaZaino() {
        if (zaino.empty()) {
            System.out.println("Lo zaino è vuoto.");
            return;
        }
        for (int i = zaino.size() - 1; i >= 0; i--) {
            System.out.println(zaino.get(i));
        }
    }

    public double calcolaPesoZaino() {
        double totale = 0;
        for (Attrezzo attrezzo : zaino) {
            totale += attrezzo.getPesoKg();
        }
        return totale;
    }
}
