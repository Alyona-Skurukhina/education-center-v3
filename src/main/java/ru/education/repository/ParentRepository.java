package ru.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.education.model.Parent;

import java.util.List;
import java.util.Optional;

public interface ParentRepository extends JpaRepository<Parent, Long> {
    Optional<Parent> findByPhone (String phone);
    List<Parent> findByLastNameIgnoreCase(String lastName);
    boolean existsByPhone(String phone);
}
