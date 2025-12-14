#  Projet Morpion avec IA générative

##  Objectif du projet
L’objectif de ce projet est de créer un jeu de **morpion jouable dans la console**, où un **joueur humain affronte une IA générative**.  
Chaque partie jouée est **enregistrée dans un fichier texte** à la fin du jeu.


##  Fonctionnement général du jeu
- Le jeu démarre dans la console
- Le plateau de morpion (3x3) s’affiche
- Le joueur entre ses coordonnées
- L’IA joue à son tour
- Le jeu continue jusqu’à :
  - un gagnant  
  - ou un match nul
- À la fin de la partie, le résultat est sauvegardé dans un fichier texte


##  Organisation du projet
Le projet est découpé en plusieurs classes simples, chacune avec **une seule responsabilité**.

###  MorpionMain.java
- Point d’entrée du programme
- Contient la méthode `main`
- Crée les objets et lance le jeu

###  GameEngine.java
- Gère le déroulement d’une partie
- Alterne les tours entre le joueur et l’IA
- Vérifie si la partie est terminée
- Demande la sauvegarde de la partie

###  Board.java
- Représente la grille 3x3
- Place les symboles (`X` et `O`)
- Affiche le plateau dans la console
- Vérifie s’il y a un gagnant

###  ConsoleUI.java
- Gère l’affichage dans la console
- Demande les coordonnées au joueur
- Affiche les messages du jeu

###  AiService.java
- Gère la communication avec l’IA générative
- Envoie l’état du jeu à l’IA
- Récupère sa réponse

###  IAServiceInterface.java
- Définit ce qu’une IA doit savoir faire
- Permet de changer d’IA plus tard

###  AiMoveService.java
- Analyse la réponse de l’IA
- Extrait les coordonnées proposées
- Vérifie que le coup est valide

###  FilePersistenceService.java
- Sauvegarde les parties jouées
- Enregistre les coups et le résultat final

###  morpion_save.txt
- Fichier texte contenant l’historique des parties jouées


