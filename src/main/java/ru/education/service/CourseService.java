package ru.education.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.education.dto.request.CourseRequestDto;
import ru.education.dto.response.CourseResponseDto;
import ru.education.exception.BusinessLogicException;
import ru.education.exception.ResourceNotFoundException;
import ru.education.mapper.CourseMapper;
import ru.education.model.Course;
import ru.education.model.Subject;
import ru.education.repository.CourseRepository;
import ru.education.repository.SubjectRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {

    private final CourseRepository courseRepository;
    private final SubjectRepository subjectRepository;
    private final CourseMapper courseMapper;

    public List<CourseResponseDto> getAllCourses() {
        return courseMapper.toDtoList(courseRepository.findAll());
    }

    public CourseResponseDto getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id=" + id + " не найден"));
        return courseMapper.toDto(course);
    }

    public CourseResponseDto getCourseByName(String courseName) {
        Course course = courseRepository.findByCourseName(courseName)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с названием '" + courseName + "' не найден"));
        return courseMapper.toDto(course);
    }

    public List<CourseResponseDto> getCoursesBySubjectId(Long subjectId) {
        if (!subjectRepository.existsById(subjectId)) {
            throw new ResourceNotFoundException("Предмет с id=" + subjectId + " не найден");
        }
        return courseMapper.toDtoList(courseRepository.findBySubjectId(subjectId));
    }

    @Transactional
    public CourseResponseDto createCourse(CourseRequestDto dto) {
        if (courseRepository.existsByCourseName(dto.getCourseName())) {
            throw new BusinessLogicException("Курс с названием '" + dto.getCourseName() + "' уже существует");
        }

        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Предмет с id=" + dto.getSubjectId() + " не найден"));

        if (!Boolean.TRUE.equals(subject.getIsActive())) {
            throw new BusinessLogicException("Нельзя создать курс по неактивному предмету '" + subject.getSubjectName() + "'");
        }

        Course course = courseMapper.toEntity(dto);
        subject.addCourse(course);

        Course savedCourse = courseRepository.save(course);
        return courseMapper.toDto(savedCourse);
    }

    @Transactional
    public CourseResponseDto updateCourse(Long id, CourseRequestDto dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id=" + id + " не найден"));

        if (!course.getCourseName().equals(dto.getCourseName())
                && courseRepository.existsByCourseName(dto.getCourseName())) {
            throw new BusinessLogicException("Курс с названием '" + dto.getCourseName() + "' уже существует");
        }

        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Предмет с id=" + dto.getSubjectId() + " не найден"));

        if (!Boolean.TRUE.equals(subject.getIsActive())) {
            throw new BusinessLogicException("Нельзя привязать курс к неактивному предмету '" + subject.getSubjectName() + "'");
        }

        if (dto.getMaxStudents() < course.getStudents().size()) {
            throw new BusinessLogicException("Лимит мест (" + dto.getMaxStudents()
                    + ") не может быть меньше числа уже записанных учеников (" + course.getStudents().size() + ")");
        }

        course.setCourseName(dto.getCourseName());
        course.setStartDate(dto.getStartDate());
        course.setMaxStudents(dto.getMaxStudents());
        course.setStatus(dto.getStatus());

        if (!course.getSubject().equals(subject)) {
            course.getSubject().removeCourse(course);
            subject.addCourse(course);
        }

        Course updatedCourse = courseRepository.save(course);
        return courseMapper.toDto(updatedCourse);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id=" + id + " не найден"));

        if (!course.getStudents().isEmpty()) {
            throw new BusinessLogicException("Нельзя удалить курс, на который записаны ученики");
        }

        course.getSubject().removeCourse(course);
        courseRepository.delete(course);
    }
}
