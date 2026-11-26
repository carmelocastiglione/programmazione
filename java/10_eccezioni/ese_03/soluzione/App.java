import java.util.NoSuchElementException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome del centro: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Input terminato.");
            return;
        }
        CentroEmergenze centro = new CentroEmergenze(scanner.nextLine());
        int scelta = 0;

        do {
            System.out.println("\n" + centro);
            System.out.println("1. Aggiungi intervento");
            System.out.println("2. Cerca intervento");
            System.out.println("3. Rimuovi intervento");
            System.out.println("4. Elenca interventi");
            System.out.println("5. Mostra statistiche");
            System.out.println("6. Esci");
            try {
                scelta = leggiNumero(scanner, "Scelta: ");
                switch (scelta) {
                    case 1:
                        aggiungiIntervento(scanner, centro);
                        break;
                    case 2:
                        System.out.println(centro.cercaIntervento(leggiTesto(scanner, "Codice: ")));
                        break;
                    case 3:
                        centro.rimuoviIntervento(leggiTesto(scanner, "Codice: "));
                        System.out.println("Intervento rimosso.");
                        break;
                    case 4:
                        mostraInterventi(centro);
                        break;
                    case 5:
                        mostraStatistiche(centro);
                        break;
                    case 6:
                        System.out.println("Uscita.");
                        break;
                    default:
                        System.out.println("Scelta non valida.");
                }
            } catch (DatoNonValidoException | CodiceDuplicatoException | CentroPienoException e) {
                System.out.println("Impossibile aggiungere l'intervento: " + e.getMessage());
            } catch (InterventoNonTrovatoException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Inserire un numero intero valido.");
            } catch (NoSuchElementException e) {
                System.out.println("Input terminato.");
                return;
            }
        } while (scelta != 6);
    }

    private static String leggiTesto(Scanner scanner, String richiesta) {
        System.out.print(richiesta);
        return scanner.nextLine();
    }

    private static int leggiNumero(Scanner scanner, String richiesta) {
        return Integer.parseInt(leggiTesto(scanner, richiesta).trim());
    }

    private static void aggiungiIntervento(Scanner scanner, CentroEmergenze centro)
            throws DatoNonValidoException, CodiceDuplicatoException, CentroPienoException {
        int tipo = leggiNumero(scanner, "Tipo (1 sanitario, 2 antincendio, 3 tecnico): ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo non valido.");
            return;
        }
        String codice = leggiTesto(scanner, "Codice: ");
        String zona = leggiTesto(scanner, "Zona: ");
        int urgenza = leggiNumero(scanner, "Urgenza (1-5): ");
        Intervento intervento;
        switch (tipo) {
            case 1:
                int persone = leggiNumero(scanner, "Persone (1-10): ");
                intervento = new InterventoSanitario(codice, zona, urgenza, persone);
                break;
            case 2:
                int area = leggiNumero(scanner, "Area in metri quadrati (1-100): ");
                intervento = new InterventoAntincendio(codice, zona, urgenza, area);
                break;
            default:
                int guasto = leggiNumero(scanner, "Livello del guasto (1-3): ");
                intervento = new InterventoTecnico(codice, zona, urgenza, guasto);
                break;
        }
        centro.aggiungiIntervento(intervento);
        System.out.println("Intervento aggiunto.");
    }

    private static void mostraInterventi(CentroEmergenze centro) {
        Intervento[] interventi = centro.getInterventi();
        if (interventi.length == 0) {
            System.out.println("Nessun intervento registrato.");
        }
        for (Intervento intervento : interventi) {
            System.out.println(intervento);
        }
    }

    private static void mostraStatistiche(CentroEmergenze centro)
            throws InterventoNonTrovatoException {
        System.out.println("Sanitari: " + centro.contaPerTipo("Sanitario"));
        System.out.println("Antincendio: " + centro.contaPerTipo("Antincendio"));
        System.out.println("Tecnici: " + centro.contaPerTipo("Tecnico"));
        System.out.println("Intervento piu urgente: " + centro.getInterventoPiuUrgente());
        System.out.println("Tempo medio: " + centro.calcolaTempoMedio() + " minuti");
    }
}
