import java.util.Random;
import java.util.Scanner;

public class GameEngine {
    private static GameEngine instance;

    private GameEngine() {}

    public static GameEngine getInstance() {
        if (instance == null) {
            instance = new GameEngine();
        }
        return instance;
    }

    public void startBattle(Hero h1, Hero h2) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("\n--- Battle Start! ---");

        while (h1.isAlive() && h2.isAlive()) {
            System.out.println("\nChoose action for " + h1.getName() + ":");
            System.out.println("1. Melee Attack");
            System.out.println("2. Ranged Attack");
            System.out.println("3. Magic Attack");
            System.out.print("> ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> h1.setAttackStrategy(new MeleeAttack());
                case 2 -> h1.setAttackStrategy(new RangedAttack());
                case 3 -> h1.setAttackStrategy(new MagicAttack());
                default -> System.out.println("Invalid choice!");
            }

            h1.attack(h2);
            if (!h2.isAlive()) break;

            // Enemy attacks randomly
            int randomChoice = random.nextInt(3) + 1;
            switch (randomChoice) {
                case 1 -> h2.setAttackStrategy(new MeleeAttack());
                case 2 -> h2.setAttackStrategy(new RangedAttack());
                case 3 -> h2.setAttackStrategy(new MagicAttack());
            }
            h2.attack(h1);
        }

        if (h1.isAlive())
            System.out.println("\n" + h1.getName() + " wins!");
        else
            System.out.println("\n" + h2.getName() + " wins!");
    }
}
