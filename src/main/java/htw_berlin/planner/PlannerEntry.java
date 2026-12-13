package htw_berlin.planner;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class PlannerEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private boolean done;
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private Priority priority;


    // optionale Uhrzeit (z. B. 14:00) und Stern für die Top 3
    private LocalTime time;
    private Boolean starred;

    public PlannerEntry() {}

    public PlannerEntry(String name, boolean done, LocalDate dueDate, Priority priority) {

        this.name = name;
        this.done = done ;
        this.dueDate = dueDate;
        this.priority = priority;
    }

    public Long getId() { return id; }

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


    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public boolean isStarred() { return starred != null && starred; }
    public void setStarred(boolean starred) { this.starred = starred; }
}