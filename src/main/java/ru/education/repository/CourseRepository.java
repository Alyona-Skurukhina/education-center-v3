package ru.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.education.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseName(String courseName);
    boolean existsByCourseName(String courseName);
    List<Course> findBySubjectId(Long subjectId);
}
