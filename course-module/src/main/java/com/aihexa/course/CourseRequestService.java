package com.aihexa.course;
import java.time.Clock;
import org.slf4j.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import static com.aihexa.course.ApiModels.*;
@Service
@Transactional(readOnly = true)
public class CourseRequestService {
    private static final Logger log = LoggerFactory.getLogger(CourseRequestService.class);
    private final CourseRequestRepository repository;
    private final Clock clock;
    public CourseRequestService(CourseRequestRepository repository, Clock clock) { this.repository = repository; this.clock = clock; }
    public Page<RequestView> list(RequestStatus status, Pageable pageable) {
        return (status == null ? repository.findAll(pageable) : repository.findByStatus(status, pageable))
            .map(RequestView::from);
    }
    public RequestView get(long id) { return RequestView.from(find(id)); }
    @Transactional
    public RequestView create(RequestInput input) {
        CourseRequest request = repository.save(new CourseRequest(input.title().trim(), input.description().trim(), clock.instant()));
        log.info("Course request created id={}", request.getId());
        return RequestView.from(request);
    }
    @Transactional
    public RequestView decide(long id, RequestStatus status) {
        CourseRequest request = find(id);
        request.decide(status);
        log.info("Course request decision id={} status={}", id, status);
        return RequestView.from(request);
    }
    private CourseRequest find(long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Kurs isteği bulunamadı: " + id));
    }
}
