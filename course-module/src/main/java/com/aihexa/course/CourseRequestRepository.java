package com.aihexa.course;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRequestRepository extends JpaRepository<CourseRequest, Long> {
    Page<CourseRequest> findByStatus(RequestStatus status, Pageable pageable);
}
