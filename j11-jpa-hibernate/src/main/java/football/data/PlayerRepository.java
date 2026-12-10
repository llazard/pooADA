package football.data;

import football.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Le repository des joueurs : Spring Data écrit les méthodes, Hibernate écrit le SQL.
// count, findAll, findById, save, deleteById sont hérités de JpaRepository.
public interface PlayerRepository extends JpaRepository<Player, Integer> {

    // Exercice 0, partie optionnelle 1 : les joueurs d'un poste
    List<Player> findByPosition(String position);

    // Exercice 0, partie optionnelle 1 : les joueurs d'un nom
    List<Player> findByLastName(String lastName);

    // Exercice 0, partie optionnelle 2 : les joueurs plus âgés qu'un âge donné
    List<Player> findByAgeGreaterThan(int age);

    // Partie optionnelle 2 : le nom commence par une lettre ; Spring Data ajoute le %
    List<Player> findByLastNameStartingWith(String letter);

    // Partie optionnelle 2 : les joueurs d'un poste, plus âgés qu'un âge donné
    List<Player> findByPositionAndAgeGreaterThan(String position, int age);

    // Partie optionnelle 2 : une tranche d'âge, du plus jeune au plus âgé, puis par nom
    List<Player> findByAgeBetweenOrderByAgeAscLastNameAsc(int min, int max);

    // Partie optionnelle 2 : les trois plus âgés parmi plusieurs postes
    List<Player> findTop3ByPositionInOrderByAgeDesc(List<String> positions);

    // Partie optionnelle 2, question 6 : le concours du nom le plus long, au moins un résultat.
    // Une réponse parmi d'autres : chaque mot du nom attend son paramètre, dans l'ordre,
    // sauf IsNotNull
    List<Player> findDistinctTop3ByFirstNameStartingWithIgnoreCaseAndLastNameContainingIgnoreCaseAndPositionInAndAgeBetweenAndShirtNumberGreaterThanEqualAndShirtNumberLessThanAndTeamIdIsNotNullAndTeamIdNotInOrderByAgeDescShirtNumberAscLastNameAscFirstNameAsc(
            String firstNameStart, String lastNamePart, List<String> positions, int minAge, int maxAge,
            int minShirtNumber, int maxShirtNumber, List<Integer> excludedTeamIds);
}
