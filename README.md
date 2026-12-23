# TPPressing – Gestion d’un pressing en Java

Projet de Camille Haquin et Rose Tesse (groupe B).

## Contexte
TP de programmation orientée objet : un pressing doit suivre ses clients, les vêtements déposés, la prestation choisie, son prix et la date de récupération.

## Objectifs
- Appliquer l’encapsulation, l’héritage, les classes abstraites et le polymorphisme.
- Conserver les données d’une exécution à l’autre dans des fichiers texte.
- Suivre le développement avec Git et GitHub.

## Fonctionnalités réalisées
- Affichage de l’établissement, des clients et des dépôts.
- Dépôt de vêtements (création automatique du client s’il est inconnu).
- Trois prestations : standard, express (repassage en option), intensive (selon la tache).
- Retrait des vêtements d’un client.
- Liste des dépôts d’une date, ou d’un client entre deux dates.
- Sauvegarde et chargement automatiques.

## Technologies
Java (testé avec le JDK 21), NetBeans, Git, GitHub.

## Ouvrir et exécuter
**NetBeans** : *File > Open Project*, choisir ce dossier, puis *Run*. Le projet est réglé sur le JDK 26 ; avec une autre version, la changer dans *Properties > Sources / Libraries*.

**Terminal** (depuis la racine du dépôt) :

    javac -d out src/tppressing/*.java
    java -cp out tppressing.TPPressing

Les fichiers `FichierClients.txt` et `FichierDepots.txt` sont créés en quittant avec `0`.

## Organisation
    src/tppressing/   code source (8 classes)
    nbproject/        configuration NetBeans

## Limites connues
- Une date ou un nombre mal saisi arrête le programme, sans sauvegarde.
- Capacité fixe : 25 clients et 60 dépôts.
- Au chargement, le prix est recalculé avec les tarifs actuels.
