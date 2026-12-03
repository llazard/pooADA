# Football : JDBC à la main

Spé Dev Ada, J10 : un programme Java qui lit et écrit dans une base PostgreSQL, sans
framework. Un `main`, des DAO, et des `PreparedStatement`. La base, elle, est fournie :
des clubs de football et leurs joueurs.

## Le projet de départ

Ce dossier est le projet de départ de l'exercice 0, le même que `football.zip` : un projet
Maven, `pom.xml` et `src/`, et une base qui tourne dans Docker.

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
premier lancement. Le programme affiche `=== Football ===`, et rien d'autre : la première
opération, compter les joueurs, s'écrit à la fiche 0.

| Fichier | Ce qu'il fait |
|---|---|
| `docker-compose.yml` | démarre PostgreSQL dans un conteneur, sur le port 5433 |
| `sql/01-football.sql` | crée les tables `team` et `player`, et les remplit |
| `data/Database.java` | ouvre la connexion à la base. **La seule classe qui le fait** |
| `data/README.md` | comment fonctionne un `PreparedStatement`, et pourquoi il protège de l'injection SQL |
| `data/PlayerDao.java` | le DAO des joueurs. Aucune opération, seulement `readPlayer`, qui range une ligne de `player` dans un `Player` |
| `model/Player.java` | un joueur : une ligne de la table `player`, et sa méthode `describe()` |
| `Main.java` | le point d'entrée. À compléter |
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
| `j10-exercice-0-lire-les-joueurs-sans-optionnel` | `count()`, et le `main` qui affiche `40 joueurs en base`, ou le message de la base si elle ne répond pas |
| `j10-exercice-0-lire-les-joueurs` | la même, avec la partie optionnelle : `findAll`, `findById`, `findByPosition`, `findByName`, puis les cinq requêtes de la partie optionnelle 2 |
| `j10-exercice-1-ajouter-modifier-supprimer` | `insert`, `update` et `delete`, exécutées par `executeUpdate()` et vérifiées par les GET. Part de l'exercice 0 avec sa partie optionnelle |
| `j10-exercice-2-joindre-les-clubs` | `PlayerWithTeam`, `findAllWithTeam` et `findByTeam` ; en option `Team` et `TeamDao`, `countByTeam`, le `LEFT JOIN`, les clubs sans joueur et l'âge moyen par club. Part de l'exercice 1 |

Avant l'exercice 2, remettez la base à zéro : `docker compose down -v`, puis
`docker compose up -d`.
