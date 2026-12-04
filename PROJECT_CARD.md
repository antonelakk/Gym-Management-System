

# Project Card

## Team

Team name: FitTrack

| Name | GitHub username |
|---|---|
| Antonela Kushta | antonelakk |
| Alisa Balla | alisab223 |
| Bjorni Lala | ing-bjorni |
| Galip Rrena | galiprrena07-hub |

Repository: https://github.com/antonelakk/Gym-Management-System

## The Idea

Gym Management System is a Java console application designed to help gym staff manage members, trainers, memberships, workout plans, and payments. It provides basic operations for registering members and trainers, assigning trainers, managing memberships, creating workout plans, and recording payments.

**Who uses it, and what they want to get done:**

Gym staff use the program to organize daily gym activities, maintain member and trainer information, manage subscriptions, assign trainers, and keep track of payments and workout plans.

## Classes

| Class | What it is responsible for |
|---|---|
| Person | An abstract class that stores common personal information and defines the getRoleDescription() method. |
| Member | Represents a gym member, stores their unique member ID, and provides member-specific information. |
| Trainer | Represents a gym trainer and stores their trainer ID and specialization. |
| Membership | Manages membership information, including membership type, duration, price, and status. |
| WorkoutPlan | Stores and manages a workout plan, including its name, description, and exercises. |
| Payment | Records payment information, including amount, date, and payment status. |
| Gym | Manages the collection of people and coordinates the main gym operations. |

## Relationships

- **Hierarchy:** Abstract class Person with subclasses Member and Trainer. Both subclasses override getRoleDescription(), providing a different description of their respective roles.
- **Owns a list:** Gym holds a private List<Person> and is responsible for adding and removing people. It does not expose its internal list directly.
- **Polymorphism:** Gym iterates through its List<Person> and calls getRoleDescription() on each object, without using instanceof.
- **Enum:** MembershipType contains the constants BASIC, STANDARD, and PREMIUM, each carrying a membership price.
- **Equality:** Member overrides equals() and hashCode() using its unique member ID to identify members.

## Menu

1. Register a new member.
2. Display all gym members.
3. Register a new trainer.
4. Assign a trainer to a member.
5. Create a workout plan.
6. Manage memberships.
7. Record a payment.
8. Display membership information.
9. Display all people and their roles.
10. Exit.

## Sprint 2

The next version will include attendance tracking, membership renewals, user authentication, data persistence through file storage, and detailed workout progress reports.

## Who Builds What First

| Member | The part they build first |
|---|---|
| Antonela Kushta | Person, Member, and Trainer |
| Alisa Balla | Membership and Payment |
| Bjorni Lala | WorkoutPlan and exercise management |
| Galip Rrena | Gym and collection management |


## Class Diagram

```mermaid
classDiagram
    class Person {
        <<abstract>>
        -String name
        -String email
        +getRoleDescription() String
        +calculateMonthlyAmount() double
        +canAccessGym(LocalTime) boolean
    }
    class Member {
        -String memberId
        -Membership membership
        -WorkoutPlan plan
        -Trainer trainer
    }
    class Trainer {
        -String trainerId
        -String specialization
        -int clientCount
    }
    class Membership {
        -MembershipType type
        -LocalDate start
        -LocalDate end
        +isActive() boolean
    }
    class MembershipType {
        <<enumeration>>
        BASIC
        STANDARD
        PREMIUM
    }
    class WorkoutPlan {
        -String name
        -String description
        -List~String~ exercises
    }
    class Payment {
        -String memberId
        -double amount
        -LocalDate date
    }
    class Gym {
        -List~Person~ people
        -List~Payment~ payments
    }
    Person <|-- Member
    Person <|-- Trainer
    Member *-- "0..1" Membership
    Member *-- "0..1" WorkoutPlan
    Member --> "0..1" Trainer
    Membership --> MembershipType
    Gym o-- Person
    Gym *-- Payment
```

