package data;

import model.Player;
import model.PlayerWithTeam;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

// Le DAO des joueurs : tout le SQL de la table player est ici, et uniquement ici.
public class PlayerDao {

    private static final String COLUMNS =
            "id, last_name, first_name, position, age, shirt_number, team_id";

    // Exercice 0, ensemble : compter les joueurs
    public int count() throws SQLException {
        String sql = "SELECT count(*) AS nbr_player FROM player";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            resultSet.next();
            return resultSet.getInt("nbr_player");
        }
    }

    // Exercice 0, partie optionnelle 1 : tous les joueurs
    public List<Player> findAll() throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<Player> players = new ArrayList<>();
            while (resultSet.next()) {
                players.add(readPlayer(resultSet));
            }
            return players;
        }
    }

    // Exercice 0, partie optionnelle 1 : un joueur par son id, ou null
    public Player findById(int id) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE id = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return readPlayer(resultSet);
                }
                return null;
            }
        }
    }

    // Exercice 0, partie optionnelle 1 : les joueurs d'un poste
    public List<Player> findByPosition(String position) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE position = ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, position);
            return readPlayers(statement);
        }
    }

    // Exercice 2, question 0 : les joueurs avec le nom de leur club, la jointure
    public List<PlayerWithTeam> findAllWithTeam() throws SQLException {
        String sql = "SELECT p.id, p.last_name, p.first_name, p.position, t.name AS team_name "
                   + "FROM player p JOIN team t ON p.team_id = t.id "
                   + "ORDER BY t.name, p.last_name";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<PlayerWithTeam> players = new ArrayList<>();
            while (resultSet.next()) {
                players.add(readPlayerWithTeam(resultSet));
            }
            return players;
        }
    }

    // Exercice 2 : l'effectif d'un club, par son nom
    public List<PlayerWithTeam> findByTeam(String teamName) throws SQLException {
        String sql = "SELECT p.id, p.last_name, p.first_name, p.position, t.name AS team_name "
                   + "FROM player p JOIN team t ON p.team_id = t.id "
                   + "WHERE t.name = ? "
                   + "ORDER BY p.shirt_number";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, teamName);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<PlayerWithTeam> players = new ArrayList<>();
                while (resultSet.next()) {
                    players.add(readPlayerWithTeam(resultSet));
                }
                return players;
            }
        }
    }

    // Exercice 2, partie optionnelle : le nombre de joueurs d'un club
    public int countByTeam(String teamName) throws SQLException {
        String sql = "SELECT count(*) AS nbr_player "
                   + "FROM player p JOIN team t ON p.team_id = t.id WHERE t.name = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, teamName);
            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                return resultSet.getInt("nbr_player");
            }
        }
    }

    // Exercice 2, partie optionnelle : tous les joueurs, avec ou sans club (LEFT JOIN)
    public List<PlayerWithTeam> findAllWithOptionalTeam() throws SQLException {
        String sql = "SELECT p.id, p.last_name, p.first_name, p.position, t.name AS team_name "
                   + "FROM player p LEFT JOIN team t ON p.team_id = t.id "
                   + "ORDER BY t.name, p.last_name";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<PlayerWithTeam> players = new ArrayList<>();
            while (resultSet.next()) {
                players.add(readPlayerWithTeam(resultSet));
            }
            return players;
        }
    }

    // Exercice 0, partie optionnelle 1 : les joueurs d'un nom
    public List<Player> findByName(String lastName) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE last_name = ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, lastName);
            return readPlayers(statement);
        }
    }

    // Exercice 0, partie optionnelle 2 : les joueurs de plus de 30 ans
    public List<Player> findOlderThan(int age) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE age > ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, age);
            return readPlayers(statement);
        }
    }

    // Partie optionnelle 2 : les joueurs dont le nom commence par une lettre
    public List<Player> findByLastNameStartingWith(String letter) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE last_name LIKE ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, letter + "%");
            return readPlayers(statement);
        }
    }

    // Partie optionnelle 2 : les joueurs d'un poste, plus âgés qu'un âge donné
    public List<Player> findByPositionOlderThan(String position, int age) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE position = ? AND age > ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, position);
            statement.setInt(2, age);
            return readPlayers(statement);
        }
    }

    // Partie optionnelle 2 : les joueurs d'une tranche d'âge, du plus jeune au plus âgé, puis par nom
    public List<Player> findByAgeBetween(int min, int max) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE age BETWEEN ? AND ? "
                   + "ORDER BY age, last_name";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, min);
            statement.setInt(2, max);
            return readPlayers(statement);
        }
    }

    // Partie optionnelle 2 : les plus âgés parmi deux postes
    public List<Player> findOldestByPositions(String first, String second, int limit)
            throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM player WHERE position IN (?, ?) "
                   + "ORDER BY age DESC LIMIT ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, first);
            statement.setString(2, second);
            statement.setInt(3, limit);
            return readPlayers(statement);
        }
    }

    // Exercice 1, question 0 : ajouter un joueur. L'id, c'est la base qui le donne
    public boolean insert(Player player) throws SQLException {
        String sql = "INSERT INTO player "
                   + "(last_name, first_name, position, age, shirt_number, team_id) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, player.getLastName());
            statement.setString(2, player.getFirstName());
            statement.setString(3, player.getPosition());
            statement.setInt(4, player.getAge());
            statement.setInt(5, player.getShirtNumber());
            statement.setObject(6, player.getTeamId(), Types.INTEGER); // accepte null

            return statement.executeUpdate() == 1; // le nombre de lignes ajoutées
        }
    }

    // Exercice 1 : modifier un joueur : false si aucun joueur ne porte cet id
    public boolean update(Player player) throws SQLException {
        String sql = "UPDATE player SET last_name = ?, first_name = ?, position = ?, "
                   + "age = ?, shirt_number = ?, team_id = ? WHERE id = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, player.getLastName());
            statement.setString(2, player.getFirstName());
            statement.setString(3, player.getPosition());
            statement.setInt(4, player.getAge());
            statement.setInt(5, player.getShirtNumber());
            statement.setObject(6, player.getTeamId(), Types.INTEGER);
            statement.setInt(7, player.getId());

            return statement.executeUpdate() == 1; // le nombre de lignes modifiées
        }
    }

    // Exercice 1 : supprimer un joueur : false si aucun joueur ne porte cet id
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM player WHERE id = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() == 1;
        }
    }

    // Exécute une requête déjà préparée, et range chaque ligne dans un Player
    private List<Player> readPlayers(PreparedStatement statement) throws SQLException {
        try (ResultSet resultSet = statement.executeQuery()) {
            List<Player> players = new ArrayList<>();
            while (resultSet.next()) {
                players.add(readPlayer(resultSet));
            }
            return players;
        }
    }

    // Fourni dans le projet de départ : une ligne du ResultSet devient un Player
    private Player readPlayer(ResultSet resultSet) throws SQLException {
        return new Player(
                resultSet.getInt("id"),
                resultSet.getString("last_name"),
                resultSet.getString("first_name"),
                resultSet.getString("position"),
                resultSet.getInt("age"),
                resultSet.getInt("shirt_number"),
                resultSet.getObject("team_id", Integer.class)); // null si pas de club
    }

    // Une ligne de la jointure devient un PlayerWithTeam
    private PlayerWithTeam readPlayerWithTeam(ResultSet resultSet) throws SQLException {
        return new PlayerWithTeam(
                resultSet.getInt("id"),
                resultSet.getString("last_name"),
                resultSet.getString("first_name"),
                resultSet.getString("position"),
                resultSet.getString("team_name"));
    }
}
