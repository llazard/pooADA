package football;

import football.data.PlayerRepository;
import football.model.Player;
import football.model.Team;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

/**
 * Point d'entrée du projet Football, en JPA.
 *
 * Une règle, la même qu'en J10 : aucune requête ici. Le main appelle le repository,
 * et affiche le résultat.
 */
@SpringBootApplication
public class FootballJpaApplication implements CommandLineRunner {

    private final PlayerRepository playerRepository;

    // Spring crée le repository, et le donne au constructeur
    public FootballJpaApplication(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(FootballJpaApplication.class, args);
    }

    // Appelée par Spring une fois l'application démarrée : c'est le main de J10
    @Override
    public void run(String... args) {
        System.out.println("=== Football ===");
        System.out.println(playerRepository.count() + " joueurs en base");

        // Le code de l'exercice 1 ne change pas, mais il est retiré d'ici : relancé, il
        // referait le transfert de Quintero, et la question 4 ne trouverait plus personne

        section("Question 0, sans jointure : findAll() ne lit que la table player");
        printPlayers(playerRepository.findAll());

        section("Question 0, avec jointure : chaque joueur avec le nom de son club");
        for (Player player : playerRepository.findAllWithTeamBy()) {
            Team team = player.getTeam(); // null : un joueur peut n'avoir aucun club
            String teamName = team == null ? "sans club" : team.getName();
            System.out.println(player.getFirstName() + " " + player.getLastName() + ", " + teamName);
        }

        section("1. L'effectif de Kestrel United, puis d'Ada FC");
        printPlayersWithTeam(playerRepository.findByTeamNameOrderByShirtNumber("Kestrel United"));
        printPlayersWithTeam(playerRepository.findByTeamNameOrderByShirtNumber("Ada FC"));

        section("2. Le nombre de joueurs de Kestrel United");
        System.out.println(playerRepository.countByTeamName("Kestrel United") + " joueurs");

        section("3. Les defender, puis les goalkeeper, de Kestrel United");
        printPlayersWithTeam(playerRepository.findByTeamNameAndPosition("Kestrel United", "defender"));
        printPlayersWithTeam(playerRepository.findByTeamNameAndPosition("Kestrel United", "goalkeeper"));

        section("4. Les joueurs sans club");
        printPlayersWithTeam(playerRepository.findByTeamIsNull());

        section("5. Les joueurs des clubs fondés avant 1920");
        printPlayersWithTeam(playerRepository.findByTeamFoundedYearLessThanOrderByTeamNameAscLastNameAsc(1920));

        section("Optionnel 1 : l'âge moyen des joueurs");
        System.out.println(playerRepository.findAverageAge() + " ans");

        section("Optionnel 2 : l'âge moyen des goalkeeper");
        System.out.println(playerRepository.findAverageAgeByPosition("goalkeeper") + " ans");

        section("Optionnel 3 : l'âge du joueur le plus âgé");
        System.out.println(playerRepository.findMaxAge() + " ans");

        section("Optionnel 4 : les postes, sans doublon");
        List<String> positions = playerRepository.findDistinctPositions();
        System.out.println(positions.size() + " postes : " + String.join(", ", positions));
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    private static void printPlayers(List<Player> players) {
        System.out.println(players.size() + " joueurs");
        for (Player player : players) {
            System.out.println(player.describe());
        }
    }

    // Le joueur, puis le nom de son club : à appeler sur des joueurs lus avec leur club
    private static void printPlayersWithTeam(List<Player> players) {
        System.out.println(players.size() + " joueurs");
        for (Player player : players) {
            Team team = player.getTeam();
            String teamName = team == null ? "sans club" : team.getName();
            System.out.println(player.describe() + ", " + teamName);
        }
    }
}
