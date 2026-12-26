package com.aihexa.course;
import java.time.Clock;
import java.time.ZoneId;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class CourseApplication {
    public static void main(String[] args) { SpringApplication.run(CourseApplication.class, args); }
    @Bean Clock clock() { return Clock.system(ZoneId.of("Europe/Istanbul")); }
}
