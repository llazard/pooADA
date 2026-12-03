import data.PlayerDao;
import model.Player;

import java.sql.SQLException;
import java.util.List;

/**
 * Point d'entrée du projet Football.
 *
 * Une règle : aucune requête SQL ici. Le SQL est porté par les DAO, dans data.
 * Le main appelle juste les méthodes des DAO et affiche le résultat.
 */
public class Main {

    private static final PlayerDao playerDao = new PlayerDao();

    public static void main(String[] args) {
        System.out.println("=== Football ===");

        try {
            System.out.println(playerDao.count() + " joueurs en base");

            section("Question 0 : ajouter Inès Petit à Pinehill Wanderers (club 6)");
            // id 0 : la joueuse n'est pas encore en base, c'est la base qui lui donnera son id
            Player newcomer = new Player(0, "Petit", "Inès", "forward", 22, 19, 6);
            System.out.println("insert : " + playerDao.insert(newcomer));
            System.out.println(playerDao.count() + " joueurs en base");
            // Vérification par un GET : la dernière joueuse de findAll, et l'id que la base lui a donné
            List<Player> players = playerDao.findAll();
            Player ines = players.get(players.size() - 1);
            System.out.println("Relue en base : " + ines.describe());
            int id = ines.getId();

            section("2. Quintero (id 35), sans club, signe à Pinehill Wanderers (club 6)");
            Player quintero = playerDao.findById(35);
            System.out.println("Avant : " + quintero.describe());
            quintero.setTeamId(6);
            System.out.println("update : " + playerDao.update(quintero));
            System.out.println("Après, relu en base : " + playerDao.findById(35).describe());

            section("3. Modifier un joueur qui n'existe pas");
            Player ghost = new Player(9999, "Ghost", "Casper", "forward", 30, 99, null);
            if (!playerDao.update(ghost)) {
                System.out.println("Aucun joueur ne porte l'id 9999, la base n'a pas été modifiée.");
            }

            section("4. Supprimer Inès Petit, puis le joueur 9999");
            System.out.println("delete " + id + " : " + playerDao.delete(id));
            printPlayer(playerDao.findById(id));
            if (!playerDao.delete(9999)) {
                System.out.println("Aucun joueur ne porte l'id 9999, rien n'a été supprimé.");
            }
            System.out.println(playerDao.count() + " joueurs en base");

            section("5. Ajouter un joueur au club 42");
            try {
                playerDao.insert(new Player(0, "Martin", "Léa", "defender", 24, 5, 42));
            } catch (SQLException e) {
                System.out.println("La base refuse : " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("La base n'a pas répondu : " + e.getMessage());
        }
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    // findById rend null quand le joueur n'existe pas : null.describe() planterait
    private static void printPlayer(Player player) {
        if (player == null) {
            System.out.println("Aucun joueur ne porte cet id.");
        } else {
            System.out.println(player.describe());
        }
    }
}
