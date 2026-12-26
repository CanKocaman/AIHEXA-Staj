package com.aihexa.course;
import jakarta.validation.*;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import static org.assertj.core.api.Assertions.*;
import static com.aihexa.course.ApiModels.*;
class ApiValidationTest {
    @Test void rejectsMissingAndOversizedFields() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            assertThat(validator.validate(new CourseInput("", "Details", null, null))).hasSize(3);
            assertThat(validator.validate(new RequestInput("x".repeat(201), ""))).hasSize(2);
            assertThat(validator.validate(new DecisionInput(null))).hasSize(1);
        }
    }
    @Test void rejectsInvalidPagination() {
        assertThatThrownBy(() -> Paging.of(-1, 20)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Paging.of(0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Paging.of(0, 101)).isInstanceOf(IllegalArgumentException.class);
        assertThat(Paging.of(0, 100).getPageSize()).isEqualTo(100);
    }
    @Test void mapsDomainErrorsToHttpStatuses() {
        ApiExceptionHandler handler = new ApiExceptionHandler();
        assertThat(handler.notFound(new NotFoundException("missing")).getStatus()).isEqualTo(HttpStatus.NOT_FOUND.value());
        assertThat(handler.invalid(new IllegalArgumentException("invalid")).getStatus()).isEqualTo(400);
        assertThat(handler.conflict(new IllegalStateException("decided")).getStatus()).isEqualTo(409);
    }
}
