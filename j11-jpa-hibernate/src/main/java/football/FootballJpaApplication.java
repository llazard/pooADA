package football;

import football.data.PlayerRepository;
import football.model.Player;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.dao.DataIntegrityViolationException;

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

        section("Question 0 : ajouter Inès Petit à Pinehill Wanderers (club 6)");
        // Pas d'id : la joueuse n'est pas encore en base, c'est la base qui le lui donnera
        Player newcomer = new Player("Petit", "Inès", "forward", 22, 19, 6);
        Player saved = playerRepository.save(newcomer);
        System.out.println("save : " + saved.describe());
        System.out.println(playerRepository.count() + " joueurs en base");
        int id = saved.getId();

        section("1. Quintero (id 35), sans club, signe à Pinehill Wanderers (club 6)");
        Player quintero = playerRepository.findById(35).get();
        System.out.println("Avant : " + quintero.describe());
        quintero.setTeamId(6);
        playerRepository.save(quintero);
        System.out.println("Après, relu en base : " + playerRepository.findById(35).get().describe());

        section("2. Modifier un joueur qui n'existe pas");
        Optional<Player> ghost = playerRepository.findById(9999);
        if (ghost.isEmpty()) {
            System.out.println("Aucun joueur ne porte l'id 9999, la base n'a pas été modifiée.");
        }

        section("3. Supprimer Inès Petit, puis le joueur 9999");
        playerRepository.deleteById(id);
        printPlayer(playerRepository.findById(id));
        if (!playerRepository.existsById(9999)) {
            System.out.println("Aucun joueur ne porte l'id 9999, rien n'a été supprimé.");
        }
        playerRepository.deleteById(9999); // ni erreur, ni message : rien ne se passe
        System.out.println(playerRepository.count() + " joueurs en base");

        section("4. Ajouter un joueur au club 42");
        try {
            playerRepository.save(new Player("Martin", "Léa", "defender", 24, 5, 42));
        } catch (DataIntegrityViolationException e) {
            System.out.println("La base refuse : " + e.getMostSpecificCause().getMessage());
        }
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
}
