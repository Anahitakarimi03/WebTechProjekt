package htw_berlin.planner;

import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;

public interface DayPlanRepository extends CrudRepository<DayPlan, LocalDate> {
}