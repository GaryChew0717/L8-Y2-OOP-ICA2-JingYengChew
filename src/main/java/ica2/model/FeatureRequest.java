package ica2.model;

import java.time.LocalDateTime;
import java.util.Set;

public final class FeatureRequest extends Ticket{

    private final int complexity;

    public FeatureRequest(int id, Priority priority, Status status, LocalDateTime postedAt, Set<String> tags, Agent agent, int complexity){
        if (complexity < 5 || complexity > 8)
        {
            throw new IllegalArgumentException("complexity must be between 5 and 8");
        }

        super(id, priority, status, postedAt, tags, agent);
        this.complexity = complexity;
    }

    @Override
    protected int effortAdjustment() {
        return complexity;
    }
}
