package htw_berlin.planner;


import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

public interface PlannerEntryRepository  extends CrudRepository<PlannerEntry, Long>  {
}
