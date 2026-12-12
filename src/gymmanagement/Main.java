package gymmanagement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

/**
 * Kush e shkroi çfarë:
 *  - Bjorni:   skeleti (main, printMenu, ask, readInt, readDouble), createPlan, displayAll
 *  - Antonela: registerMember, registerTrainer
 *  - Alisa:    buyMembership
 *  - Galip:    assignTrainer
 */
public class Main {

    private static final Scanner in = new Scanner(System.in);
// ===================== BJORNI: skeleti =====================

    public static void main(String[] args) {
        Gym gym = new Gym();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = in.nextLine().trim();

            try {
                switch (choice) {
                    case "1": registerMember(gym); break;
                    case "2": registerTrainer(gym); break;
                    case "3": buyMembership(gym); break;
                    case "4": assignTrainer(gym); break;
                    case "5": createPlan(gym); break;
                    case "6": displayAll(gym); break;
                    case "0": running = false; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n=== FitTrack Gym ===");
        System.out.println("1. Register a new member");
        System.out.println("2. Register a new trainer");
        System.out.println("3. Buy or renew a membership");
        System.out.println("4. Assign a trainer to a member");
        System.out.println("5. Create a workout plan");
        System.out.println("6. Display all people");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static String ask(String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }

    private static int readInt(String label) {
        String text = ask(label);
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
    }

    private static double readDouble(String label) {
        String text = ask(label);
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a number.");
        }
    }
 // ===================== ANTONELA =====================

    private static void registerMember(Gym gym) {
        int id = readInt("Member ID");
        String name = ask("Name");
        String email = ask("Email");
        gym.addMember(new Member(id, name, email));
        System.out.println("Member registered.");
    }

    private static void registerTrainer(Gym gym) {
        int id = readInt("Trainer ID");
        String name = ask("Name");
        String email = ask("Email");
        String specialization = ask("Specialization");
        gym.addTrainer(new Trainer(id, name, email, specialization));
        System.out.println("Trainer registered.");
    }
