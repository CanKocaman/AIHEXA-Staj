package com.aihexa.course;
import org.springframework.data.domain.*;
public final class Paging {
    private Paging() {}
    public static Pageable of(int page, int size) {
        if (page < 0 || size < 1 || size > 100)
            throw new IllegalArgumentException("page >= 0 ve size 1-100 aralığında olmalıdır.");
        return PageRequest.of(page, size, Sort.by("id").descending());
    }
}
