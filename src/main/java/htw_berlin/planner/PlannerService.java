package htw_berlin.planner;
import org.springframework.stereotype.Service;

@Service
public class PlannerService {
    private final PlannerEntryRepository repository;

    public PlannerService(PlannerEntryRepository repository) {
        this.repository = repository;
    }

    public Iterable<PlannerEntry> getAll() {
        return repository.findAll();
    }

    public PlannerEntry save(PlannerEntry entry) {
        return repository.save(entry);
    }
}
