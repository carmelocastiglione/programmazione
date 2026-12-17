import java.util.NoSuchElementException;
import java.util.Scanner;

/** Gestisce il menu testuale della spedizione speleologica. */
public class App {
    public static void main(String[] args) {
        SpedizioneSpeleologica spedizione = new SpedizioneSpeleologica();
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                boolean continua = true;
                while (continua) {
                    mostraMenu();
                    try {
                        int scelta = leggiIntero(scanner, "Scelta: ");
                        switch (scelta) {
                            case 0:
                                continua = false;
                                System.out.println("Arrivederci!");
                                break;
                            case 1:
                                int codiceTratta = leggiIntero(scanner, "Codice tratta: ");
                                String nomeTratta = leggiRiga(scanner, "Nome tratta: ");
                                double lunghezza = leggiDecimale(scanner, "Lunghezza in metri: ");
                                int posizione = leggiIntero(scanner, "Posizione: ");
                                spedizione.aggiungiTratta(
                                        new Tratta(codiceTratta, nomeTratta, lunghezza), posizione);
                                System.out.println("Tratta aggiunta.");
                                break;
                            case 2:
                                System.out.println(spedizione.cercaTratta(
                                        leggiIntero(scanner, "Codice tratta: ")));
                                break;
                            case 3:
                                System.out.println("Tratta rimossa: " + spedizione.rimuoviTratta(
                                        leggiIntero(scanner, "Codice tratta: ")));
                                break;
                            case 4:
                                int codiceDaSpostare = leggiIntero(scanner, "Codice tratta: ");
                                int nuovaPosizione = leggiIntero(scanner, "Posizione finale: ");
                                spedizione.spostaTratta(codiceDaSpostare, nuovaPosizione);
                                System.out.println("Tratta spostata.");
                                break;
                            case 5:
                                spedizione.visualizzaPercorso();
                                break;
                            case 6:
                                System.out.println("Lunghezza totale: "
                                        + spedizione.calcolaLunghezzaTotale() + " m");
                                break;
                            case 7:
                                int codiceEsploratore = leggiIntero(scanner, "Codice esploratore: ");
                                String nomeEsploratore = leggiRiga(scanner, "Nome esploratore: ");
                                spedizione.accodaEsploratore(
                                        new Esploratore(codiceEsploratore, nomeEsploratore));
                                System.out.println("Esploratore in coda.");
                                break;
                            case 8:
                                System.out.println("È passato: "
                                        + spedizione.faiPassareProssimoEsploratore());
                                break;
                            case 9:
                                spedizione.visualizzaCodaStrettoia();
                                break;
                            case 10:
                                int codiceAttrezzo = leggiIntero(scanner, "Codice attrezzo: ");
                                String nomeAttrezzo = leggiRiga(scanner, "Nome attrezzo: ");
                                double peso = leggiDecimale(scanner, "Peso in kg: ");
                                spedizione.caricaAttrezzo(new Attrezzo(codiceAttrezzo, nomeAttrezzo, peso));
                                System.out.println("Attrezzo caricato.");
                                break;
                            case 11:
                                System.out.println("Attrezzo utilizzato: " + spedizione.usaAttrezzo(
                                        leggiIntero(scanner, "Codice attrezzo: ")));
                                break;
                            case 12:
                                spedizione.visualizzaZaino();
                                break;
                            case 13:
                                System.out.println("Peso totale: "
                                        + spedizione.calcolaPesoZaino() + " kg");
                                break;
                            default:
                                System.out.println("Scelta non valida.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Numero non valido. Usa il punto per i decimali.");
                    } catch (IllegalArgumentException | IndexOutOfBoundsException
                            | TrattaDuplicataException | TrattaNonTrovataException
                            | EsploratoreGiaInCodaException | AttrezzoDuplicatoException
                            | OperazioneNonConsentitaException | StrutturaVuotaException e) {
                        System.out.println("Errore: " + e.getMessage());
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("\nInput terminato. Arrivederci!");
            }
        }
    }

    private static void mostraMenu() {
        System.out.println("\n--- Spedizione speleologica ---");
        System.out.println("1. Aggiungi tratta");
        System.out.println("2. Cerca tratta");
        System.out.println("3. Rimuovi tratta");
        System.out.println("4. Sposta tratta");
        System.out.println("5. Visualizza percorso");
        System.out.println("6. Calcola lunghezza totale");
        System.out.println("7. Accoda esploratore");
        System.out.println("8. Fai passare il prossimo esploratore");
        System.out.println("9. Visualizza coda");
        System.out.println("10. Carica attrezzo");
        System.out.println("11. Utilizza attrezzo");
        System.out.println("12. Visualizza zaino");
        System.out.println("13. Calcola peso dello zaino");
        System.out.println("0. Esci");
    }

    private static String leggiRiga(Scanner scanner, String messaggio) {
        System.out.print(messaggio);
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException("Input terminato.");
        }
        return scanner.nextLine();
    }

    private static int leggiIntero(Scanner scanner, String messaggio) {
        return Integer.parseInt(leggiRiga(scanner, messaggio).trim());
    }

    private static double leggiDecimale(Scanner scanner, String messaggio) {
        return Double.parseDouble(leggiRiga(scanner, messaggio).trim());
    }
}
