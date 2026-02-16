import java.sql.Connection;
import java.sql.PreparedStatement;

public class CharacterInsert {

    public static void insertCharacter(Character character) {

        String sql = """
                INSERT INTO characters(name, age, species, description)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.connect();

            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, character.getName());
            stmt.setInt(2, character.getAge());
            stmt.setString(3, character.getSpecies());
            stmt.setString(4, character.getDescription());

            stmt.executeUpdate();
            System.out.println("Character added!");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}