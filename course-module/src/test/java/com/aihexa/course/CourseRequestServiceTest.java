package com.aihexa.course;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static com.aihexa.course.ApiModels.*;
@ExtendWith(MockitoExtension.class)
class CourseRequestServiceTest {
    @Mock CourseRequestRepository repository;
    final Clock clock = Clock.fixed(Instant.parse("2026-12-26T12:00:00Z"), ZoneOffset.UTC);
    CourseRequestService service;
    @BeforeEach void setup() { service = new CourseRequestService(repository, clock); }
    @Test void newRequestIsPendingWithCreationTime() {
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));
        RequestView result = service.create(new RequestInput(" Java ", " Details "));
        assertThat(result.status()).isEqualTo(RequestStatus.PENDING);
        assertThat(result.createdAt()).isEqualTo(clock.instant());
        assertThat(result.title()).isEqualTo("Java");
    }
    @ParameterizedTest @EnumSource(value = RequestStatus.class, names = {"APPROVED", "REJECTED"})
    void pendingRequestCanBeDecided(RequestStatus status) {
        when(repository.findById(1L)).thenReturn(Optional.of(request()));
        assertThat(service.decide(1L, status).status()).isEqualTo(status);
    }
    @Test void decisionCannotBeChanged() {
        CourseRequest request = request();
        request.decide(RequestStatus.APPROVED);
        when(repository.findById(1L)).thenReturn(Optional.of(request));
        assertThatThrownBy(() -> service.decide(1L, RequestStatus.REJECTED)).isInstanceOf(IllegalStateException.class);
        assertThat(request.getStatus()).isEqualTo(RequestStatus.APPROVED);
    }
    @Test void pendingIsNotADecision() {
        when(repository.findById(1L)).thenReturn(Optional.of(request()));
        assertThatThrownBy(() -> service.decide(1L, RequestStatus.PENDING)).isInstanceOf(IllegalArgumentException.class);
    }
    @Test void missingRequestReturnsNotFound() {
        assertThatThrownBy(() -> service.get(123L)).isInstanceOf(NotFoundException.class);
    }
    @Test void filtersRequestsByStatus() {
        Pageable page = Paging.of(0, 20);
        when(repository.findByStatus(RequestStatus.PENDING, page)).thenReturn(new PageImpl<>(List.of(request())));
        assertThat(service.list(RequestStatus.PENDING, page).getContent())
            .extracting(RequestView::status).containsExactly(RequestStatus.PENDING);
    }
    @Test void listsAllRequests() {
        Pageable page = Paging.of(0, 20);
        when(repository.findAll(page)).thenReturn(Page.empty(page));
        assertThat(service.list(null, page)).isEmpty();
    }
    private CourseRequest request() { return new CourseRequest("Java", "Details", clock.instant()); }
}
