package data;

import model.Team;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Le DAO des clubs : tout le SQL de la table team est ici.
public class TeamDao {

    // Exercice 2, partie optionnelle : les clubs
    public List<Team> findAll() throws SQLException {
        String sql = "SELECT id, name, city, founded_year FROM team ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<Team> teams = new ArrayList<>();
            while (resultSet.next()) {
                teams.add(readTeam(resultSet));
            }
            return teams;
        }
    }

    // Exercice 2, partie optionnelle : les clubs sans aucun joueur
    public List<Team> findWithoutPlayers() throws SQLException {
        String sql = "SELECT t.id, t.name, t.city, t.founded_year "
                   + "FROM team t LEFT JOIN player p ON p.team_id = t.id "
                   + "WHERE p.id IS NULL ORDER BY t.name";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<Team> teams = new ArrayList<>();
            while (resultSet.next()) {
                teams.add(readTeam(resultSet));
            }
            return teams;
        }
    }

    // Exercice 2, partie optionnelle : les clubs dont l'âge moyen atteint au moins un âge donné
    public List<Team> findByAverageAgeAtLeast(double age) throws SQLException {
        String sql = "SELECT t.id, t.name, t.city, t.founded_year "
                   + "FROM team t JOIN player p ON p.team_id = t.id "
                   + "GROUP BY t.id, t.name, t.city, t.founded_year "
                   + "HAVING avg(p.age) >= ? ORDER BY avg(p.age) DESC";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, age);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Team> teams = new ArrayList<>();
                while (resultSet.next()) {
                    teams.add(readTeam(resultSet));
                }
                return teams;
            }
        }
    }

    // Une ligne du ResultSet devient un Team
    private Team readTeam(ResultSet resultSet) throws SQLException {
        return new Team(
                resultSet.getInt("id"),
                resultSet.getString("name"),
                resultSet.getString("city"),
                resultSet.getInt("founded_year"));
    }
}
