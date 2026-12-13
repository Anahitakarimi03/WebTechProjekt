package htw_berlin.planner;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

/**
 * Tagesplanung für ein bestimmtes Datum:
 * Stimmung, Notizen und Gewohnheiten (Wasser, Bewegung, Lesen).
 * Die Gewohnheiten speichert das Frontend als JSON-Text, z. B. {"water":4,"move":1,"read":0}.
 */
@Entity
public class DayPlan {

    @Id
    private LocalDate planDate;

    private String mood;

    @Column(length = 4000)
    private String note;

    @Column(length = 1000)
    private String habits;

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

    public String getHabits() { return habits; }
    public void setHabits(String habits) { this.habits = habits; }
}
