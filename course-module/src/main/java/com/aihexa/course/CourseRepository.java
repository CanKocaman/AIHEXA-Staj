package com.aihexa.course;
import java.time.LocalDate;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
public interface CourseRepository extends JpaRepository<Course, Long> {
    @Query("""
        select c from Course c where
        (:period = 'CURRENT' and c.startDate <= :today and c.endDate >= :today) or
        (:period = 'UPCOMING' and c.startDate > :today) or
        (:period = 'COMPLETED' and c.endDate < :today)
        """)
    Page<Course> findByPeriod(@Param("period") String period, @Param("today") LocalDate today, Pageable pageable);
}
