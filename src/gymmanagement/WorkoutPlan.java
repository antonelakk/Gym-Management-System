package gymmanagement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WorkoutPlan {

    private final int planId;
    private final String planName;
    private final String description;
    private final List<String> exercises = new ArrayList<>();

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
        this.planName = planName.trim();
        this.description = description.trim();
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

    /** Kthen një pamje vetëm për lexim, që lista e brendshme të mos ndryshohet nga jashtë. */
    public List<String> getExercises() {
        return Collections.unmodifiableList(exercises);
    }

    public int getExerciseCount() {
        return exercises.size();
    }

    /** Shton një ushtrim; refuzon të zbrazët ose dublikat. */
    public void addExercise(String exercise) {
        if (exercise == null || exercise.trim().isEmpty()) {
            throw new IllegalArgumentException("Exercise cannot be empty.");
        }

        String clean = exercise.trim();

        for (String existing : exercises) {
            if (existing.equalsIgnoreCase(clean)) {
                throw new IllegalArgumentException("Exercise already in the plan: " + clean);
            }
        }

        exercises.add(clean);
    }

    /** Heq një ushtrim; kthen true nëse u gjet dhe u hoq. */
    public boolean removeExercise(String exercise) {
        if (exercise == null) {
            return false;
        }
        String clean = exercise.trim();
        return exercises.removeIf(e -> e.equalsIgnoreCase(clean));
    }

    @Override
    public String toString() {
        return "Plan " + planId + ": " + planName + " - " + description
                + "\nExercises: " + exercises;
    }
}
