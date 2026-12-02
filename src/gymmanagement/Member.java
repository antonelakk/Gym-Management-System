package gymmanagement;

public class Member extends Person {

    private final int memberId;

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
    public String getRoleDescription() {
        return "Gym Member";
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