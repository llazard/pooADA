# Football : JPA et Hibernate

Spé Dev Ada, J11 : la même base et les mêmes exercices qu'en J10, cette fois avec Spring
Data JPA. Vous n'écrivez plus le SQL : Hibernate l'écrit pour vous. Un `main`
(`CommandLineRunner`), une entité, et un repository.

## L'exercice 0 : compter les joueurs

Ce dossier est le projet généré sur Spring Initializr, avec l'exercice 0 fait ensemble :
l'entité `Player`, le `PlayerRepository` vide, et le `main` qui affiche `count()`. Un projet
Maven, `pom.xml` et `src/`, et une base qui tourne dans Docker.

**1. Démarrez la base.** Docker Desktop doit tourner. Dans ce dossier :

```
docker compose up -d
```

C'est une deuxième base, à côté de celle de J10 : le conteneur `football-jpa-db`, sur le
port 5434. La première fois, Docker joue `sql/01-football.sql` : 6 clubs, 40 joueurs.
`docker compose down -v`, puis `docker compose up -d` : la base repart de zéro.

**2. Ouvrez le projet dans IntelliJ, et lancez `FootballJpaApplication`.** Maven télécharge
les dépendances au premier lancement.

```
=== Football ===
Hibernate: select count(*) from player p1_0
40 joueurs en base
```

La ligne `Hibernate:` est la requête qu'Hibernate a écrite : `spring.jpa.show-sql=true`
l'affiche. Base arrêtée, `docker compose stop`, Spring s'arrête sur une
`JDBCConnectionException` : `Connection to localhost:5434 refused`.

| Fichier | Ce qu'il fait |
|---|---|
| `docker-compose.yml` | démarre PostgreSQL dans un conteneur, sur le port 5434 |
| `sql/01-football.sql` | crée les tables `team` et `player`, et les remplit |
| `application.properties` | la connexion à la base, une console lisible, et les requêtes dans les logs |
| `model/Player.java` | un joueur : une entité, `@Entity`, liée à la table `player` |
| `data/PlayerRepository.java` | le repository des joueurs : hérite de `JpaRepository`, qui donne `count`, `findAll`, `findById`, `save` et `deleteById` |
| `FootballJpaApplication.java` | le point d'entrée : appelle `playerRepository.count()`, et l'affiche |
| `pom.xml` | les dépendances : Spring Data JPA et le pilote PostgreSQL |

Les fiches des exercices sont dans `ressources/`.

## Les corrections

Une branche par exercice, publiée après sa correction : elle remplace le `src/` de ce
dossier par le code de l'exercice.

| Branche | Contenu |
|---|---|
| `j11-exercice-0-compter-les-joueurs-optionnel-1` | la partie optionnelle 1 de l'exercice 0 : `findAll`, `findById`, `findByPosition` et `findByLastName` |
| `j11-exercice-0-compter-les-joueurs-optionnel-2` | l'exercice 0 avec ses deux parties optionnelles : la même, puis les requêtes dérivées de la partie optionnelle 2, et le concours du nom le plus long |
| `j11-exercice-1-ajouter-modifier-supprimer` | ajouter, modifier et supprimer avec `save` et `deleteById`. Part de l'exercice 0 sans optionnel |
| `j11-exercice-2-joindre-les-clubs` | la jointure : l'entité `Team`, le lien `@ManyToOne`, `@EntityGraph`, et les cinq requêtes de la consigne, sans `@Query`. Part de l'exercice 1 |
| `j11-exercice-2-joindre-les-clubs-optionnel` | la même, avec la partie optionnelle : les requêtes JPQL, `@Query`, âge moyen, âge maximum et postes sans doublon |

Avant l'exercice 2, remettez la base à zéro : `docker compose down -v`, puis
`docker compose up -d`.
