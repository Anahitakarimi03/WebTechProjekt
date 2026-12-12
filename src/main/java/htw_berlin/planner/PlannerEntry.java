package htw_berlin.planner;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class PlannerEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    private String name;
    private boolean done;
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    public PlannerEntry() {}

    public PlannerEntry(int id, String name, boolean done, LocalDate dueDate, Priority priority) {

        this.id = id;
        this.name = name;
        this.done = done ;
        this.dueDate = dueDate;
        this.priority = priority;
    }

    public int getId() { return id; }

    public void setId(Long id) { this.id = id;}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }


    public LocalDate getDueDate() { return dueDate; }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Priority getPriority() { return priority; }

    public void setPriority(Priority priority) { this.priority = priority; }
}