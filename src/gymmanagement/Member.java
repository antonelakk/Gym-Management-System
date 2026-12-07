package gymmanagement;

import java.time.LocalTime;

public class Member extends Person {

    private final int memberId;
    private Membership membership;  
    private WorkoutPlan plan;       
    private Trainer trainer;         

    public Member(int memberId, String name, String email) {
        super(name, email);

        if (memberId <= 0) {
            throw new IllegalArgumentException("Member ID must be positive.");
        }

        this.memberId = memberId;
    }

    public int getMemberId() {
        return memberId;
    }

    @Override
    public String getId() {
        return String.valueOf(memberId);
    }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    public WorkoutPlan getPlan() { return plan; }
    public void setPlan(WorkoutPlan plan) { this.plan = plan; }

    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }

    public boolean hasActiveMembership() {
        return membership != null && membership.isActive();
    }

    @Override
    public String getRoleDescription() {
        return "Gym Member";
    }

    /** Paguan çmimin e llojit të anëtarësisë; 0 nëse nuk ka anëtarësi aktive. */
    @Override
    public double calculateMonthlyAmount() {
        return hasActiveMembership() ? membership.getType().getMonthlyPrice() : 0.0;
    }

    /** Hyn vetëm me anëtarësi aktive dhe brenda orarit të llojit të saj. */
    @Override
    public boolean canAccessGym(LocalTime time) {
        return hasActiveMembership() && membership.allowsAccessAt(time);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Member other = (Member) obj;
        return memberId == other.memberId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(memberId);
    }
}
}
