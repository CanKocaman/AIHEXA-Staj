package com.aihexa.course;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name = "course_requests")
public class CourseRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 200) private String title;
    @Column(nullable = false, length = 4000) private String description;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) private RequestStatus status;
    @Column(nullable = false) private Instant createdAt;
    @Version private long version;
    protected CourseRequest() {}
    public CourseRequest(String title, String description, Instant createdAt) {
        this.title = title; this.description = description; this.createdAt = createdAt;
        this.status = RequestStatus.PENDING;
    }
    public void decide(RequestStatus decision) {
        if (decision == null || decision == RequestStatus.PENDING)
            throw new IllegalArgumentException("Karar APPROVED veya REJECTED olmalıdır.");
        if (status != RequestStatus.PENDING)
            throw new IllegalStateException("Bu istek için zaten karar verilmiş.");
        status = decision;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public RequestStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
