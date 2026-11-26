# Des API en autonomie

Spé Dev Ada, J9 : le hackathon. L'API du J8, exercice 2, avec deux ajouts : un filtre qui ne
trouve rien répond 404, et les tests de route.

Ouvrez ce dossier dans IntelliJ, puis lancez `rpg.RpgApiApplication`.

```
GET http://localhost:8080/heroes?name=gimli
{"error":"Aucun héros ne correspond à votre recherche"}   404
```

| Fichier | Ce qu'il fait |
|---|---|
| `rpg/controller/HeroController.java` | `GET /heroes` répond 404 et un message quand la liste est vide |
| `rpg/controller/HeroControllerTest.java` | `@SpringBootTest` et `MockMvc` : un test OK sur `?name=robin`, un test KO sur `?name=gimli`, et `?role=mage` qui rend les deux mages |

Votre API documentée : http://localhost:8080/swagger-ui.html
