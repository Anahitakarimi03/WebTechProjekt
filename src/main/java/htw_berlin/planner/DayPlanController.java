package htw_berlin.planner;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@CrossOrigin(origins = {"http://localhost:5173", "https://planner-frontend-zgva.onrender.com"})
@RestController
public class DayPlanController {

    private final DayPlanService service;

    public DayPlanController(DayPlanService service) {
        this.service = service;
    }

    @GetMapping("/days/{date}")
    public DayPlan get(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.get(date);
    }

    @PutMapping("/days/{date}")
    public DayPlan save(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                        @RequestBody DayPlan plan) {
        return service.save(date, plan);
    }
}