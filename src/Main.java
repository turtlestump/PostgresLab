import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Character menu
        System.out.println("Character Database");

        while (true) {

            System.out.print("\nEnter character name (or type 'exit' to quit): ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("exit")) {

                break;

            }

            System.out.print("Enter age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter species: ");
            String species = scanner.nextLine();

            System.out.print("Enter description: ");
            String description = scanner.nextLine();

            Character c = new Character(name, age, species, description);

            CharacterInsert.insertCharacter(c);

            System.out.println("Character saved!");

            System.out.print("\nAdd another character? (yes/no): ");
            String choice = scanner.nextLine();

            if (!choice.equalsIgnoreCase("yes")) {

                break;

            }
        }

        System.out.println("Program finished.");
        scanner.close();
    }

}