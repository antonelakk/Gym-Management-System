# FitTrack – Gym Management System

## Project Overview

FitTrack is a Java console application designed to help gym staff manage daily gym operations. The system provides functionality for registering members and trainers, managing memberships, assigning trainers, creating workout plans, and recording payments.

The application is developed using object-oriented programming principles, including inheritance, encapsulation, abstraction, and polymorphism.

## Team Members

| Name | GitHub Username |
|---|---|
| Antonela Kushta | [@antonelakk](https://github.com/antonelakk) |
| Alisa Balla | [@alisab223](https://github.com/alisab223) |
| Bjorni Lala | [@ing-bjorni](https://github.com/ing-bjorni) |
| Galip Rrena | [@galiprrena07-hub](https://github.com/galiprrena07-hub) |

**Repository:** [Gym-Management-System](https://github.com/antonelakk/Gym-Management-System)

## Features

- Register new gym members.
- Register new trainers.
- Buy or renew memberships.
- Assign trainers to members.
- Create workout plans and add or remove exercises.
- Display all people and their gym access information.
- Calculate monthly amounts and total gym revenue.
- Load sample data when the application starts.
- Validate user input and prevent invalid operations.

## Classes and Responsibilities

| Class | Responsibility |
|---|---|
| `Person` | Abstract parent class containing common personal information and defining shared behavior. |
| `Member` | Represents a gym member, including membership, trainer, and workout plan information. |
| `Trainer` | Represents a gym trainer, including specialization and client management. |
| `Membership` | Manages membership information, activation, deactivation, and renewal. |
| `MembershipType` | Defines BASIC, STANDARD, and PREMIUM membership types, including prices and access hours. |
| `Payment` | Stores payment information and payment status. |
| `WorkoutPlan` | Creates and manages workout plans and their exercises. |
| `Gym` | Manages people, payments, memberships, trainer assignments, and workout plans. |
| `Main` | Provides the console menu, reads user input, and calls Gym operations. |

## Object-Oriented Programming Concepts

- **Encapsulation:** Class attributes are private, and access is controlled through methods.
- **Inheritance:** `Member` and `Trainer` extend the abstract `Person` class.
- **Abstraction:** `Person` defines common abstract methods for its subclasses.
- **Polymorphism:** The `Gym` class iterates through a `List<Person>` and calls overridden methods such as `getRoleDescription()`, `calculateMonthlyAmount()`, and `canAccessGym()`.
- **Collections:** `Gym` manages people and payments using private lists. `WorkoutPlan` manages its exercises using a list.
- **Enum:** `MembershipType` defines three membership types, each with a monthly price and gym access hours.
- **Equality:** `Member` and `Trainer` use their unique IDs in `equals()` and `hashCode()`.

## Menu Options

When the application starts, the following menu is displayed:

1. Register a new member.
2. Register a new trainer.
3. Buy or renew a membership.
4. Assign a trainer to a member.
5. Create a workout plan.
6. Display all people.
0. Exit.

The menu continues running until the user selects the exit option.

## How to Run the Project

### Requirements

- Java Development Kit (JDK).
- Eclipse IDE or another Java IDE.
- Git (optional, for cloning the repository).

### Running in Eclipse

1. Clone or download the project repository.
2. Open Eclipse IDE.
3. Import the project into the Eclipse workspace.
4. Locate the `gymmanagement` package inside `src`.
5. Open `Main.java`.
6. Right-click inside the editor.
7. Select **Run As → Java Application**.
8. Use the console to interact with the application.

## Class Diagram

```mermaid
classDiagram
    class Person {
        <<abstract>>
        -String name
        -String email
        +getId() String
        +getRoleDescription() String
        +calculateMonthlyAmount() double
        +canAccessGym(LocalTime) boolean
    }

    class Member {
        -int memberId
        -Membership membership
        -WorkoutPlan plan
        -Trainer trainer
        +hasActiveMembership() boolean
        +equals(Object) boolean
        +hashCode() int
    }

    class Trainer {
        -int trainerId
        -String specialization
        -int clientCount
        +addClient() void
        +removeClient() void
        +isFull() boolean
        +equals(Object) boolean
        +hashCode() int
    }

    class Membership {
        -int membershipId
        -MembershipType type
        -int durationInMonths
        -LocalDate startDate
        -boolean active
        +activate(LocalDate) void
        +deactivate() void
        +renew(MembershipType, int, LocalDate) void
        +isActive() boolean
        +getPrice() double
        +allowsAccessAt(LocalTime) boolean
    }

    class MembershipType {
        <<enumeration>>
        BASIC
        STANDARD
        PREMIUM
        -double monthlyPrice
        -int openHour
        -int closeHour
        +getMonthlyPrice() double
        +allowsAccessAt(LocalTime) boolean
    }

    class Payment {
        -int paymentId
        -int memberId
        -double amount
        -LocalDate paymentDate
        -String paymentMethod
        -boolean paid
        +markAsPaid() void
        +isPaid() boolean
        +getAmount() double
    }

    class WorkoutPlan {
        -int planId
        -String name
        -String description
        -List~String~ exercises
        +addExercise(String) void
        +removeExercise(String) boolean
        +getExercises() List
    }

   
