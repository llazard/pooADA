# Spé Dev Ada : les corrections

Les cours, les démos et les corrections de la spé Dev, en Java. Un dossier par journée,
avec son propre README.

| Dossier | Journée |
|---|---|
| [`j03-tests-unitaires/`](j03-tests-unitaires/) | J3 : les tests unitaires avec JUnit 5, la démo de la calculatrice |
| [`j05-poo-en-pratique/`](j05-poo-en-pratique/) | J5 : la POO en pratique, les quatre piliers, l'héritage et les interfaces |
| [`j07-api-sans-framework/`](j07-api-sans-framework/) | J7 : une API à la main, un serveur Java sans framework, et sa route de santé |
| [`j08-spring-boot/`](j08-spring-boot/) | J8 : la même API, en Spring Boot, et la route de santé avec son filtre |
| [`j09-hackathon-api/`](j09-hackathon-api/) | J9 : le hackathon, l'API du J8 dont le filtre vide répond 404, et ses tests de route |
| [`j10-jdbc/`](j10-jdbc/) | J10 : JDBC à la main, un `main` et des DAO sur une base PostgreSQL dans Docker, les clubs de football et leurs joueurs |
| [`j11-jpa-hibernate/`](j11-jpa-hibernate/) | J11 : la même base qu'en J10, en Spring Data JPA, une entité et un repository, Hibernate écrit le SQL |

## Organisation des branches

La branche `main` contient, pour chaque journée, le cours et sa démo. Chaque exercice a sa
branche, préfixée par sa journée : elle ajoute la fiche et le code fourni, puis un commit
« correction ». Les branches sont publiées au fil des corrections.

| Branche | Contenu |
|---|---|
| `main` | les cours et les démos : la calculatrice du J3, les animaux du J5, la route de santé du J7, et son filtre en commentaire, la route de santé du J8, et son filtre, l'exercice 0 du J10, compter les joueurs, et celui du J11, en JPA |
| `j03-exercice-1-fizzbuzz` | J3 : FizzBuzz, puis la règle Qix, testés avec JUnit |
| `j03-exercice-2-mot-de-passe` | J3 : le mot de passe, testé avec JUnit |
| `j03-exercice-3-chiffres-romains` | J3 : les chiffres romains, testés avec JUnit |
| `j05-exercice-1-heros` | J5 : l'équipe de héros, une interface, plusieurs classes qui l'implémentent |
| `j05-exercice-2-playlist` | J5 : la playlist, un attribut qui est un objet, une liste d'objets |
| `j05-exercice-3-salaries` | J5 : les salariés, une classe mère abstraite, la redéfinition |
| `j05-exercice-4-panier` | J5 : le panier, la surcharge de méthodes et de constructeurs |
| `j07-exercice-1-heros-types` | J7 : `GET /heroes`, et en option `GET /roles` |
| `j07-exercice-2-service-filtres` | J7 : le service, les filtres `?name=` et `?role=`. Part de l'exercice 1 |
| `j08-exercice-1-heros-filtres` | J8 : `GET /heroes` et ses filtres, jusqu'aux deux à la fois, et en option `/roles` et `/heroeswithdetail` |
| `j08-exercice-2-ajouter-modifier-supprimer` | J8 : `POST`, `PUT` et `DELETE` sur `/heroes`. Part de l'exercice 1 |
| `j09-hackathon-tests-404` | J9 : `GET /heroes` répond 404 quand aucun héros ne correspond, et `HeroControllerTest`. Part de l'exercice 2 du J8 |
| `j10-exercice-0-lire-les-joueurs-optionnel-1` | J10 : la partie optionnelle 1 de l'exercice 0, `findAll`, `findById`, `findByPosition` et `findByName` |
| `j10-exercice-0-lire-les-joueurs-optionnel-2` | J10 : l'exercice 0 avec ses deux parties optionnelles, et cinq autres requêtes |
| `j10-exercice-1-ajouter-modifier-supprimer` | J10 : `insert`, `update` et `delete`, vérifiées par les GET. Part de la partie optionnelle 1 de l'exercice 0 |
| `j10-exercice-1-ajouter-modifier-supprimer-optionnel` | J10 : la même, sur l'exercice 0 complet |
| `j10-exercice-2-joindre-les-clubs` | J10 : la jointure, `PlayerWithTeam`, `findAllWithTeam` et `findByTeam`. Part de l'exercice 1 |
| `j10-exercice-2-joindre-les-clubs-optionnel` | J10 : la même, avec sa partie optionnelle, `TeamDao` et le `LEFT JOIN`. Part de l'exercice 1 optionnel |
| `j11-exercice-0-compter-les-joueurs-optionnel-1` | J11 : la partie optionnelle 1 de l'exercice 0, `findAll`, `findById`, `findByPosition` et `findByLastName` |
| `j11-exercice-0-compter-les-joueurs-optionnel-2` | J11 : l'exercice 0 avec ses deux parties optionnelles, les requêtes dérivées et le concours du nom le plus long |
| `j11-exercice-1-ajouter-modifier-supprimer` | J11 : ajouter, modifier et supprimer avec `save` et `deleteById`. Part de l'exercice 0 sans optionnel |
| `j11-exercice-2-joindre-les-clubs` | J11 : la jointure, `Team`, `@ManyToOne`, `@EntityGraph` et cinq requêtes dérivées. Part de l'exercice 1 |
| `j11-exercice-2-joindre-les-clubs-optionnel` | J11 : la même, avec sa partie optionnelle, les requêtes JPQL en `@Query` |

Pour récupérer une correction :

```
git fetch
git switch j07-exercice-1-heros-types
```
