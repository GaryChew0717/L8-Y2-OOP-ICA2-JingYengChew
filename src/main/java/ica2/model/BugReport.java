package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class BugReport extends Ticket{

    private final int severity;

    public BugReport(int id, Priority priority, Status status, LocalDateTime postedAt, Set<String> tags, Agent agent, int severity)
    {
        if (severity < 0 || severity > 2)
        {
            throw new IllegalArgumentException("severity must be between 0 and 2");
        }

        super(id, priority, status, postedAt, tags, agent);
        this.severity = severity;
    }

    @Override
    protected int effortAdjustment() {
        return severity;
    }
}
