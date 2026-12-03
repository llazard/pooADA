import data.PlayerDao;
import model.PlayerWithTeam;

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

            section("Question 0 : les joueurs avec leur club");
            List<PlayerWithTeam> withTeam = playerDao.findAllWithTeam();
            System.out.println(withTeam.size() + " joueurs avec un club");
            for (PlayerWithTeam player : withTeam) {
                System.out.println(player.describe());
            }

            section("1. L'effectif de Kestrel United, puis d'Ada FC");
            printPlayersWithTeam(playerDao.findByTeam("Kestrel United"));
            printPlayersWithTeam(playerDao.findByTeam("Ada FC"));
        } catch (SQLException e) {
            System.out.println("La base n'a pas répondu : " + e.getMessage());
        }
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    private static void printPlayersWithTeam(List<PlayerWithTeam> players) {
        System.out.println(players.size() + " joueurs");
        for (PlayerWithTeam player : players) {
            System.out.println(player.describe());
        }
    }
}
