package htw_berlin.planner;
import org.springframework.stereotype.Service;
import java.util.Optional;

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

    public Optional<PlannerEntry> update(Long id, PlannerEntry changes) {
        return repository.findById(id).map(entry -> {
            entry.setName(changes.getName());
            entry.setDone(changes.isDone());
            entry.setDueDate(changes.getDueDate());
            entry.setPriority(changes.getPriority());
            entry.setTime(changes.getTime());
            entry.setStarred(changes.isStarred());
            return repository.save(entry);
        });
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
