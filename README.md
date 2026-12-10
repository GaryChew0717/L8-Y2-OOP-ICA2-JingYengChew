# ICA2 - Help Desk

---
## Class diagram

---

```mermaid
classDiagram
    class Ticket {
        <<abstract>>
        -int ticket_id
        -Priority priority
        -Status status
        -LocalDateTime postedAt
        -Set~String~ tags
        -Agent agent
        +getTags() Set~String~
        +effortEstimate() int
        #baseEffort() int
        #effortAdjustment() int
    }
    class BugReport {
        -
        #effortAdjustment() int
    }
    class FeatureRequest {
        -
        #effortAdjustment() int
    }
    class Incident {
        -
        #effortAdjustment() int
    }
    class Priority {
        <<enumeration>>
        LOW
        MEDIUM
        HIGH
        CRITICAL
    }
    class Status {
        <<enumeration>>
        OPEN
        IN_PROGRESS
        BLOCKED
        DONE
    }
    Ticket <|-- BugReport
    Ticket <|-- FeatureRequest
    Ticket <|-- Incident
    Ticket --> Priority
    Ticket --> Status
```

## Fields in Ticket

---
ticket_id： ticketid can not be change after created, and record as integer

priority: The value can only be the four values that list inside enum Priority

status: Status wasnt used as a final class cause it will be changing all time 

postedAt: Used for searching date and the latest tickict

tags: Tags can be one or more than one, set is choosed instead of list cause set can avoid repeat tag

agent: Ticket can be null cause there might be chance it has not been assigned any agent yet

All fields are `private` so that other classes can only reach them through
methods of `Ticket`, which keeps the data valid.


