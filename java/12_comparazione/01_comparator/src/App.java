/*
 * Comparator è un'interfaccia funzionale che permette di definire un criterio di ordinamento personalizzato per gli oggetti. E' possibile passare un'implementazione di Comparator a metodi come list.sort() per ordinare gli oggetti secondo il criterio definito.
 */
import java.util.ArrayList;
import java.util.Comparator;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Persona> list = new ArrayList<>();
        
        // Comparing è un metodo di Comparator che ordina un oggetto secondo un criterio specifico, in questo caso il nome della persona. Ritorna un comparatore che può essere utilizzato per ordinare la lista.
        System.out.println("--- Ordinamento oggetti per nome:");
        inizializza(list);
        Comparator<Persona> ordinamentoPerCognome = Comparator.comparing(p -> p.getCognome());
        list.sort(ordinamentoPerCognome);
        stampa(list);

        // Reversed ordina un elenco di oggetti secondo l'ordine inverso rispetto a quello naturale
        System.out.println("--- Ordinamento oggetti per cognome inverso:");
        inizializza(list);
        list.sort(ordinamentoPerCognome.reversed());
        stampa(list);

        // ThenComparing permette di concatenare più criteri di ordinamento. In questo esempio, ordiniamo prima per cognome e poi per nome.
        System.out.println("--- Ordinamento oggetti per cognome e poi per nome:");
        inizializza(list);
        Comparator<Persona> ordinamentoPerNome = Comparator.comparing(p -> p.getNome());
        list.sort(ordinamentoPerCognome.thenComparing(ordinamentoPerNome));
        stampa(list);

    }

    private static void inizializza(ArrayList<Persona> list) {
        list.clear();
        list.add(new Persona("Mario", "Rossi", 30));
        list.add(new Persona("Luigi", "Verdi", 25));
        list.add(new Persona("Anna", "Bianchi", 28));
        list.add(new Persona("Carlo", "Rossi", 35));
        System.out.println("Lista originale:" + list);
    }

    private static void stampa(ArrayList<Persona> list) {
        System.out.println("Lista ordinata:" + list);
    }
}
