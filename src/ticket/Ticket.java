package ticket;

import person.Person;

public abstract class Ticket {
    private static int counter = 1;

    protected int ticketId;
    protected String title;
    protected String description;
    protected String location;
    protected String status;
    protected Person assignedTo;

    public Ticket(String title, String description, String location, Person assignedTo) {
        this.ticketId    = counter++;
        this.title       = title;
        this.description = description;
        this.location    = location;
        this.status      = "New";
        this.assignedTo  = assignedTo;
    }

    public abstract double priorityScore();

    public int    getTicketId() { return ticketId; }
    public String getStatus()   { return status; }

    public void updateStatus(String newStatus) {
        if (newStatus.equals("Assigned") || newStatus.equals("Resolved"))
            this.status = newStatus;
        else
            System.out.println("Invalid status.");
    }

    public String summary() {
        return String.format("Ticket #%d | %-20s | Type: %-18s | Status: %-10s | Priority: %.1f | Person: %s",
            ticketId, title, getClass().getSimpleName(), status,
            priorityScore(), assignedTo != null ? assignedTo.getName() : "None");
    }
}
