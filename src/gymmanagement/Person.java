package gymmanagement;
import java.time.LocalTime;

public abstract class Person {

    private final String name;
    private final String email;

    public Person(String name, String email) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("A valid email is required.");
        }

        this.name = name.trim();
        this.email = email.trim();
    }
public String getName() { 
    return name; 
}
    public String getEmail() { 
        return email; 
    }
    public abstract String getId();

    public abstract String getRoleDescription();
    
    public abstract double calculateMonthlyAmount();
    
    public abstract boolean canAccessGym(LocalTime time);
}
