package gymmanagement;

public class Membership {

    private int membershipId;
    private String membershipType;
    private int durationInMonths;
    private double price;
    private boolean active;

    public Membership(int membershipId, String membershipType,
                      int durationInMonths, double price) {

        if (membershipId <= 0 || durationInMonths <= 0 || price < 0) {
            throw new IllegalArgumentException("Invalid membership data!");
        }

        this.membershipId = membershipId;
        this.membershipType = membershipType;
        this.durationInMonths = durationInMonths;
        this.price = price;
        this.active = false;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    public double getPrice() {
        return price;
    }

    public boolean isActive() {
        return active;
    }

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    @Override
    public String toString() {
        return "Membership ID: " + membershipId +
               "\nType: " + membershipType +
               "\nDuration: " + durationInMonths + " months" +
               "\nPrice: " + price + " EUR" +
               "\nActive: " + active;
    }
}