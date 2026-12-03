# Football : JDBC à la main

Spé Dev Ada, J10 : un programme Java qui lit et écrit dans une base PostgreSQL, sans
framework. Un `main`, des DAO, et des `PreparedStatement`. La base, elle, est fournie :
des clubs de football et leurs joueurs.

## L'exercice 0 : compter les joueurs

Ce dossier est le projet de départ, `football.zip`, avec l'exercice 0 fait ensemble :
`count()` dans `PlayerDao`, et le `main` qui l'affiche. Un projet Maven, `pom.xml` et
`src/`, et une base qui tourne dans Docker.

**1. Démarrez la base.** Docker Desktop doit tourner. Dans ce dossier :

```
docker compose up -d
```

La première fois, Docker crée la base et joue `sql/01-football.sql` : 6 clubs, 40 joueurs.
`docker compose down -v`, puis `docker compose up -d` : la base repart de zéro.

**2. Renseignez votre connexion.** Copiez `config.properties.example` en
`config.properties`, dans ce dossier. **`config.properties` n'est pas versionné**, il porte
un mot de passe.

**3. Ouvrez le projet dans IntelliJ, et lancez `Main`.** Maven télécharge le pilote JDBC au
premier lancement.

```
=== Football ===
40 joueurs en base
```

Base arrêtée, `docker compose stop` :

```
=== Football ===
La base n'a pas répondu : Connection to localhost:5433 refused. …
```

| Fichier | Ce qu'il fait |
|---|---|
| `docker-compose.yml` | démarre PostgreSQL dans un conteneur, sur le port 5433 |
| `sql/01-football.sql` | crée les tables `team` et `player`, et les remplit |
| `data/Database.java` | ouvre la connexion à la base. **La seule classe qui le fait** |
| `data/README.md` | comment fonctionne un `PreparedStatement`, et pourquoi il protège de l'injection SQL |
| `data/PlayerDao.java` | le DAO des joueurs : `count()`, et `readPlayer`, qui range une ligne de `player` dans un `Player` |
| `model/Player.java` | un joueur : une ligne de la table `player`, et sa méthode `describe()` |
| `Main.java` | le point d'entrée : appelle `playerDao.count()`, et affiche le message de la base si elle ne répond pas |
| `pom.xml` | la dépendance du projet : le pilote JDBC PostgreSQL |

**Un DAO** (Data Access Object, objet d'accès aux données) est la classe qui porte tout le
SQL d'une table : `PlayerDao` pour `player`, `TeamDao` pour `team`. Le reste du programme
lui demande des objets, `playerDao.findAll()`, et ne voit jamais une requête. Le paquet
`model` n'a aucun SQL ; le paquet `data` a tout le SQL.

Les fiches des exercices sont dans `ressources/`.

## Les corrections

Une branche par exercice, publiée après sa correction : elle remplace le `src/` de ce
dossier par le code de l'exercice.

| Branche | Contenu |
|---|---|
| `j10-exercice-0-lire-les-joueurs-optionnel-1` | la partie optionnelle 1 de l'exercice 0 : `findAll`, `findById`, `findByPosition` et `findByName` |
| `j10-exercice-0-lire-les-joueurs-optionnel-2` | l'exercice 0 avec ses deux parties optionnelles : la même, puis les cinq requêtes de la partie optionnelle 2 |
| `j10-exercice-1-ajouter-modifier-supprimer` | `insert`, `update` et `delete`, exécutées par `executeUpdate()` et vérifiées par les GET. Part de la partie optionnelle 1 de l'exercice 0 |
| `j10-exercice-1-ajouter-modifier-supprimer-optionnel` | la même, sur l'exercice 0 complet |
| `j10-exercice-2-joindre-les-clubs` | la jointure : `PlayerWithTeam`, `findAllWithTeam` et `findByTeam`. Part de l'exercice 1 |
| `j10-exercice-2-joindre-les-clubs-optionnel` | la même, avec la partie optionnelle : `Team` et `TeamDao`, `countByTeam`, le `LEFT JOIN`, les clubs sans joueur et l'âge moyen par club. Part de l'exercice 1 optionnel |

Avant l'exercice 2, remettez la base à zéro : `docker compose down -v`, puis
`docker compose up -d`.
