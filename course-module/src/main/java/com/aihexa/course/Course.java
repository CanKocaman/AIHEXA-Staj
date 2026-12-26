package com.aihexa.course;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 200) private String title;
    @Column(nullable = false, length = 4000) private String description;
    @Column(nullable = false) private LocalDate startDate;
    @Column(nullable = false) private LocalDate endDate;
    @Version private long version;
    protected Course() {}
    public static Builder builder() { return new Builder(); }
    public void update(String title, String description, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || endDate.isBefore(startDate))
            throw new IllegalArgumentException("Bitiş tarihi başlangıç tarihinden önce olamaz.");
        this.title = title; this.description = description;
        this.startDate = startDate; this.endDate = endDate;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public CoursePeriod periodOn(LocalDate today) {
        if (startDate.isAfter(today)) return CoursePeriod.UPCOMING;
        if (endDate.isBefore(today)) return CoursePeriod.COMPLETED;
        return CoursePeriod.CURRENT;
    }
    public static final class Builder {
        private String title, description;
        private LocalDate startDate, endDate;
        public Builder title(String value) { title = value; return this; }
        public Builder description(String value) { description = value; return this; }
        public Builder startDate(LocalDate value) { startDate = value; return this; }
        public Builder endDate(LocalDate value) { endDate = value; return this; }
        public Course build() {
            Course course = new Course();
            course.update(title, description, startDate, endDate);
            return course;
        }
    }
}
