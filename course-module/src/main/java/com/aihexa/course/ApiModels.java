package com.aihexa.course;
import jakarta.validation.constraints.*;
import java.time.*;
public final class ApiModels {
    private ApiModels() {}
    public record CourseInput(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 4000) String description,
        @NotNull LocalDate startDate, @NotNull LocalDate endDate) {}
    public record RequestInput(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 4000) String description) {}
    public record DecisionInput(@NotNull RequestStatus status) {}
    public record CourseView(Long id, String title, String description, LocalDate startDate,
                             LocalDate endDate, CoursePeriod period) {
        public static CourseView from(Course course, LocalDate today) {
            return new CourseView(course.getId(), course.getTitle(), course.getDescription(),
                course.getStartDate(), course.getEndDate(), course.periodOn(today));
        }
    }
    public record RequestView(Long id, String title, String description, RequestStatus status, Instant createdAt) {
        public static RequestView from(CourseRequest request) {
            return new RequestView(request.getId(), request.getTitle(), request.getDescription(),
                request.getStatus(), request.getCreatedAt());
        }
    }
}
