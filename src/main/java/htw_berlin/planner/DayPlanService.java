package htw_berlin.planner;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DayPlanService {

    private final DayPlanRepository repository;

    public DayPlanService(DayPlanRepository repository) {
        this.repository = repository;
    }

    /** Liefert die Planung für den Tag oder eine leere, falls es noch keine gibt. */
    public DayPlan get(LocalDate date) {
        return repository.findById(date).orElse(new DayPlan(date));
    }

    public DayPlan save(LocalDate date, DayPlan plan) {
        plan.setPlanDate(date);
        return repository.save(plan);
    }
}