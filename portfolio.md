---
name: NotInsta
tagline: Social fotografico Android, offline-first
description: App Android in Java con feed, post, ricerca e profili, sviluppata in cinque. I post nascono in locale e si sincronizzano con Firebase quando torna la connessione, con Room, WorkManager e repository a doppia sorgente.
highlight: Progetto universitario · 5 persone · offline-first
stack:
  linguaggi: [Java]
  database: [Firebase]
  devops: [Gradle]
types: [mobile]
priority: 2
status: finished
start_date: 2023-11
end_date: 2024-02
---

Un'app che funziona anche senza rete, perché il post nasce in locale e sale su Firebase quando la connessione torna.

## Contesto

NotInsta è il progetto di gruppo del corso di Mobile Programming: un social fotografico per Android, sviluppato in cinque. Il vincolo era farlo comportare come un'app vera e non come un esercizio di interfaccia: autenticazione, dati locali, sincronizzazione con Firebase e la possibilità di creare un post anche senza connessione.

## Il mio ruolo

Ho coordinato il gruppo: divisione del lavoro, merge delle pull request e decisioni condivise sull'architettura. In prima persona ho realizzato le schermate di login e della home, con la navigazione tra feed, ricerca e profilo.

Il coordinamento non è stato solo organizzativo. Con cinque persone sullo stesso repository capitava che un merge rompesse la build, e parte del mio lavoro è stato rintracciare il crash e rimettere l'app in uno stato funzionante. Ho anche corretto la regola dei post sponsorizzati, che erano impostati con una probabilità così bassa da non uscire quasi mai.

## Screenshot

<table>
  <tr>
    <td><img src="https://raw.githubusercontent.com/TechAle/notInsta/main/Screenshots/Screenshot_20240617_215347.png" alt="Login" width="220"></td>
    <td><img src="https://raw.githubusercontent.com/TechAle/notInsta/main/Screenshots/Screenshot_20240617_215758.png" alt="Home" width="220"></td>
  </tr>
  <tr>
    <td><img src="https://raw.githubusercontent.com/TechAle/notInsta/main/Screenshots/Screenshot_20240617_221042.png" alt="Modifica immagine" width="220"></td>
    <td><img src="https://raw.githubusercontent.com/TechAle/notInsta/main/Screenshots/Screenshot_20240617_220800.png" alt="Profilo" width="220"></td>
  </tr>
</table>

## Cosa fa

- **Login e registrazione** con Firebase (email e password oppure Google), recupero password, termini d'uso e cancellazione dell'account.
- **Feed**: i post degli altri utenti dal più recente, con caricamento progressivo a blocchi di 16.
- **Creazione di un post**: scatto o scelta dell'immagine, filtri (tonalità, luminosità, contrasto, saturazione, effetto pixelato), descrizione, tag e flag sponsorizzato.
- **Profilo**: username, descrizione, immagine e propri post.
- **Ricerca**: utenti per username, post per tag con `#`.
- **Impostazioni**: lingua italiano o inglese, cambio username, cambio password, immagine del profilo, logout.
- **Post sponsorizzati**: un post su tre arriva dalla Fake Store API, per simulare la monetizzazione.
- **Offline**: il post viene scritto su Room e sul file locale, e caricato su Firestore e Firebase Storage appena torna la rete.

## Architettura

- **Interfaccia**: Activity, Fragment, Navigation Component e ViewBinding.
- **ViewModel**: post, utente e immagine processata.
- **Dati**: repository che coordinano coppie di sorgenti, una locale e una remota, per i dati e per le immagini. `PostManager` è il punto di ingresso e espone feed, ricerca, creazione e sincronizzazione, parlando con `PostDataRepository`, `PostImageRepository`, la sorgente pubblicitaria e i worker.
- **Persistenza**: Room con il database locale `post_db`; Firestore e Firebase Storage come backend.
- **Sincronizzazione**: WorkManager con tre worker, locale verso remoto, remoto verso locale e caricamento delle immagini.
- **Rete e immagini**: Retrofit e Gson per la Fake Store API, Glide per il caricamento delle immagini.
- **Dipendenze**: risolte a mano da un `ServiceLocator` singleton, senza framework di dependency injection.
- **Sicurezza dei dati**: EncryptedSharedPreferences ed EncryptedFile con AES256.

## Scelte tecniche

- **Local-first con un marcatore nel dato**: il post salvato offline ha `pubblicazione` a null, e la query `SELECT * FROM posts WHERE pubblicazione IS NULL` è ciò che il worker usa per sapere cosa deve ancora salire. Nessuna coda separata da tenere allineata.
- **Dati e immagini in due repository**: hanno storage e cicli di vita diversi, e tenerli separati evita che un caricamento di foto blocchi un aggiornamento di testo.
- **WorkManager invece di thread gestiti a mano**: la sincronizzazione sopravvive alla chiusura dell'app e riparte quando ci sono le condizioni di rete.
- **Fake Store API invece di un backend pubblicitario**: i post sponsorizzati sono prodotti veri presi da un'API pubblica, senza dover simulare un'intera piattaforma.
- **Filtri con ColorMatrix**: tonalità, luminosità, contrasto e saturazione sono matrici di colore applicate al bitmap, il pixelato lavora sui blocchi. Niente shader, perché il risultato doveva restare immediato sul dispositivo.
- **Cifratura dei dati sensibili**: chiavi e valori in EncryptedSharedPreferences, i file con EncryptedFile.

## Stato e limiti

Progetto didattico concluso e funzionante: registrazione, feed, creazione dei post con filtri, ricerca, profilo, impostazioni e sincronizzazione offline girano su Firebase. `google-services.json` è nel repository, perché senza quel file il progetto non si compila.

I limiti sono quelli di un progetto universitario: il backend è Firebase e non proprietario, la sponsorizzazione è simulata, i termini e condizioni sono un segnaposto, la paginazione usa `LIMIT/OFFSET` invece di un cursore e l'unico test automatico copre il modello `Post`.
