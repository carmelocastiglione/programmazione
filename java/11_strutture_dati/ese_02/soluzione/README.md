# Soluzione della spedizione speleologica

Questa cartella contiene una soluzione indipendente dallo scheletro in `src`.
Le due cartelle definiscono classi con gli stessi nomi: non compilare insieme
i rispettivi sorgenti applicativi.

Il menu crea gli oggetti e non modifica i loro codici dopo l'inserimento.
Poiché la traccia richiede setter pubblici e i test richiedono gli stessi
oggetti, chi usa direttamente l'API deve evitare di modificare i codici
mentre gli oggetti si trovano nelle strutture: altrimenti potrebbe creare
duplicati senza passare dai controlli della spedizione.

Entrambe le cartelle contengono la suite completa di test. Esegui i test
separatamente: le classi applicative di `src` e `soluzione` hanno gli stessi
nomi e non vanno compilate insieme. Da PowerShell nella cartella
dell'esercizio:

```powershell
New-Item -ItemType Directory -Force -Path .\bin-src
javac -encoding UTF-8 -cp "lib\junit-platform-console-standalone-6.1.3.jar" -d bin-src src\*.java
java -jar "lib\junit-platform-console-standalone-6.1.3.jar" execute --class-path bin-src --scan-class-path

New-Item -ItemType Directory -Force -Path .\bin-soluzione
javac -encoding UTF-8 -cp "lib\junit-platform-console-standalone-6.1.3.jar" -d bin-soluzione soluzione\*.java
java -jar "lib\junit-platform-console-standalone-6.1.3.jar" execute --class-path bin-soluzione --scan-class-path
```

Il menu è facoltativo e non viene verificato dai test. Per avviare quello
presente nella soluzione dopo la compilazione:

```powershell
java -cp bin-soluzione App
```
