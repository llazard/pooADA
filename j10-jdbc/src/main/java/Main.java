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

            section("Optionnel 1 : tous les joueurs");
            for (Player player : playerDao.findAll()) {
                System.out.println(player.describe());
            }

            section("Optionnel 1 : le joueur 13, puis le joueur 99");
            printPlayer(playerDao.findById(13));
            printPlayer(playerDao.findById(99));

            section("Optionnel 1 : les goalkeeper, puis les coach");
            printPlayers(playerDao.findByPosition("goalkeeper"));
            printPlayers(playerDao.findByPosition("coach"));

            section("Optionnel 1 : le nom N'Diaye");
            printPlayers(playerDao.findByName("N'Diaye"));

            section("Optionnel 2 : plus de 30 ans");
            printPlayers(playerDao.findOlderThan(30));
            section("Optionnel 2 : le nom commence par M");
            printPlayers(playerDao.findByLastNameStartingWith("M"));
            section("Optionnel 2 : les midfielder de plus de 25 ans");
            printPlayers(playerDao.findByPositionOlderThan("midfielder", 25));
            section("Optionnel 2 : de 20 à 25 ans");
            printPlayers(playerDao.findByAgeBetween(20, 25));
            section("Optionnel 2 : les trois plus âgés, goalkeeper et defender");
            printPlayers(playerDao.findOldestByPositions("goalkeeper", "defender", 3));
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

    private static void printPlayers(List<Player> players) {
        System.out.println(players.size() + " joueurs");
        for (Player player : players) {
            System.out.println(player.describe());
        }
    }
}
