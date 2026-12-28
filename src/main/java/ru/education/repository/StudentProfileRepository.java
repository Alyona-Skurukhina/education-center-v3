package ru.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.education.model.StudentProfile;

import java.util.Optional;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {

    Optional<StudentProfile> findByContractNumber(String contractNumber);
    boolean existsByContractNumber(String contractNumber);
    Optional<StudentProfile> findByStudentId(Long studentId);
}
