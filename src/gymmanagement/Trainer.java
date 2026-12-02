package gymmanagement;

public class Trainer extends Person {

    private final int trainerId;
    private final String specialization;

    public Trainer(int trainerId, String name, String email, String specialization) {
        super(name, email);

        if (trainerId <= 0) {
            throw new IllegalArgumentException("Trainer ID must be positive.");
        }

        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty.");
        }

        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String getRoleDescription() {
        return "Gym Trainer";
    }
}