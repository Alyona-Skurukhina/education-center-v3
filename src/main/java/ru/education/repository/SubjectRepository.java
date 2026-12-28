package ru.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.education.model.Subject;

import java.util.List;
import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    Optional<Subject> findBySubjectName(String subjectName);
    boolean existsBySubjectName(String subjectName);
    List<Subject> findByIsActiveTrue();
}
