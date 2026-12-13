package htw_berlin.planner;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = {"http://localhost:5173", "https://planner-frontend-zgva.onrender.com"})
@RestController
public class PlannerController {

    private final PlannerService service;

    public PlannerController(PlannerService service) {
        this.service = service;
    }

    @GetMapping("/")
    public Iterable<PlannerEntry> index() {
        return service.getAll();
    }

    @PostMapping("/")
    public PlannerEntry create(@RequestBody PlannerEntry entry) {
        return service.save(entry);
    }
    @PutMapping("/{id}")
    public ResponseEntity<PlannerEntry> update(@PathVariable Long id, @RequestBody PlannerEntry entry) {
        return service.update(id, entry)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}