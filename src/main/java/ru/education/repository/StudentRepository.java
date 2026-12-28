package ru.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.education.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByPhone(String phone);
    List<Student> findByLastNameIgnoreCase(String lastName);
    boolean existsByPhone(String phone);
    List<Student> findByParentId(Long parentId);
}
