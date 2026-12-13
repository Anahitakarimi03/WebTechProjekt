package htw_berlin.planner;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

/**
 * Tagesplanung für ein bestimmtes Datum:
 * Stimmung, Notizen, Top-5-Prioritäten und Zeitplan.
 * Prioritäten und Zeitplan werden vom Frontend als JSON-Text gespeichert.
 */

@Entity
public class DayPlan {

    @Id
    private LocalDate planDate;

    private String mood;

    @Column(length = 4000)
    private String note;

    @Column(length = 4000)
    private String priorities;

    @Column(length = 8000)
    private String schedule;

    public DayPlan() {}

    public DayPlan(LocalDate planDate) {
        this.planDate = planDate;
    }

    public LocalDate getPlanDate() { return planDate; }
    public void setPlanDate(LocalDate planDate) { this.planDate = planDate; }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public String getPriorities() { return priorities; }
    public void setPriorities(String priorities) { this.priorities = priorities; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }
}
