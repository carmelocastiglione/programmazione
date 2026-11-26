# Verifica: centro di smistamento emergenze

**Durata: 2 ore.** Una centrale riceve segnalazioni sanitarie, antincendio e
tecniche. Ogni segnalazione diventa un intervento: la centrale deve registrarlo,
calcolarne priorità e durata stimata e aiutare l'operatore a decidere quale
gestire per primo.

Realizza il programma utilizzando **ereditarietà, classi astratte, interfacce,
polimorfismo ed eccezioni**. Per la collezione usa un **array a dimensione
fissa**, non `ArrayList` o altre collezioni.

## Come svolgere la verifica

1. Apri questa cartella come progetto separato in VS Code. In `src` trovi le
   firme dei metodi e i commenti, ma non gli attributi né le implementazioni
   degli interventi e del centro. L'interfaccia, le quattro eccezioni checked
   e le relazioni `extends` e `implements` sono già fornite. I commenti
   descrivono i requisiti di ogni metodo, comprese formule ed eccezioni.
2. Dichiara gli attributi e completa i metodi sostituendo le istruzioni
   `throw new UnsupportedOperationException("Da completare")`. Nei costruttori
   delle sottoclassi mantieni `super(...)` come prima istruzione.
3. Mantieni nomi, parametri, tipi di ritorno e clausole `throws`: i test li
   utilizzano. Puoi aggiungere metodi privati di supporto e costanti.
   Non modificare i test.
4. I test compilano e possono essere eseguiti da subito. Molti falliscono
   inizialmente perché le implementazioni non sono ancora complete.
5. Completa anche il menu in `App`: i test automatici non lo verificano.

## Modello e attributi

`Intervento` è una classe astratta che implementa l'interfaccia `Stimabile`.
`InterventoSanitario`, `InterventoAntincendio` e `InterventoTecnico` sono
sottoclassi concrete di `Intervento`. Usa il riferimento alla sovraclasse per
memorizzare insieme interventi di tipi diversi e invocare polimorficamente i
metodi ridefiniti.

Dichiara i seguenti attributi **privati** e inizializzali nei costruttori:

| Classe | Attributi |
| --- | --- |
| `Intervento` | `codice`, `zona`: `String`; `urgenza`: `int` |
| `InterventoSanitario` | `persone`: `int` |
| `InterventoAntincendio` | `area`: `int`, in metri quadrati |
| `InterventoTecnico` | `livelloGuasto`: `int` |
| `CentroEmergenze` | `nome`: `String`; `interventi`: `Intervento[]` di 20 elementi; `numeroInterventi`: `int` |

Le sottoclassi non devono ridichiarare gli attributi ereditati. Nel centro,
`numeroInterventi` parte da zero e indica quanti elementi sono effettivamente
presenti, non la capacità dell'array.

## Dati comuni e validazione

- Il costruttore di `Intervento` rifiuta codice o zona `null`, vuoti o composti
  solo da spazi, e urgenza fuori dall'intervallo **1–5**, estremi inclusi.
  In questi casi lancia `DatoNonValidoException`.
- Conserva codice e zona esattamente come ricevuti. I codici sono confrontati
  con `String.equals`: maiuscole, minuscole e spazi sono significativi.
- `setUrgenza` applica la stessa validazione dell'urgenza. I setter delle
  sottoclassi applicano i limiti indicati nella tabella successiva. Un setter
  che riceve un valore non valido lancia `DatoNonValidoException` senza
  modificare il valore precedente. Anche i costruttori delle sottoclassi
  rifiutano i rispettivi valori non validi con la stessa eccezione.
- Completa i getter, `getTipo`, `calcolaPriorita` e `calcolaTempoStimato`.
  Quest'ultimo è il metodo dell'interfaccia `Stimabile`.
- `Intervento.toString()` descrive almeno codice, zona, urgenza e tipo.

## Tipi di intervento e formule

Tutti i calcoli sono interi. In particolare `area / 10` e `area / 2` usano la
divisione intera Java, che scarta l'eventuale parte decimale.

| Tipo e valore di `getTipo()` | Dato specifico valido | Priorità | Durata stimata, in minuti |
| --- | --- | --- | --- |
| Sanitario: `"Sanitario"` | `persone` da 1 a 10 | `urgenza * 10 + persone * 2` | `20 + persone * 5` |
| Antincendio: `"Antincendio"` | `area` da 1 a 100 | `urgenza * 10 + area / 10` | `20 + area / 2` |
| Tecnico: `"Tecnico"` | `livelloGuasto` da 1 a 3 | `urgenza * 10 + livelloGuasto * 3` | `10 + livelloGuasto * 20` |

Tutti gli estremi sono inclusi. Per esempio, un intervento antincendio con
urgenza 2 e area 50 ha priorità 25 e durata 45 minuti. La priorità e la durata
devono riflettere i valori correnti, anche dopo l'uso dei setter.

## CentroEmergenze

- Il costruttore riceve il nome del centro, crea l'array e inizializza il
  conteggio. Per il nome del centro non è richiesta validazione.
