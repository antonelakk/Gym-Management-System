package gymmanagement;

import java.time.LocalDate;
import java.time.LocalTime;

public class Membership {

    private final int membershipId;
    private MembershipType type;
    private int durationInMonths;
    private LocalDate startDate;
    private boolean active;

    public Membership(int membershipId, MembershipType type, int durationInMonths) {

        if (membershipId <= 0 || durationInMonths <= 0 || type == null) {
            throw new IllegalArgumentException("Invalid membership data!");
        }

        this.membershipId = membershipId;
        this.type = type;
        this.durationInMonths = durationInMonths;
        this.active = false;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public MembershipType getType() {
        return type;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    /** Çmimi total = çmimi mujor i llojit * numri i muajve. */
    public double getPrice() {
        return type.getMonthlyPrice() * durationInMonths;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return startDate == null ? null : startDate.plusMonths(durationInMonths);
    }

    /** Aktive vetëm nëse është aktivizuar dhe sot është brenda datave. */
    public boolean isActive(LocalDate today) {
        return today != null
                && active
                && startDate != null
                && !today.isBefore(startDate)
                && !today.isAfter(getEndDate());
    }

    public boolean isActive() {
        return isActive(LocalDate.now());
    }

    public void activate(LocalDate today) {
        if (today == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }

        startDate = today;
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    /** Rinovim: nëse është ende aktive zgjatet, përndryshe fillon nga sot. */
    public void renew(MembershipType newType, int months, LocalDate today) {
    	if (newType == null || months <= 0 || today == null) {
    	    throw new IllegalArgumentException("Invalid renewal data!");
    	}
        if (isActive(today)) {
            durationInMonths += months;
        } else {
            durationInMonths = months;
            startDate = today;
            active = true;
        }
        type = newType;
    }

    public boolean allowsAccessAt(LocalTime time) {
        return time != null && type.allowsAccessAt(time);
    }
    
    @Override
    public String toString() {
        return "Membership ID: " + membershipId +
               "\nType: " + type +
               "\nDuration: " + durationInMonths + " months" +
               "\nPrice: " + getPrice() + " EUR" +
               "\nActive: " + isActive();
    }
}

}
