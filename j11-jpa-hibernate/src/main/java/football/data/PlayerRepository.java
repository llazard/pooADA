package football.data;

import football.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

// Le repository des joueurs : Spring Data écrit les méthodes, Hibernate écrit le SQL.
public interface PlayerRepository extends JpaRepository<Player, Integer> {
}
