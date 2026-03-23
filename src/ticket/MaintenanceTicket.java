package ticket;

import person.Person;

public class MaintenanceTicket extends Ticket {

    public enum ItemType { Chair, Desk, Window, Board }

    private ItemType itemType;

    public MaintenanceTicket(String title, String description,
                             String location, Person assignedTo, ItemType itemType) {
        super(title, description, location, assignedTo);
        this.itemType = itemType;
    }

    @Override
    public double priorityScore() {
        double score = 5.0;
        if (location.toLowerCase().contains("lab"))                        score += 3.0;
        if (itemType == ItemType.Chair || itemType == ItemType.Board)      score += 2.0;
        return score;
    }

    @Override
    public String summary() {
        return super.summary() + " | Item: " + itemType;
    }
}
