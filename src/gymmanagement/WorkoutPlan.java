package gymmanagement;

public class WorkoutPlan {

    private final int planId;
    private final String planName;
    private final String description;

    public WorkoutPlan(int planId, String planName, String description) {

        if (planId <= 0) {
            throw new IllegalArgumentException("Plan ID must be positive.");
        }

        if (planName == null || planName.trim().isEmpty()) {
            throw new IllegalArgumentException("Plan name cannot be empty.");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }

        this.planId = planId;
        this.planName = planName;
        this.description = description;
    }

    public int getPlanId() {
        return planId;
    }

    public String getPlanName() {
        return planName;
    }

    public String getDescription() {
        return description;
    }
}