- `aggiungiIntervento` verifica, nell'ordine: intervento non `null` (altrimenti
  `DatoNonValidoException`), codice non già presente
  (`CodiceDuplicatoException`), spazio disponibile (`CentroPienoException`).
  Se una verifica fallisce, il centro non cambia. Un intervento valido viene
  aggiunto in fondo.
- `cercaIntervento` cerca per codice e restituisce l'intervento; se non esiste
  lancia `InterventoNonTrovatoException`. Anche un codice di ricerca `null`
  non corrisponde a nessun intervento.
- `rimuoviIntervento` cerca per codice; se non esiste lancia
  `InterventoNonTrovatoException`. Se esiste, lo rimuove, sposta gli elementi
  successivi per mantenere l'ordine e libera l'ultima posizione occupata.
- `getInterventi` restituisce un **nuovo array** contenente solo gli interventi
  presenti, nello stesso ordine. Copia i riferimenti agli interventi, non è
  necessario copiarne gli oggetti.
- `getInterventoPiuUrgente` restituisce l'intervento con **priorità calcolata**
  maggiore; a parità restituisce il primo nell'ordine corrente.
  `calcolaTempoMedio` restituisce la media delle durate calcolate come `double`,
  senza troncare la parte decimale. Entrambi lanciano
  `InterventoNonTrovatoException` se il centro è vuoto.
- `contaPerTipo` conta gli interventi con `getTipo()` uguale alla stringa
  ricevuta, rispettando maiuscole e minuscole. Per un tipo sconosciuto o `null`
  restituisce zero.
- `toString()` include il nome e il conteggio nel formato
  `Interventi totali: 3`, usando il numero effettivo.

## Menu e gestione delle eccezioni

In `App.main` crea un centro chiedendone il nome e realizza, con `Scanner` e un
ciclo `do-while`, un menu che consenta di:

1. aggiungere un intervento, chiedendo tipo e dati necessari;
2. cercare un intervento per codice e visualizzarlo;
3. rimuovere un intervento per codice;
4. visualizzare gli interventi registrati;
5. mostrare l'intervento più urgente, il tempo medio e il numero di interventi
   per ciascun tipo;
6. uscire.

Gestisci gli errori con `try` e **più clausole `catch`**, mostrando messaggi
chiari senza terminare il menu per un dato non valido, un duplicato, il centro
pieno, un intervento non trovato o un numero inserito in formato errato.
Usa almeno una clausola **multi-catch** (`catch (EccezioneA | EccezioneB e)`).
Le eccezioni delle operazioni del modello devono essere dichiarate con `throws`
nelle firme già fornite e gestite nel menu.

## Eseguire i test

Servono un JDK 17 o successivo e JUnit Platform Console Standalone 6.1.3 in
`lib\junit-platform-console-standalone-6.1.3.jar`. Se il JAR manca, scaricalo da
[Maven Central](https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/6.1.3/junit-platform-console-standalone-6.1.3.jar)
e inseriscilo in `lib`. Il JAR e i file compilati possono essere esclusi da Git.

Con **Extension Pack for Java** avvia `InterventiTest` e `CentroEmergenzeTest`
dalla vista **Testing** di VS Code. I casi sono indipendenti e quelli
parametrizzati verificano separatamente i valori ai limiti. I test del centro
usano anche interventi fittizi, per verificare la gestione senza dipendere dalle
formule delle sottoclassi concrete; rimangono comunque necessari un
costruttore funzionante di `Intervento` e le operazioni usate per preparare
ciascun caso. In alternativa, da PowerShell nella cartella della verifica:

```powershell
New-Item -ItemType Directory -Force build | Out-Null
$jar = "lib\junit-platform-console-standalone-6.1.3.jar"
$sorgenti = @(Get-ChildItem src\*.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -cp $jar -d build $sorgenti
if ($LASTEXITCODE -eq 0) {
    java -jar $jar execute --class-path build --scan-class-path --fail-if-no-tests
}
```

Il successo dei test non verifica il menu: provalo manualmente, anche con input
non valido, usando `java -cp build App` dopo la compilazione. Non distribuire
agli studenti file compilati preesistenti nelle cartelle `bin` o `build`.

## Per il docente: soluzione

La cartella `soluzione` contiene un'implementazione completa, incluso il menu.
Non distribuirla agli studenti e non compilarla insieme agli scheletri di `src`:
contengono classi con gli stessi nomi. Per eseguire i test di `src` sulla
soluzione, da PowerShell nella cartella della verifica:

```powershell
New-Item -ItemType Directory -Force build-soluzione | Out-Null
$jar = "lib\junit-platform-console-standalone-6.1.3.jar"
$sorgenti = @(Get-ChildItem soluzione\*.java | ForEach-Object { $_.FullName })
$test = @(Get-ChildItem src\*Test.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -cp $jar -d build-soluzione $sorgenti $test
if ($LASTEXITCODE -eq 0) {
    java -jar $jar execute --class-path build-soluzione --scan-class-path --fail-if-no-tests
}
```

Per provare il menu della soluzione dopo la compilazione, esegui
`java -cp build-soluzione App`.
