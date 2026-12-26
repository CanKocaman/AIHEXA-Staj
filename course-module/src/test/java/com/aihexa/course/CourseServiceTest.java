package com.aihexa.course;
import java.time.*;
import java.util.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static com.aihexa.course.ApiModels.*;
@ExtendWith(MockitoExtension.class)
class CourseServiceTest {
    @Mock CourseRepository repository;
    final Clock clock = Clock.fixed(Instant.parse("2026-12-26T12:00:00Z"), ZoneId.of("Europe/Istanbul"));
    final LocalDate today = LocalDate.of(2026, 12, 26);
    CourseService service;
    @BeforeEach void setup() { service = new CourseService(repository, clock); }
    @Test void createsCourseWithChainedBuilderAndTrimsInput() {
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));
        CourseView result = service.create(new CourseInput(" Java ", " Spring ", today, today.plusDays(2)));
        assertThat(result.title()).isEqualTo("Java");
        assertThat(result.description()).isEqualTo("Spring");
        assertThat(result.period()).isEqualTo(CoursePeriod.CURRENT);
        verify(repository).save(any(Course.class));
    }
    @Test void invalidDateRangeIsNotSaved() {
        assertThatThrownBy(() -> service.create(new CourseInput("Java", "Spring", today, today.minusDays(1))))
            .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(repository);
    }
    @Test void missingCourseReturnsNotFound() {
        when(repository.findById(42L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.get(42L)).isInstanceOf(NotFoundException.class);
    }
    @Test void updatesExistingCourse() {
        Course course = course(today.plusDays(1), today.plusDays(2));
        when(repository.findById(1L)).thenReturn(Optional.of(course));
        CourseView result = service.update(1L, new CourseInput("Updated", "Details", today, today));
        assertThat(result.title()).isEqualTo("Updated");
        assertThat(course.getEndDate()).isEqualTo(today);
    }
    @Test void filtersUsingIstanbulDateAndPagination() {
        Pageable page = Paging.of(0, 20);
        when(repository.findByPeriod("UPCOMING", today, page))
            .thenReturn(new PageImpl<>(List.of(course(today.plusDays(1), today.plusDays(2)))));
        assertThat(service.list(CoursePeriod.UPCOMING, page).getContent())
            .extracting(CourseView::period).containsExactly(CoursePeriod.UPCOMING);
    }
    @Test void listsAllWhenNoFilterProvided() {
        Pageable page = Paging.of(0, 20);
        when(repository.findAll(page)).thenReturn(Page.empty(page));
        assertThat(service.list(null, page)).isEmpty();
    }
    @Test void dateBoundariesAreInclusiveAndClassificationsAreDistinct() {
        assertThat(course(today, today).periodOn(today)).isEqualTo(CoursePeriod.CURRENT);
        assertThat(course(today.minusDays(1), today).periodOn(today)).isEqualTo(CoursePeriod.CURRENT);
        assertThat(course(today.plusDays(1), today.plusDays(2)).periodOn(today)).isEqualTo(CoursePeriod.UPCOMING);
        assertThat(course(today.minusDays(2), today.minusDays(1)).periodOn(today)).isEqualTo(CoursePeriod.COMPLETED);
    }
    @Test void istanbulMidnightDeterminesCurrentDay() {
        Clock nearMidnight = Clock.fixed(Instant.parse("2026-12-25T21:30:00Z"), ZoneId.of("Europe/Istanbul"));
        when(repository.findById(1L)).thenReturn(Optional.of(course(today, today)));
        assertThat(new CourseService(repository, nearMidnight).get(1L).period()).isEqualTo(CoursePeriod.CURRENT);
    }
    private Course course(LocalDate start, LocalDate end) {
        return Course.builder().title("Java").description("Spring").startDate(start).endDate(end).build();
    }
}
