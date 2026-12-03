package model;

// Un joueur et le nom de son club : une ligne de la jointure entre player et team.
public class PlayerWithTeam {
    private final int id;
    private final String lastName;
    private final String firstName;
    private final String position;
    private final String teamName;

    public PlayerWithTeam(int id, String lastName, String firstName, String position,
                          String teamName) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.teamName = teamName;
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPosition() {
        return position;
    }

    public String getTeamName() {
        return teamName;
    }

    // Le joueur et son club, en une ligne lisible
    public String describe() {
        // Partie optionnelle : avec un LEFT JOIN, teamName vaut null pour un joueur sans club
        String team = teamName == null ? "sans club" : teamName;
        return "#" + id + " " + firstName + " " + lastName + ", " + position + ", " + team;
    }
}
