package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class Incident extends Ticket{

    private final int affectedUsers;

    public Incident(int id, Priority priority, Status status, LocalDateTime postedAt, Set<String> tags, Agent agent, int affectedUsers) {
        if (affectedUsers < 3 || affectedUsers > 5)
        {
            throw new IllegalArgumentException("affectedUsers must be between 3 and 5");
        }

        super(id, priority, status, postedAt, tags, agent);
        this.affectedUsers = affectedUsers;
    }

    @Override
    protected int effortAdjustment() {
        return affectedUsers;
    }
}
