import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestoreRistorante gestore = new GestoreRistorante();
        int scelta = -1;

        do {
            mostraMenu();
            try {
                scelta = leggiIntero(scanner, "Scelta: ");
                switch (scelta) {
                    case 1:
                        inserisciOrdine(scanner, gestore);
                        break;
                    case 2:
                        gestore.preparaProssimoOrdine();
                        System.out.println("Ordine preparato.");
                        break;
                    case 3:
                        gestore.annullaUltimaPreparazione();
                        System.out.println("Ultima preparazione annullata.");
                        break;
                    case 4:
                        gestore.consegnaOrdine();
                        System.out.println("Ordine consegnato.");
                        break;
                    case 5:
                        gestore.visualizzaOrdiniDaPreparare();
                        break;
                    case 6:
                        gestore.visualizzaOrdiniPronti();
                        break;
                    case 7:
                        gestore.visualizzaOrdiniConsegnati();
                        break;
                    case 8:
                        gestore.cercaOrdine(
                                leggiIntero(scanner, "Numero ordine: "));
                        break;
                    case 9:
                        gestore.eliminaOrdine(
                                leggiIntero(scanner, "Numero ordine: "));
                        System.out.println("Ordine eliminato.");
                        break;
                    case 10:
                        gestore.modificaQuantita(
                                leggiIntero(scanner, "Numero ordine: "),
                                leggiIntero(scanner, "Nuova quantità: "));
                        System.out.println("Quantità modificata.");
                        break;
                    case 11:
                        int numero = leggiIntero(scanner, "Numero ordine: ");
                        String piatto = leggiTesto(scanner, "Nuovo piatto: ");
                        double prezzo = leggiDouble(scanner, "Nuovo prezzo: ");
                        gestore.modificaPiatto(numero, piatto, prezzo);
                        System.out.println("Piatto e prezzo modificati.");
                        break;
                    case 12:
                        gestore.visualizzaOrdiniTavolo(
                                leggiIntero(scanner, "Numero tavolo: "));
                        break;
                    case 13:
                        int tavolo = leggiIntero(scanner, "Numero tavolo: ");
                        System.out.println("Totale tavolo " + tavolo + ": "
                                + String.format("%.2f",
                                gestore.calcolaContoTavolo(tavolo)));
                        break;
                    case 14:
                        gestore.chiudiContoTavolo(
                                leggiIntero(scanner, "Numero tavolo: "));
                        break;
                    case 0:
                        System.out.println("Uscita dal programma.");
                        break;
                    default:
                        System.out.println("Scelta non valida.");
                }
            } catch (OrdineDuplicatoException e) {
                System.out.println("Errore: " + e.getMessage());
            } catch (OrdineNonTrovatoException e) {
                System.out.println("Errore: " + e.getMessage());
            } catch (OperazioneNonConsentitaException e) {
                System.out.println("Operazione non consentita: " + e.getMessage());
            } catch (StrutturaVuotaException e) {
                System.out.println("Errore: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Errore: inserire un numero valido.");
                scanner.nextLine();
            } catch (NumberFormatException e) {
                System.out.println("Errore: inserire un numero nel formato corretto.");
            } catch (IllegalArgumentException e) {
                System.out.println("Dato non valido: " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("Input terminato.");
                scelta = 0;
            }
        } while (scelta != 0);

        scanner.close();
    }

    private static void mostraMenu() {
        System.out.println("\n=== Gestione ordini ristorante ===");
        System.out.println("1. Inserisci un nuovo ordine");
        System.out.println("2. Prepara il prossimo ordine");
        System.out.println("3. Annulla ultima preparazione");
        System.out.println("4. Consegna un ordine");
        System.out.println("5. Visualizza ordini da preparare");
        System.out.println("6. Visualizza ordini pronti");
        System.out.println("7. Visualizza ordini consegnati");
        System.out.println("8. Cerca un ordine");
        System.out.println("9. Elimina un ordine");
        System.out.println("10. Modifica quantità");
        System.out.println("11. Modifica piatto");
        System.out.println("12. Visualizza ordini di un tavolo");
        System.out.println("13. Calcola conto di un tavolo");
        System.out.println("14. Chiudi conto di un tavolo");
        System.out.println("0. Esci");
    }

    private static void inserisciOrdine(Scanner scanner,
                                        GestoreRistorante gestore)
            throws OrdineDuplicatoException {
        int numero = leggiIntero(scanner, "Numero ordine: ");
        int tavolo = leggiIntero(scanner, "Numero tavolo: ");
        String cliente = leggiTesto(scanner, "Nome cliente: ");
        String piatto = leggiTesto(scanner, "Piatto: ");
        int quantita = leggiIntero(scanner, "Quantità: ");
        double prezzo = leggiDouble(scanner, "Prezzo unitario: ");
        Ordine ordine = new Ordine(
                numero, tavolo, cliente, piatto, quantita, prezzo);
        gestore.inserisciOrdine(ordine);
        System.out.println("Ordine inserito.");
    }

    private static String leggiTesto(Scanner scanner, String richiesta) {
        System.out.print(richiesta);
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException();
        }
        return scanner.nextLine();
    }

    private static int leggiIntero(Scanner scanner, String richiesta) {
        String testo = leggiTesto(scanner, richiesta).trim();
        if (testo.isEmpty()) {
            throw new NumberFormatException();
        }
        return Integer.parseInt(testo);
    }

    private static double leggiDouble(Scanner scanner, String richiesta) {
        String testo = leggiTesto(scanner, richiesta).trim();
        if (testo.isEmpty()) {
            throw new NumberFormatException();
        }
        return Double.parseDouble(testo);
    }
}
