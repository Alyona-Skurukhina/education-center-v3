package ru.education.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subject_id")
    private Long id;

    @Column(name = "subject_name", nullable = false, unique = true, length = 30)
    private String subjectName;

    @Column(length = 50)
    private String description;

    @Column(name = "exam_type", nullable = false, length = 30)
    private String examType;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "min_age")
    private Integer minAge;

    @Column(name = "max_age")
    private Integer maxAge;

    // Связь 1 ко многим: один предмет -> много курсов
    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Course> courses = new ArrayList<>();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Subject other)) return false;
        return id != null && Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    public void addCourse(Course course) {
        this.courses.add(course);
        course.setSubject(this);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.setSubject(null);
    }
}
