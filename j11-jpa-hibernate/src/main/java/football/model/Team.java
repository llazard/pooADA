package football.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Un club : une ligne de la table team.
@Entity
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String city;
    private int foundedYear;

    // Pour Hibernate
    protected Team() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    // Le club, en une ligne lisible
    public String describe() {
        return "#" + id + " " + name + ", " + city + ", fondé en " + foundedYear;
    }
}
