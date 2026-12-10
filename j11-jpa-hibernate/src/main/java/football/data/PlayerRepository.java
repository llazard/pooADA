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
}
