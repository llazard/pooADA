package model;

// Un club : une ligne de la table team.
public class Team {
    private final int id;
    private final String name;
    private final String city;
    private final int foundedYear;

    public Team(int id, String name, String city, int foundedYear) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.foundedYear = foundedYear;
    }

    public int getId() {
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
