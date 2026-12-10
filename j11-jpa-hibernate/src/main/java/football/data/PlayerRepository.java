package football.data;

import football.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

// Le repository des joueurs : Spring Data écrit les méthodes, Hibernate écrit le SQL.
// count, findAll, findById, save, deleteById sont hérités de JpaRepository.
public interface PlayerRepository extends JpaRepository<Player, Integer> {
}
