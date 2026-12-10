package football.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

// Un joueur : une ligne de la table player. Aucun SQL ici.
@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // l'id, c'est la base qui le donne
    private Integer id;
    private String lastName;
    private String firstName;
    private String position;
    private int age;
    private int shirtNumber;
    // L'id du club, comme avant : c'est lui qu'on écrit
    @Column(name = "team_id")
    private Integer teamId; // Integer, pas int : un joueur peut n'avoir aucun club (null)

    // Le club, sur la même colonne team_id : en lecture seule, lu seulement si on le demande
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", insertable = false, updatable = false)
    private Team team;

    // Pour Hibernate : il crée l'objet vide, puis le remplit avec la ligne lue
    protected Player() {
    }

    // Pour vous : un nouveau joueur, sans id, que la base lui donnera
    public Player(String lastName, String firstName, String position,
                  int age, int shirtNumber, Integer teamId) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.age = age;
        this.shirtNumber = shirtNumber;
        this.teamId = teamId;
    }

    public Integer getId() {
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

    public int getAge() {
        return age;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }

    public Integer getTeamId() {
        return teamId;
    }

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }

    public Team getTeam() {
        return team;
    }

    // Le joueur, en une ligne lisible
    public String describe() {
        String team = teamId == null ? "sans club" : "club " + teamId;
        return "#" + id + " " + firstName + " " + lastName + ", " + position + ", "
                + age + " ans, maillot " + shirtNumber + ", " + team;
    }
}
