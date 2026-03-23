import person.Person;
import person.Student;
import person.Staff;
import ticket.Ticket;
import ticket.MaintenanceTicket;
import ticket.CleaningTicket;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<Person> persons = new ArrayList<>();
    static List<Ticket> tickets = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to CampusCare ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Person");
            System.out.println("2. Create Ticket");
            System.out.println("3. View All Tickets");
            System.out.println("4. Update Ticket Status");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addPerson();     break;
                case "2": createTicket();  break;
                case "3": viewTickets();   break;
                case "4": updateStatus();  break;
                case "5": running = false; break;
                default: System.out.println("Please enter 1-5 only.");
            }
        }
        System.out.println("Goodbye!");
    }

    static void addPerson() {
        System.out.print("1=Student, 2=Staff: ");
        String type = sc.nextLine();
        int id = persons.size() + 1;
        System.out.print("Name: ");    String name  = sc.nextLine();
        System.out.print("Email: ");   String email = sc.nextLine();
        try {
            if (type.equals("1")) {
                System.out.print("Program (e.g. BSCS): "); String prog = sc.nextLine();
                System.out.print("Semester (1-8): ");       int sem = Integer.parseInt(sc.nextLine());
                persons.add(new Student(id, name, email, prog, sem));
            } else {
                System.out.print("Department: "); String dept = sc.nextLine();
                persons.add(new Staff(id, name, email, dept));
            }
            System.out.println("Person added! ID = " + id);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void createTicket() {
        if (persons.isEmpty()) { System.out.println("Please add a person first!"); return; }
        System.out.print("1=Maintenance, 2=Cleaning: "); String type = sc.nextLine();
        System.out.print("Title: ");       String title = sc.nextLine();
        System.out.print("Description: "); String desc  = sc.nextLine();
        System.out.print("Location: ");    String loc   = sc.nextLine();
        System.out.println("--- Available Persons ---");
        for (Person p : persons) System.out.println(p);
        System.out.print("Assign to Person ID: "); int pid = Integer.parseInt(sc.nextLine());
        Person p = findPerson(pid);
        if (p == null) { System.out.println("Person not found."); return; }

        if (type.equals("1")) {
            System.out.print("Item type (1=Chair, 2=Desk, 3=Window, 4=Board): ");
            int it = Integer.parseInt(sc.nextLine()) - 1;
            tickets.add(new MaintenanceTicket(title, desc, loc, p, MaintenanceTicket.ItemType.values()[it]));
        } else {
            System.out.print("Clean type (1=Trash, 2=DirtyArea): ");
            int ct = Integer.parseInt(sc.nextLine()) - 1;
            tickets.add(new CleaningTicket(title, desc, loc, p, CleaningTicket.CleanType.values()[ct]));
        }
        System.out.println("Ticket created successfully!");
    }

    static void viewTickets() {
        if (tickets.isEmpty()) { System.out.println("No tickets found."); return; }
        System.out.println("--- All Tickets ---");
        for (Ticket t : tickets) System.out.println(t.summary());
    }

    static void updateStatus() {
        if (tickets.isEmpty()) { System.out.println("No tickets found."); return; }
        viewTickets();
        System.out.print("Enter Ticket ID to update: "); int id = Integer.parseInt(sc.nextLine());
        Ticket t = findTicket(id);
        if (t == null) { System.out.println("Ticket not found."); return; }
        System.out.println("Current status: " + t.getStatus());
        System.out.print("New status (1=Assigned, 2=Resolved): "); String c = sc.nextLine();
        t.updateStatus(c.equals("1") ? "Assigned" : "Resolved");
        System.out.println("Status updated to: " + t.getStatus());
    }

    static Person findPerson(int id) {
        for (Person p : persons) if (p.getId() == id) return p;
        return null;
    }

    static Ticket findTicket(int id) {
        for (Ticket t : tickets) if (t.getTicketId() == id) return t;
        return null;
    }
}
