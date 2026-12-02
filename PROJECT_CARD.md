
# Project card

## Team

Team name: FitTrack

| Name | GitHub username |
|---|---|
| Antonela Kushta | antonelakk |
| Alisa Balla | alisab223 |
| Bjorni Lala | ing-bjorni |
| Galip Rrena | galiprrena07-hub |

Repository: https://github.com/antonelakk/Gym-Management-System

## The idea

Gym Management System is a Java console application that helps gym staff manage members, trainers, memberships, workout plans, and payments. It allows staff to register members and trainers, assign trainers, manage subscriptions, create workout plans, and record payments.

**Who uses it, and what they want to get done:**

Gym staff use the program to organize daily gym activities, manage member information, assign trainers, and keep track of memberships and payments.

## Classes

| Class | What it is responsible for |
|---|---|
| Person | An abstract class that stores common personal information and defines the getRoleDescription() method. |
| Member | Represents a gym member, stores membership and workout plan information, and identifies members by a unique member ID. |
| Trainer | Represents a gym trainer and stores information about assigned members and training responsibilities. |
| Membership | Stores membership details, including type, duration, and price. |
| WorkoutPlan | Stores a workout plan and its exercises for a gym member. |
| Payment | Records payment information, including amount, date, and payment status. |
| Gym | Manages the collection of people, memberships, workout plans, and gym operations. |

## Relationships

- **Hierarchy:** Abstract class Person with subclasses Member and Trainer. Both override getRoleDescription(), returning a different description of their roles.
- **Owns a list:** Gym holds a private List<Person> and is the only class responsible for adding and removing people. It never exposes its internal list directly.
- **Polymorphism:** Gym can iterate through its List<Person> and call getRoleDescription() on each object without using instanceof.
- **Enum:** MembershipType with the constants BASIC, STANDARD, and PREMIUM, each carrying a membership price.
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

The next version will support attendance tracking, membership renewal, user authentication, file storage, and detailed workout progress reports.

## Who builds what first

| Member | The part they build first |
|---|---|
| Antonela Kushta | Person, Member, and Trainer |
| Alisa Balla | Membership and Payment |
| Bjorni Lala | WorkoutPlan and exercise management |
| Galip Rrena | Gym and collection management |

