package ticket;

import person.Person;

public class CleaningTicket extends Ticket {

    public enum CleanType { Trash, DirtyArea }

    private CleanType cleanType;

    public CleaningTicket(String title, String description,
                          String location, Person assignedTo, CleanType cleanType) {
        super(title, description, location, assignedTo);
        this.cleanType = cleanType;
    }

    @Override
    public double priorityScore() {
        double score = 4.0;
        if (description.toLowerCase().contains("trash pile")) score += 4.0;
        if (cleanType == CleanType.Trash)                     score += 2.0;
        if (location.toLowerCase().contains("cafeteria"))     score += 1.0;
        return score;
    }

    @Override
    public String summary() {
        return super.summary() + " | Clean Type: " + cleanType;
    }
}
