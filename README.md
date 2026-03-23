# CampusCare – Campus Maintenance Complaint System

## Description
A console-based Java application to record and manage campus maintenance complaints.
Demonstrates OOP: encapsulation, inheritance, polymorphism, and abstract classes.

## Project Structure
```
CampusCare/
└── src/
    ├── person/
    │   ├── Person.java       ← Base class (private fields, validation)
    │   ├── Student.java      ← Extends Person
    │   └── Staff.java        ← Extends Person
    ├── ticket/
    │   ├── Ticket.java           ← Abstract base ticket
    │   ├── MaintenanceTicket.java ← Concrete ticket
    │   └── CleaningTicket.java    ← Concrete ticket
    └── Main.java             ← Menu-driven program
```

## How to Run in NetBeans
1. Open NetBeans → File → Open Project → select the `CampusCare` folder.
2. Set `Main.java` as the main class (Project Properties → Run → Main Class: `Main`).
3. Press **F6** or click Run.
4. Interact with the numbered menu in the Output console.

## Menu Options
```
1. Add Person (Student or Staff)
2. Create Ticket (Maintenance or Cleaning)
3. View All Tickets
4. Update Ticket Status  (New → Assigned → Resolved)
5. Exit
```

## Priority Score Rules
| Ticket Type        | Rule |
|--------------------|------|
| MaintenanceTicket  | Base 5 + 3 if location has "lab" + 2 if Chair/Board |
| CleaningTicket     | Base 4 + 4 if description has "trash pile" + 2 if Trash + 1 if "cafeteria" |

## Author
**[Your Name]** – Roll No: **[Your Roll No]**
Riphah International University – BSCS Spring 2026
