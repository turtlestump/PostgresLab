public class Character {

    private String name;
    private int age;
    private String species;
    private String description;

    public Character(String name, int age, String species, String description) {

        this.name = name;
        this.age = age;
        this.species = species;
        this.description = description;

    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getSpecies() { return species; }
    public String getDescription() { return description; }

}