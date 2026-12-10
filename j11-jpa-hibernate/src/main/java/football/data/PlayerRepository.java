package football.data;

import football.model.Player;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Le repository des joueurs : Spring Data écrit les méthodes, Hibernate écrit le SQL.
// count, findAll, findById, save, deleteById sont hérités de JpaRepository.
public interface PlayerRepository extends JpaRepository<Player, Integer> {

    // Question 0, avec jointure : les joueurs et leur club, en une requête.
    // Le By final est obligatoire, même sans condition
    @EntityGraph(attributePaths = "team") // lire aussi le club du joueur
    List<Player> findAllWithTeamBy();

    // 1. L'effectif d'un club, par son nom ; TeamName, c'est le name du team du joueur
    @EntityGraph(attributePaths = "team")
    List<Player> findByTeamNameOrderByShirtNumber(String teamName);

    // 2. Le nombre de joueurs d'un club : rend un long, pas des joueurs
    long countByTeamName(String teamName);

    // 3. Les joueurs d'un club à un poste
    @EntityGraph(attributePaths = "team")
    List<Player> findByTeamNameAndPosition(String teamName, String position);

    // 4. Les joueurs sans club
    @EntityGraph(attributePaths = "team")
    List<Player> findByTeamIsNull();

    // 5. Les joueurs des clubs fondés avant une année, par club, puis par nom
    @EntityGraph(attributePaths = "team")
    List<Player> findByTeamFoundedYearLessThanOrderByTeamNameAscLastNameAsc(int year);
}
