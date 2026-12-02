
# Project card

## Team

Team name: FitTrack

| Name | GitHub username |
|------|-----------------|
| Antonela Kushta | antonelakk |
| Alisa Balla | To be added |
| Bjorni Lala | To be added |
| Galip Rrena | To be added |

Repository: https://github.com/antonelakk/Gym-Management-System

## The idea

What the program does, in two sentences:

Gym Management System is a Java console application that manages gym members, trainers, memberships, workout plans, and payments. It allows gym staff to register members, assign trainers, manage subscriptions, and monitor membership information.

Who uses it, and what they want to get done:

Gym staff use the program to manage daily gym activities, register new members, organize training plans, and keep track of memberships and payments.

## Classes

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| Person | An abstract class that stores the basic personal information shared by members and trainers. |
| Member | Stores member information and manages their membership and assigned workout plan. |
| Trainer | Stores trainer information and manages their assigned members. |
| Membership | Stores membership details, type, duration, and price. |
| WorkoutPlan | Stores workout plans and their exercises for gym members. |
| Payment | Records payments made by gym members. |
| Gym | Manages the members, trainers, and gym operations. |

## Relationships

- Hierarchy: abstract class Person with subclasses Member and Trainer. The method each subclass does differently: displayRole().
- Owns a list: Gym holds lists of Member and Trainer objects and is the only class that adds or removes them.
- Enum: MembershipType with the constants BASIC, STANDARD, and PREMIUM, each carrying a membership price.

## Menu

1. Register a new member.
2. Display all gym members.
3. Register a new trainer.
4. Assign a trainer to a member.
5. Create a workout plan.
6. Manage memberships.
7. Record a payment.
8. Display membership information.

## Sprint 2

The next version will support attendance tracking, membership renewal, user authentication, and detailed workout progress reports.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Antonela Kushta | Person, Member, and Trainer |
| Alisa Balla | Membership and Payment |
| Bjorni Lala | WorkoutPlan and exercise management |
| Galip Rrena | Gym and collection management |
