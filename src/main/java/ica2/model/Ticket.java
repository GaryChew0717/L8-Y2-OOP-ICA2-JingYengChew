package ica2.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public sealed abstract class Ticket {
    private final int ticket_id;
    private Priority priority;
    private Status status;
    private LocalDateTime postedAt;
    private Set<String> tags;
    private Agent agent;

    public Ticket(int ticket_id, Priority priority, Status status, LocalDateTime postedAt, Set<String> tags, Agent agent)
    {
        if(ticket_id <=0)
        {
            throw new IllegalArgumentException("ticket_id must be positive, but it was: " + ticket_id);
        }
        if (priority == null)
        {
            throw new IllegalArgumentException("priority must not be null, but it was: " + priority);
        }
        if (status == null)
        {
            throw new IllegalArgumentException("status must not be null, but it was: " + status);
        }
        if (postedAt == null)
        {
            throw new IllegalArgumentException("postedAt must not be null, but it was: " + postedAt);
        }
        for (String tag : tags)
        {
            if (tag == null || tag.isBlank()) {
                throw new IllegalArgumentException("tags must not contain a null or blank tag, but it was: " + tags);
            }
        }

        this.ticket_id = ticket_id;
        this.priority = priority;
        this.status = status;
        this.postedAt = postedAt;
        this.tags = new HashSet<>(tags);
        this.agent = agent;
    }

    public Set<String> getTags()
    {
        //reason return HashSet instead of tags
        //By returning a new hashset can avoid that the original set tags getting removed by user. (if the tags were removed, the isBlanked method will go wrong)
        return new HashSet<>(tags);
    }

    @Override
    public final boolean equals(Object obj) {
        if(this == obj)
        {
            return true;
        }

        if(!(obj instanceof Ticket))
        {
            return false;
        }

        Ticket other = (Ticket) obj;
        return this.ticket_id == other.ticket_id;
    }

    @Override
    public final int hashCode() {
        return ticket_id;
    }

    public final int effortEstimate() {
        return baseEffort() + effortAdjustment();
    }

    protected int baseEffort() {
        return 1;   // threshold
    }

    protected abstract int effortAdjustment();

}
