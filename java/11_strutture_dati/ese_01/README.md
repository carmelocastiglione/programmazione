# Esercitazione: gestione degli ordini di un ristorante

## Obiettivo

Realizza un'applicazione Java per gestire gli ordini di un ristorante
utilizzando `LinkedList`, `Queue` e `Stack`.

Il progetto deve essere comprensibile a studenti che conoscono classi,
oggetti, costruttori, getter, setter, liste, cicli, condizioni e eccezioni di
base.

## Vincoli

Non utilizzare:

- enumerazioni `enum`;
- classi per date e orari;
- `Comparator` o ordinamenti personalizzati;
- Stream API, lambda e programmazione funzionale;
- altre strutture dati non necessarie.

Per reinserire un ordine in testa alla coda utilizzare una
`LinkedList<Ordine>` dichiarata anche come `Queue<Ordine>`, senza utilizzare
`Deque` o metodi `addFirst()` su uno `Stack`.

## Classi da realizzare

### Ordine

Attributi richiesti:

- `int numero`;
- `int numeroTavolo`;
- `String nomeCliente`;
- `String piatto`;
- `int quantita`;
- `double prezzo`.

Prevedi costruttore, getter, setter, metodo `calcolaTotale()` e metodo
`toString()`. Verifica che numero e tavolo siano positivi, testo non vuoto,
quantità maggiore di zero e prezzo maggiore di zero.

### GestoreRistorante

La classe deve gestire quattro strutture dati:

- `LinkedList<Ordine> tuttiOrdini`: ordini ancora presenti nel sistema;
- `Queue<Ordine> ordiniDaPreparare`: ordini in attesa;
- `Stack<Ordine> ordiniPronti`: ordini preparati;
- `Stack<Ordine> ordiniConsegnati`: ordini consegnati.

Implementa le seguenti operazioni.

1. **Inserimento:** aggiunge lo stesso oggetto alla lista generale e alla coda.
   Rifiuta numeri già esistenti.
2. **Preparazione:** estrazioni FIFO dalla coda e inserimento nello stack
   degli ordini pronti.
3. **Annullamento:** estrazione dall'ultimo ordine pronto e reinserimento in
   testa alla coda.
4. **Consegna:** sposta l'ultimo ordine pronto nello stack consegnato.
5. **Visualizzazione:** mostra ordini da preparare, pronti e consegnati senza
   modificare le strutture.
6. **Ricerca:** trova un ordine e indica se è da preparare, pronto o
   consegnato.
7. **Eliminazione:** consente la rimozione solo dagli ordini da preparare.
8. **Modifiche:** consente di modificare quantità o piatto e prezzo solo prima
   della preparazione.
9. **Visualizzazione del tavolo:** mostra tutti gli ordini del tavolo
   indipendentemente dallo stato.
10. **Conto del tavolo:** somma i totali degli ordini del tavolo.
11. **Chiusura del conto:** permette la chiusura solo dopo la consegna di tutti
    gli ordini del tavolo e rimuove tali ordini dalle strutture.

## Menu testuale

Il menu deve contenere:

1. Inserisci un nuovo ordine.
2. Prepara il prossimo ordine.
3. Annulla ultima preparazione.
4. Consegna un ordine.
5. Visualizza ordini da preparare.
6. Visualizza ordini pronti.
7. Visualizza ordini consegnati.
8. Cerca un ordine.
9. Elimina un ordine.
10. Modifica quantità.
11. Modifica piatto.
12. Visualizza ordini di un tavolo.
13. Calcola conto di un tavolo.
14. Chiudi conto di un tavolo.
0. Esci.

Il `Main` deve occuparsi esclusivamente dell'interazione con l'utente e della
lettura dei dati. Tutta la logica delle strutture dati deve essere contenuta nel
`GestoreRistorante`.

## Eccezioni

Usa eccezioni standard ed eccezioni personalizzate.

### Eccezioni personalizzate

- `OrdineNonTrovatoException`: ordine inesistente.
- `OrdineDuplicatoException`: identificativo dell'ordine già utilizzato.
- `OperazioneNonConsentitaException`: operazione vietata nello stato attuale,
  come modificare o eliminare un ordine preparato e chiudere un conto non
  completamente consegnato.
- `StrutturaVuotaException`: estrazione da coda o stack vuoti.

Ogni eccezione deve essere una classe distinta con costruttore che accetti un
messaggio descrittivo. Scegli un'unica strategia coerente: eccezioni controllate
che estendono `Exception` oppure eccezioni non controllate che estendono
`RuntimeException`.

Se scegli eccezioni controllate, utilizza esplicitamente `throw` e `throws`.
Intercetta nel `Main` le eccezioni specifiche generate dal gestore e mostra
messaggi comprensibili all'utente. Gestisci anche input numerici non validi e
parametri illegali impedendo al programma di terminare in modo inatteso.

## Test richiesti

Scrivi una suite JUnit con test indipendenti e dati di prova chiari. Verifica
almeno:

- creazione di un ordine e calcolo del totale;
- rifiuto di identificativi duplicati;
- inserimento e preparazione FIFO;
- annullamento e reinserimento in testa alla coda;
- consegna con logica LIFO;
- gestione di coda e stack vuoti;
- ricerca di ordini esistenti e inesistenti;
- eliminazione consentita e non consentita;
- modifica di quantità, piatto e prezzo;
- modifica di ordini già preparati o consegnati;
- visualizzazione degli ordini di un tavolo;
- calcolo e chiusura del conto;
- rimozione degli ordini dalle strutture dopo la chiusura;
- sollevamento delle eccezioni personalizzate;
- creazione di ordini con dati non validi.

I test devono controllare i risultati delle operazioni e non limitarsi alla
semplice assenza di eccezioni.

## Consegna

Le classi dello scheletro in `src` devono essere completate senza modificare i
requisiti, i nomi delle funzionalità o le altre convenzioni indicate.
