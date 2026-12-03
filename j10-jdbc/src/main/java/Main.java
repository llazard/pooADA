import data.PlayerDao;
import data.TeamDao;
import model.PlayerWithTeam;
import model.Team;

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
    private static final TeamDao teamDao = new TeamDao();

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

            section("Optionnel 1 : les clubs");
            printTeams(teamDao.findAll());

            section("Optionnel 2 : le nombre de joueurs de Kestrel United");
            System.out.println(playerDao.countByTeam("Kestrel United") + " joueurs");

            section("Optionnel 3 : tous les joueurs, avec ou sans club");
            List<PlayerWithTeam> all = playerDao.findAllWithOptionalTeam();
            System.out.println(all.size() + " joueurs");
            for (PlayerWithTeam player : all) {
                if (player.getTeamName() == null) {
                    System.out.println(player.describe());
                }
            }

            section("Optionnel 4 : les clubs sans joueur");
            printTeams(teamDao.findWithoutPlayers());

            section("Optionnel 5 : les clubs dont l'âge moyen est de 26,5 ans ou plus");
            printTeams(teamDao.findByAverageAgeAtLeast(26.5));
        } catch (SQLException e) {
            System.out.println("La base n'a pas répondu : " + e.getMessage());
        }
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    private static void printTeams(List<Team> teams) {
        System.out.println(teams.size() + " clubs");
        for (Team team : teams) {
            System.out.println(team.describe());
        }
    }

    private static void printPlayersWithTeam(List<PlayerWithTeam> players) {
        System.out.println(players.size() + " joueurs");
        for (PlayerWithTeam player : players) {
            System.out.println(player.describe());
        }
    }
}
