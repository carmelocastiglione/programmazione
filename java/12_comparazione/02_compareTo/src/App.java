/* 
 * E' possibile ordinare gli oggetti usando il metodo compareTo definito nella classe, senza dover fornire un Comparator esterno.
 */

import java.util.ArrayList;
import java.util.Comparator;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Persona> list = new ArrayList<>();
        System.out.println("--- Ordinamento oggetti per cognome e nome:");
        inizializza(list);
        // Ordinamento naturale secondo il metodo compareTo definito nella classe Persona.
        Comparator<Persona> ordinamentoPerCognomeENome = Comparator.naturalOrder();
        list.sort(ordinamentoPerCognomeENome);
        stampa(list);

        System.out.println("--- Ordinamento oggetti per cognome e nome inverso:");
        inizializza(list);
        Comparator<Persona> ordinamentoPerCognomeENomeInverso = Comparator.reverseOrder();
        list.sort(ordinamentoPerCognomeENomeInverso);
        stampa(list);

        // Ordinamento di stringhe semplici (alfabetico, usare reverseOrder() per inverso)
        System.out.println("--- Ordinamento di stringhe:");
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("banana");
        stringList.add("apple");
        stringList.add("cherry");
        System.out.println("Lista originale di stringhe: " + stringList);
        Comparator<String> ordinamentoStringhe = Comparator.naturalOrder();
        stringList.sort(ordinamentoStringhe);
        System.out.println("Lista ordinata di stringhe: " + stringList);

        // Ordinamento di interi (numerico, usare reverseOrder() per inverso)
        System.out.println("--- Ordinamento di interi:");
        ArrayList<Integer> intList = new ArrayList<>();
        intList.add(5);
        intList.add(2);
        intList.add(8);
        System.out.println("Lista originale di interi: " + intList);
        Comparator<Integer> ordinamentoInteri = Comparator.naturalOrder();
        intList.sort(ordinamentoInteri);
        System.out.println("Lista ordinata di interi: " + intList);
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
