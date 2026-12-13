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
// ===================== BJORNI:=====================

 public static void main(String[] args) {
        Gym gym = new Gym();

        loadSampleData(gym);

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
        double value = Double.parseDouble(text);

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException(label + " must be a finite number.");
        }

        return value;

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
    
    // ===================== ALISA =====================

    private static void buyMembership(Gym gym) {
        int memberId = readInt("Member ID");

        System.out.println("Types: BASIC (20/month), STANDARD (35/month), PREMIUM (50/month)");
        MembershipType type;
        try {
            type = MembershipType.valueOf(ask("Type").toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown membership type.");
        }

        int months = readInt("Months");
        System.out.println("Total price: " + type.getMonthlyPrice() * months + " EUR");
        double amount = readDouble("Amount paid");
        String method = ask("Payment method (e.g. Cash, Card)");

        Payment payment = gym.buyMembership(memberId, type, months, amount, method, LocalDate.now());
        System.out.println("Payment recorded:\n" + payment);
        System.out.println(gym.findMember(memberId).getMembership());
    }
// ===================== GALIP =====================

    private static void assignTrainer(Gym gym) {
        int memberId = readInt("Member ID");
        int trainerId = readInt("Trainer ID");
        gym.assignTrainer(memberId, trainerId);
        System.out.println("Trainer assigned.");
    }
 // ===================== BJORNI =====================

    private static void createPlan(Gym gym) {
        int memberId = readInt("Member ID");
        String name = ask("Plan name");
        String description = ask("Description");

        WorkoutPlan plan = new WorkoutPlan(gym.nextPlanId(), name, description);

        String exercise = ask("Exercise (empty to finish)");
        while (!exercise.isEmpty()) {
            try {
                plan.addExercise(exercise);
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
            exercise = ask("Next exercise (empty to finish)");
        }

        gym.createWorkoutPlan(memberId, plan);
        System.out.println("Plan created:\n" + plan);
    }

    private static void displayAll(Gym gym) {
        String text = ask("Time for the access check (HH:mm, empty = now)");
        LocalTime time;
        try {
            time = text.isEmpty() ? LocalTime.now() : LocalTime.parse(text);
        } catch (Exception e) {
            throw new IllegalArgumentException("Time must be in the format HH:mm.");
        }

        for (String line : gym.describeAll(time)) {
            System.out.println(line);
        }
        System.out.printf("Total revenue: %.2f EUR%n", gym.totalRevenue());
    }
    private static void loadSampleData(Gym gym) {

        gym.addMember(new Member(1, "Ada Lovelace", "ada@gmail.com"));
        gym.addMember(new Member(2, "Alan Turing", "alan@gmail.com"));
        gym.addMember(new Member(3, "Katherine Johnson", "katherine@gmail.com"));

        gym.addTrainer(new Trainer(1, "Grace Hopper", "grace@gmail.com", "Strength"));

    }
}
