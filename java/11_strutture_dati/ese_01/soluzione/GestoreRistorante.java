import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class GestoreRistorante {
    private LinkedList<Ordine> tuttiOrdini;
    private Queue<Ordine> ordiniDaPreparare;
    private Stack<Ordine> ordiniPronti;
    private Stack<Ordine> ordiniConsegnati;

    public GestoreRistorante() {
        tuttiOrdini = new LinkedList<Ordine>();
        ordiniDaPreparare = new LinkedList<Ordine>();
        ordiniPronti = new Stack<Ordine>();
        ordiniConsegnati = new Stack<Ordine>();
    }

    public void inserisciOrdine(Ordine ordine)
            throws OrdineDuplicatoException {
        if (ordine == null) {
            throw new IllegalArgumentException("L'ordine non può essere null.");
        }
        if (cercaInLista(tuttiOrdini, ordine.getNumero()) != null) {
            throw new OrdineDuplicatoException(
                    "Esiste già un ordine con numero " + ordine.getNumero() + ".");
        }
        tuttiOrdini.add(ordine);
        ordiniDaPreparare.offer(ordine);
    }

    public Ordine preparaProssimoOrdine()
            throws StrutturaVuotaException {
        if (ordiniDaPreparare.isEmpty()) {
            throw new StrutturaVuotaException("Non ci sono ordini da preparare.");
        }
        Ordine ordine = ordiniDaPreparare.poll();
        ordiniPronti.push(ordine);
        return ordine;
    }

    public Ordine annullaUltimaPreparazione()
            throws StrutturaVuotaException {
        if (ordiniPronti.isEmpty()) {
            throw new StrutturaVuotaException("Non ci sono preparazioni da annullare.");
        }
        Ordine ordine = ordiniPronti.pop();
        LinkedList<Ordine> codaLinked = (LinkedList<Ordine>) ordiniDaPreparare;
        codaLinked.addFirst(ordine);
        return ordine;
    }

    public Ordine consegnaOrdine()
            throws StrutturaVuotaException {
        if (ordiniPronti.isEmpty()) {
            throw new StrutturaVuotaException("Non ci sono ordini pronti da consegnare.");
        }
        Ordine ordine = ordiniPronti.pop();
        ordiniConsegnati.push(ordine);
        return ordine;
    }

    public void visualizzaOrdiniDaPreparare() {
        if (ordiniDaPreparare.isEmpty()) {
            System.out.println("Nessun ordine da preparare.");
            return;
        }
        for (Ordine ordine : ordiniDaPreparare) {
            System.out.println(ordine);
        }
    }

    public void visualizzaOrdiniPronti() {
        if (ordiniPronti.isEmpty()) {
            System.out.println("Nessun ordine pronto.");
            return;
        }
        for (int i = ordiniPronti.size() - 1; i >= 0; i--) {
            System.out.println(ordiniPronti.get(i));
        }
    }

    public void visualizzaOrdiniConsegnati() {
        if (ordiniConsegnati.isEmpty()) {
            System.out.println("Nessun ordine consegnato.");
            return;
        }
        for (int i = ordiniConsegnati.size() - 1; i >= 0; i--) {
            System.out.println(ordiniConsegnati.get(i));
        }
    }

    public Ordine cercaOrdine(int numero)
            throws OrdineNonTrovatoException {
        Ordine ordine = cercaInLista(tuttiOrdini, numero);
        if (ordine == null) {
            throw new OrdineNonTrovatoException(
                    "Ordine " + numero + " inesistente.");
        }
        String stato;
        if (ordiniConsegnati.contains(ordine)) {
            stato = "Consegnato";
        } else if (ordiniPronti.contains(ordine)) {
            stato = "Pronto";
        } else if (ordiniDaPreparare.contains(ordine)) {
            stato = "Da preparare";
        } else {
            stato = "Stato sconosciuto";
        }
        System.out.println(ordine);
        System.out.println("Stato attuale: " + stato);
        return ordine;
    }

    public void eliminaOrdine(int numero)
            throws OrdineNonTrovatoException, OperazioneNonConsentitaException {
        Ordine ordine = cercaInLista(tuttiOrdini, numero);
        if (ordine == null) {
            throw new OrdineNonTrovatoException(
                    "Ordine " + numero + " inesistente.");
        }
        if (ordiniPronti.contains(ordine) || ordiniConsegnati.contains(ordine)) {
            throw new OperazioneNonConsentitaException(
                    "L'ordine " + numero + " è già stato preparato o consegnato.");
        }
        if (!ordiniDaPreparare.contains(ordine)) {
            throw new OperazioneNonConsentitaException(
                    "L'ordine " + numero + " non è eliminabile.");
        }
        ordiniDaPreparare.remove(ordine);
        tuttiOrdini.remove(ordine);
    }

    public void modificaQuantita(int numero, int nuovaQuantita)
            throws OrdineNonTrovatoException, OperazioneNonConsentitaException {
        Ordine ordine = cercaInLista(tuttiOrdini, numero);
        if (ordine == null) {
            throw new OrdineNonTrovatoException(
                    "Ordine " + numero + " inesistente.");
        }
        if (!ordiniDaPreparare.contains(ordine)) {
            throw new OperazioneNonConsentitaException(
                    "È possibile modificare la quantità solo per ordini da preparare.");
        }
        ordine.setQuantita(nuovaQuantita);
    }

    public void modificaPiatto(int numero, String nuovoPiatto, double nuovoPrezzo)
            throws OrdineNonTrovatoException, OperazioneNonConsentitaException {
        Ordine ordine = cercaInLista(tuttiOrdini, numero);
        if (ordine == null) {
            throw new OrdineNonTrovatoException(
                    "Ordine " + numero + " inesistente.");
        }
        if (!ordiniDaPreparare.contains(ordine)) {
            throw new OperazioneNonConsentitaException(
                    "È possibile modificare il piatto solo per ordini da preparare.");
        }
        ordine.setPiatto(nuovoPiatto);
        ordine.setPrezzo(nuovoPrezzo);
    }

    public void visualizzaOrdiniTavolo(int numeroTavolo) {
        boolean trovato = false;
        for (Ordine ordine : tuttiOrdini) {
            if (ordine.getNumeroTavolo() == numeroTavolo) {
                System.out.println(ordine);
                trovato = true;
            }
        }
        if (!trovato) {
            System.out.println("Nessun ordine per il tavolo " + numeroTavolo + ".");
        }
    }

    public double calcolaContoTavolo(int numeroTavolo) {
        double totale = 0;
        for (Ordine ordine : tuttiOrdini) {
            if (ordine.getNumeroTavolo() == numeroTavolo) {
                totale += ordine.calcolaTotale();
            }
        }
        return totale;
    }

    public double chiudiContoTavolo(int numeroTavolo)
            throws OperazioneNonConsentitaException {
        double totale = 0;
        boolean tavoloTrovato = false;
        for (Ordine ordine : tuttiOrdini) {
            if (ordine.getNumeroTavolo() == numeroTavolo) {
                tavoloTrovato = true;
                if (!ordiniConsegnati.contains(ordine)) {
                    throw new OperazioneNonConsentitaException(
                            "Il conto del tavolo " + numeroTavolo
                            + " contiene ordini non ancora consegnati.");
                }
                totale += ordine.calcolaTotale();
            }
        }
        if (!tavoloTrovato) {
            return 0;
        }

        Iterator<Ordine> consegnati = ordiniConsegnati.iterator();
        while (consegnati.hasNext()) {
            Ordine ordine = consegnati.next();
            if (ordine.getNumeroTavolo() == numeroTavolo) {
                consegnati.remove();
            }
        }
        Iterator<Ordine> tutti = tuttiOrdini.iterator();
        while (tutti.hasNext()) {
            Ordine ordine = tutti.next();
            if (ordine.getNumeroTavolo() == numeroTavolo) {
                tutti.remove();
            }
        }
        System.out.println("Conto tavolo " + numeroTavolo
                + " chiuso. Totale: " + String.format("%.2f", totale));
        return totale;
    }

    public LinkedList<Ordine> getOrdiniDaPreparare() {
        return new LinkedList<Ordine>(ordiniDaPreparare);
    }

    public LinkedList<Ordine> getOrdiniPronti() {
        LinkedList<Ordine> copia = new LinkedList<Ordine>();
        for (int i = ordiniPronti.size() - 1; i >= 0; i--) {
            copia.add(ordiniPronti.get(i));
        }
        return copia;
    }

    public LinkedList<Ordine> getOrdiniConsegnati() {
        LinkedList<Ordine> copia = new LinkedList<Ordine>();
        for (int i = ordiniConsegnati.size() - 1; i >= 0; i--) {
            copia.add(ordiniConsegnati.get(i));
        }
        return copia;
    }

    public LinkedList<Ordine> getTuttiOrdini() {
        return new LinkedList<Ordine>(tuttiOrdini);
    }

    private Ordine cercaInLista(LinkedList<Ordine> lista, int numero) {
        for (Ordine ordine : lista) {
            if (ordine.getNumero() == numero) {
                return ordine;
            }
        }
        return null;
    }
}
