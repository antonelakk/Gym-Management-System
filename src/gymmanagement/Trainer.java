package gymmanagement;

import java.time.LocalTime;

public class Trainer extends Person {

    public static final double BASE_SALARY = 800.0;
    public static final double BONUS_PER_CLIENT = 30.0;
    public static final int MAX_CLIENTS = 10;

    private final int trainerId;
    private final String specialization;
    private int clientCount;

    public Trainer(int trainerId, String name, String email, String specialization) {
        super(name, email);

        if (trainerId <= 0) {
            throw new IllegalArgumentException("Trainer ID must be positive.");
        }

        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty.");
        }

        this.trainerId = trainerId;
        this.specialization = specialization.trim();
    }

    public int getTrainerId() {
        return trainerId;
    }

    @Override
    public String getId() {
        return String.valueOf(trainerId);
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getClientCount() {
        return clientCount;
    }

    public boolean isFull() {
        return clientCount >= MAX_CLIENTS;
    }

    /** Pranon një klient të ri; refuzon nëse trajneri është plot. */
    public void addClient() {
        if (isFull()) {
            throw new IllegalStateException(
                    "Trainer " + getName() + " has reached the limit of " + MAX_CLIENTS + " clients.");
        }
        clientCount++;
    }

    public void removeClient() {
        if (clientCount > 0) {
            clientCount--;
        }
    }

    @Override
    public String getRoleDescription() {
        return "Gym Trainer (" + specialization + ", " + clientCount + " clients)";
    }

    /** Paga = bazë + bonus për çdo klient. */
    @Override
    public double calculateMonthlyAmount() {
        return BASE_SALARY + clientCount * BONUS_PER_CLIENT;
    }

    /** Trajneri ka akses gjithmonë. */
    @Override
    public boolean canAccessGym(LocalTime time) {
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Trainer other = (Trainer) obj;
        return trainerId == other.trainerId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(trainerId);
    }
}
