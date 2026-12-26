package com.aihexa.course;
import java.time.*;
import org.slf4j.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import static com.aihexa.course.ApiModels.*;
@Service
@Transactional(readOnly = true)
public class CourseService {
    private static final Logger log = LoggerFactory.getLogger(CourseService.class);
    private final CourseRepository repository;
    private final Clock clock;
    public CourseService(CourseRepository repository, Clock clock) { this.repository = repository; this.clock = clock; }
    public Page<CourseView> list(CoursePeriod period, Pageable pageable) {
        LocalDate today = LocalDate.now(clock);
        return (period == null ? repository.findAll(pageable) : repository.findByPeriod(period.name(), today, pageable))
            .map(course -> CourseView.from(course, today));
    }
    public CourseView get(long id) { return view(find(id)); }
    @Transactional
    public CourseView create(CourseInput input) {
        Course course = Course.builder().title(input.title().trim()).description(input.description().trim())
            .startDate(input.startDate()).endDate(input.endDate()).build();
        course = repository.save(course);
        log.info("Course created id={}", course.getId());
        return view(course);
    }
    @Transactional
    public CourseView update(long id, CourseInput input) {
        Course course = find(id);
        course.update(input.title().trim(), input.description().trim(), input.startDate(), input.endDate());
        log.info("Course updated id={}", id);
        return view(course);
    }
    private Course find(long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Kurs bulunamadı: " + id));
    }
    private CourseView view(Course course) { return CourseView.from(course, LocalDate.now(clock)); }
}
