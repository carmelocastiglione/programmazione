# Esercitazione: spedizione speleologica

## Scenario

Una squadra di speleologi sta esplorando una grotta. Deve pianificare il
percorso tra i vari tratti, gestire gli esploratori in attesa di attraversare
una strettoia e tenere traccia degli attrezzi caricati nello zaino. Le tre
attività sono indipendenti e richiedono comportamenti diversi delle strutture
dati.

## Obiettivo

Completa un'applicazione Java che utilizza `LinkedList`, `Queue` e `Stack`,
oltre a eccezioni standard e personalizzate. Il focus è sulla manipolazione di
sequenze, sull'ordine FIFO/LIFO e sulla validazione delle operazioni.

## Vincoli

Nel codice dell'applicazione non utilizzare:

- enumerazioni `enum`;
- classi per date e orari;
- `Deque`, mappe o altre strutture dati al posto di quelle richieste;
- Stream API, lambda o programmazione funzionale.

Utilizza:

- `LinkedList<Tratta>` per il percorso, che deve supportare modifiche per
  posizione;
- `LinkedList<Esploratore>` dichiarata come `Queue<Esploratore>` per la coda
  alla strettoia;
- `Stack<Attrezzo>` per lo zaino.

Non esporre le collezioni con getter. La logica deve stare in
`SpedizioneSpeleologica`, non nel menu.

## Classi da completare

### `Tratta`

Rappresenta un tratto del percorso e contiene:

- `int codice`: identificativo positivo;
- `String nome`: nome non vuoto del tratto;
- `double lunghezzaMetri`: lunghezza positiva.

Implementa costruttore, getter, setter e `toString()`. I dati non validi devono
generare `IllegalArgumentException`.

### `Esploratore`

Contiene:

- `int codice`: identificativo positivo;
- `String nome`: nome non vuoto.

Implementa costruttore, getter, setter e `toString()`. I dati non validi devono
generare `IllegalArgumentException`.

### `Attrezzo`

Contiene:

- `int codice`: identificativo positivo;
- `String nome`: nome non vuoto;
- `double pesoKg`: peso positivo.

Implementa costruttore, getter, setter e `toString()`. I dati non validi devono
generare `IllegalArgumentException`.

### `SpedizioneSpeleologica`

Gestisce tre strutture indipendenti:

- `LinkedList<Tratta> percorso`: tratti nell'ordine pianificato;
- `Queue<Esploratore> codaStrettoia`: esploratori in attesa di passare;
- `Stack<Attrezzo> zaino`: attrezzi caricati, accessibili dall'alto.

Implementa le operazioni seguenti.

#### Percorso

1. **Aggiunta:** inserisce un tratto nella posizione indicata, da `0` a
   `size()`. Rifiuta codici già presenti.
2. **Ricerca:** trova un tratto tramite codice o solleva
   `TrattaNonTrovataException`.
3. **Rimozione:** rimuove un tratto tramite codice.
4. **Spostamento:** sposta un tratto esistente nella posizione finale indicata.
   Dopo la rimozione dalla posizione iniziale, sono valide le posizioni da `0`
   alla nuova `size()` inclusa.
5. **Visualizzazione:** mostra il percorso nell'ordine corrente senza
   modificarlo.
6. **Lunghezza totale:** restituisce la somma delle lunghezze dei tratti.

#### Strettoia

7. **Accodamento:** aggiunge un esploratore in fondo alla coda. Non permette
   che due esploratori con lo stesso codice siano contemporaneamente in coda.
8. **Passaggio:** fa passare e restituisce il primo esploratore (FIFO).
   Solleva `StrutturaVuotaException` se la coda è vuota.
9. **Visualizzazione:** mostra gli esploratori in attesa senza rimuoverli.

#### Zaino

10. **Caricamento:** aggiunge un attrezzo in cima allo zaino. Rifiuta codici
    già presenti.
11. **Utilizzo:** rimuove e restituisce l'attrezzo in cima, ma solo se il
    codice richiesto corrisponde all'attrezzo accessibile. Se lo zaino è vuoto
    solleva `StrutturaVuotaException`; se l'attrezzo richiesto non è in cima,
    solleva `OperazioneNonConsentitaException` senza modificare lo zaino.
12. **Visualizzazione:** mostra lo zaino dall'attrezzo in cima a quello in
    fondo, senza modificarlo.
13. **Peso totale:** restituisce la somma dei pesi di tutti gli attrezzi nello
    zaino.

Per posizioni fuori intervallo usa `IndexOutOfBoundsException`. Le operazioni
che falliscono non devono lasciare le strutture in uno stato parzialmente
modificato.

### `App` (facoltativa)

Il menu non è obbligatorio e non sarà valutato. Se desideri realizzarlo,
puoi completare `App` con un menu testuale che usa `Scanner` e permette di:

1. Aggiungere un tratto al percorso.
2. Cercare un tratto.
3. Rimuovere un tratto.
4. Spostare un tratto.
5. Visualizzare il percorso.
6. Calcolare la lunghezza totale del percorso.
7. Mettere un esploratore in coda alla strettoia.
8. Far passare il prossimo esploratore.
9. Visualizzare la coda.
10. Caricare un attrezzo nello zaino.
11. Utilizzare l'attrezzo in cima allo zaino.
12. Visualizzare lo zaino.
13. Calcolare il peso totale dello zaino.
0. Uscire.

Se realizzi il menu, gestisci input numerici non validi e mostra messaggi
comprensibili senza terminare inaspettatamente. `App` è il punto di ingresso
dell'applicazione.

## Eccezioni personalizzate

Ogni eccezione deve essere una classe distinta che estende `Exception` e
accetta un messaggio descrittivo:

- `TrattaDuplicataException`: codice del tratto già presente nel percorso;
- `TrattaNonTrovataException`: tratto assente dal percorso;
- `EsploratoreGiaInCodaException`: codice già in attesa alla strettoia;
- `AttrezzoDuplicatoException`: codice dell'attrezzo già nello zaino;
- `OperazioneNonConsentitaException`: attrezzo richiesto non accessibile in
  cima allo zaino;
- `StrutturaVuotaException`: passaggio richiesto con coda vuota o utilizzo
  richiesto con zaino vuoto.

Usa `IllegalArgumentException` per dati non validi e
`IndexOutOfBoundsException` per indici non validi. Dichiara `throws` nei metodi
appropriati e, se realizzi il menu, intercetta le eccezioni in `App`.

## Test richiesti

Completa i test JUnit forniti e aggiungine per verificare almeno:

- validazione degli attributi e dei setter delle tre classi modello;
- inserimento in posizioni diverse, spostamento e rimozione dei tratti;
- rifiuto di tratti duplicati, ricerca di tratti inesistenti e calcolo della
  lunghezza totale;
- ordine FIFO della coda, rifiuto di codici duplicati e coda vuota;
- ordine LIFO dello zaino, attrezzo non accessibile e zaino vuoto;
- visualizzazioni che non modificano le strutture;
- assenza di modifiche alle strutture quando un'operazione non è consentita;
- sollevamento delle eccezioni personalizzate e gestione degli indici invalidi.

I test devono verificare i risultati delle operazioni, non soltanto l'assenza
di eccezioni.

## Consegna

Completa le classi obbligatorie dello scheletro in `src` rispettando requisiti,
nomi delle operazioni e vincoli. `App` è facoltativa. Non modificare la traccia
per adattarla all'implementazione.
