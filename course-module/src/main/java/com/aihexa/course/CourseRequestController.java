package com.aihexa.course;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static com.aihexa.course.ApiModels.*;
@RestController
@RequestMapping("/api/course-requests")
public class CourseRequestController {
    private final CourseRequestService service;
    public CourseRequestController(CourseRequestService service) { this.service = service; }
    @GetMapping public Page<RequestView> list(@RequestParam(required = false) RequestStatus status,
        @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        return service.list(status, Paging.of(page, size));
    }
    @GetMapping("/{id}") public RequestView get(@PathVariable long id) { return service.get(id); }
    @PostMapping public ResponseEntity<RequestView> create(@Valid @RequestBody RequestInput input) {
        RequestView result = service.create(input);
        return ResponseEntity.created(URI.create("/api/course-requests/" + result.id())).body(result);
    }
    @PatchMapping("/{id}/status") public RequestView decide(@PathVariable long id, @Valid @RequestBody DecisionInput input) {
        return service.decide(id, input.status());
    }
}
