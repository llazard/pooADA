package football;

import football.data.PlayerRepository;
import football.model.Player;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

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

        section("Optionnel 1 : tous les joueurs");
        for (Player player : playerRepository.findAll()) {
            System.out.println(player.describe());
        }

        section("Optionnel 1 : le joueur 13, puis le joueur 99");
        printPlayer(playerRepository.findById(13));
        printPlayer(playerRepository.findById(99));

        section("Optionnel 1 : les goalkeeper, puis les coach");
        printPlayers(playerRepository.findByPosition("goalkeeper"));
        printPlayers(playerRepository.findByPosition("coach"));

        section("Optionnel 1 : le nom N'Diaye");
        printPlayers(playerRepository.findByLastName("N'Diaye"));

        section("Optionnel 2 : plus de 30 ans");
        printPlayers(playerRepository.findByAgeGreaterThan(30));
        section("Optionnel 2 : le nom commence par M");
        printPlayers(playerRepository.findByLastNameStartingWith("M"));
        section("Optionnel 2 : les midfielder de plus de 25 ans");
        printPlayers(playerRepository.findByPositionAndAgeGreaterThan("midfielder", 25));
        section("Optionnel 2 : de 20 à 25 ans");
        printPlayers(playerRepository.findByAgeBetweenOrderByAgeAscLastNameAsc(20, 25));
        section("Optionnel 2 : les trois plus âgés, goalkeeper et defender");
        printPlayers(playerRepository.findTop3ByPositionInOrderByAgeDesc(
                List.of("goalkeeper", "defender")));
        section("Optionnel 2 : le concours, le nom le plus long");
        printPlayers(playerRepository.findDistinctTop3ByFirstNameStartingWithIgnoreCaseAndLastNameContainingIgnoreCaseAndPositionInAndAgeBetweenAndShirtNumberGreaterThanEqualAndShirtNumberLessThanAndTeamIdIsNotNullAndTeamIdNotInOrderByAgeDescShirtNumberAscLastNameAscFirstNameAsc(
                "e", "e", List.of("defender", "midfielder", "forward"), 18, 35, 1, 12, List.of(5)));
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    // findById rend un Optional : vide quand aucun joueur ne porte cet id
    private static void printPlayer(Optional<Player> player) {
        if (player.isPresent()) {
            System.out.println(player.get().describe());
        } else {
            System.out.println("Aucun joueur ne porte cet id.");
        }
    }

    private static void printPlayers(List<Player> players) {
        System.out.println(players.size() + " joueurs");
        for (Player player : players) {
            System.out.println(player.describe());
        }
    }
}
