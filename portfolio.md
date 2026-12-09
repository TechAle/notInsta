---
name: NotInsta
tagline: Social photo app offline-first
description: App Android in Java con feed, post, ricerca, profili e impostazioni; crea i post anche senza connessione e sincronizza foto e dati con Firebase.
highlight: Progetto universitario · 5 persone
stack:
  - Java
  - Android
  - Firebase
  - Room
  - Retrofit
  - WorkManager
  - Glide
  - Material Design
  - Gradle
types: [mobile, frontend, API]
priority: 3
status: finished
---

## Contesto

NotInsta nasce come progetto di gruppo per il corso di Mobile Programming: un social fotografico per Android con feed, post, ricerca, profili e impostazioni. L'obiettivo non era solo l'interfaccia, ma il comportamento di un'app reale: dati locali, sincronizzazione con Firebase e creazione di post anche senza connessione.

## Cosa fa

- **Login e registrazione** con Firebase (email/password o Google), recupero password e termini d'uso.
- **Feed home**: galleria dei post degli altri utenti, dal più recente, con lazy loading.
- **Creazione post**: scatta o scegli un'immagine, applica filtri, aggiungi descrizione, tag e sponsorizzazione; il post nasce in locale e viene caricato appena torna la connessione.
- **Profilo**: username, descrizione, immagine e propri post.
- **Ricerca**: utenti per username, post per tag con `#`.
- **Impostazioni**: lingua italiano/inglese, username, password, immagine profilo, logout e cancellazione account.
- **Post sponsorizzati**: Fake Store API per simulare la monetizzazione.
- **Offline**: Room + WorkManager sincronizzano dati e immagini.

## Architettura

Java su Android, divisa in UI layer (Activity e Fragment), ViewModel (Posts, Settings, Users) e data layer. `UserRepository` gestisce autenticazione e profilo; `PostManager` coordina due repository separati per dati e immagini, ognuno con una sorgente locale e una remota. Firestore e Firebase Storage fanno da backend, Room è il database locale, WorkManager esegue la sincronizzazione e Glide carica le immagini. La navigazione usa Navigation Component, Fragment e ViewBinding; i dati sensibili passano da EncryptedSharedPreferences ed EncryptedFile.

## Scelte tecniche

- **Local-first**: il post viene creato su Room e su file locale, poi accodato; la sincronizzazione parte quando c'è rete.
- **Dati e immagini separati**: due repository perché hanno cicli di vita e storage diversi.
- **WorkManager**: sync in background senza bloccare la UI.
- **Fake Store API**: post sponsorizzati senza un backend pubblicitario vero.
- **Sicurezza**: EncryptedSharedPreferences/File per i dati sensibili e Firebase Auth per le credenziali.
- **Internazionalizzazione**: risorse italiane e inglesi.

## Stato e limiti

Progetto didattico concluso: login, feed, creazione post, ricerca, profilo, impostazioni e sync offline funzionano; il backend è Firebase e `google-services.json` è nel repo. I limiti sono quelli di un progetto universitario: niente backend proprietario, sponsorizzazione simulata con Fake Store API e termini/condizioni placeholder. Possibili sviluppi: monetizzazione reale, follow/blocchi e profili pubblici o privati.
