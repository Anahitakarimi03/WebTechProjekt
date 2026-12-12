package htw_berlin.planner;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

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
}