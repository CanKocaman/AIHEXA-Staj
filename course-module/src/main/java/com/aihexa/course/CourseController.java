package com.aihexa.course;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static com.aihexa.course.ApiModels.*;
@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping
    public Page<CourseView> list(@RequestParam(required = false) CoursePeriod period,
                                @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        return service.list(period, Paging.of(page, size));
    }
    @GetMapping("/{id}") public CourseView get(@PathVariable long id) { return service.get(id); }
    @PostMapping public ResponseEntity<CourseView> create(@Valid @RequestBody CourseInput input) {
        CourseView result = service.create(input);
        return ResponseEntity.created(URI.create("/api/courses/" + result.id())).body(result);
    }
    @PutMapping("/{id}") public CourseView update(@PathVariable long id, @Valid @RequestBody CourseInput input) {
        return service.update(id, input);
    }
}
