package ru.education.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.education.dto.request.StudentRequestDto;
import ru.education.dto.response.StudentResponseDto;
import ru.education.exception.BusinessLogicException;
import ru.education.exception.ResourceNotFoundException;
import ru.education.mapper.StudentMapper;
import ru.education.model.Course;
import ru.education.model.Parent;
import ru.education.model.Student;
import ru.education.repository.CourseRepository;
import ru.education.repository.ParentRepository;
import ru.education.repository.StudentRepository;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;

    public List<StudentResponseDto> getAllStudents() {
        return studentMapper.toDtoList(studentRepository.findAll());
    }

    public StudentResponseDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + id + " не найден"));
        return studentMapper.toDto(student);
    }

    public StudentResponseDto getStudentByPhone(String phone) {
        Student student = studentRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с телефоном '" + phone + "' не найден"));
        return studentMapper.toDto(student);
    }

    public List<StudentResponseDto> getStudentsByLastName(String lastName) {
        return studentMapper.toDtoList(studentRepository.findByLastNameIgnoreCase(lastName));
    }

    public List<StudentResponseDto> getStudentsByParentId(Long parentId) {
        if (!parentRepository.existsById(parentId)) {
            throw new ResourceNotFoundException("Родитель с id=" + parentId + " не найден");
        }
        return studentMapper.toDtoList(studentRepository.findByParentId(parentId));
    }

    @Transactional
    public StudentResponseDto createStudent(StudentRequestDto dto) {
        if (studentRepository.existsByPhone(dto.getPhone())) {
            throw new BusinessLogicException("Ученик с телефоном '" + dto.getPhone() + "' уже зарегистрирован");
        }

        if (dto.getParentId() == null) {
            throw new BusinessLogicException("Для регистрации ученика необходимо указать ID родителя");
        }

        Parent parent = parentRepository.findById(dto.getParentId())
                .orElseThrow(() -> new ResourceNotFoundException("Родитель с id=" + dto.getParentId() + " не найден"));

        Student student = studentMapper.toEntity(dto);
        parent.addStudent(student);

        if (dto.getCourseIds() != null && !dto.getCourseIds().isEmpty()) {
            for (Long courseId : dto.getCourseIds()) {
                Course course = getCourseAndValidateEnrollment(student, courseId);
                student.addCourse(course);
            }
        }

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toDto(savedStudent);
    }

    @Transactional
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + id + " не найден"));

        if (!student.getPhone().equals(dto.getPhone())
                && studentRepository.existsByPhone(dto.getPhone())) {
            throw new BusinessLogicException("Ученик с телефоном '" + dto.getPhone() + "' уже зарегистрирован");
        }

        if (dto.getParentId() != null && !student.getParent().getId().equals(dto.getParentId())) {
            Parent newParent = parentRepository.findById(dto.getParentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Родитель с id=" + dto.getParentId() + " не найден"));
            student.getParent().getStudents().remove(student);
            newParent.addStudent(student);
        }

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setPhone(dto.getPhone());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setSchool(dto.getSchool());
        student.setNotes(dto.getNotes());

        if (dto.getCourseIds() != null) {
            Set<Course> currentCourses = new HashSet<>(student.getCourses());
            for (Course existingCourse : currentCourses) {
                if (!dto.getCourseIds().contains(existingCourse.getId())) {
                    student.removeCourse(existingCourse);
                }
            }
            for (Long courseId : dto.getCourseIds()) {
                boolean alreadyEnrolled = student.getCourses().stream()
                        .anyMatch(c -> c.getId().equals(courseId));
                if (!alreadyEnrolled) {
                    Course course = getCourseAndValidateEnrollment(student, courseId);
                    student.addCourse(course);
                }
            }
        }

        Student updatedStudent = studentRepository.save(student);
        return studentMapper.toDto(updatedStudent);
    }

    @Transactional
    public StudentResponseDto enrollInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + studentId + " не найден"));

        boolean alreadyEnrolled = student.getCourses().stream()
                .anyMatch(c -> c.getId().equals(courseId));
        if (alreadyEnrolled) {
            throw new BusinessLogicException("Ученик уже записан на этот курс");
        }

        Course course = getCourseAndValidateEnrollment(student, courseId);
        student.addCourse(course);

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toDto(savedStudent);
    }

    @Transactional
    public StudentResponseDto withdrawFromCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + studentId + " не найден"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id=" + courseId + " не найден"));

        if (!student.getCourses().contains(course)) {
            throw new BusinessLogicException("Ученик не записан на курс '" + course.getCourseName() + "'");
        }

        student.removeCourse(course);
        Student savedStudent = studentRepository.save(student);
        return studentMapper.toDto(savedStudent);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + id + " не найден"));

        if (student.getParent() != null) {
            student.getParent().getStudents().remove(student);
        }

        Set<Course> enrolledCourses = new HashSet<>(student.getCourses());
        for (Course course : enrolledCourses) {
            student.removeCourse(course);
        }

        studentRepository.delete(student);
    }

    private Course getCourseAndValidateEnrollment(Student student, Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id=" + courseId + " не найден"));

        if (course.getStudents().size() >= course.getMaxStudents()) {
            throw new BusinessLogicException("На курсе '" + course.getCourseName() + "' больше нет свободных мест");
        }

        int age = Period.between(student.getDateOfBirth(), LocalDate.now()).getYears();
        Integer minAge = course.getSubject().getMinAge();
        Integer maxAge = course.getSubject().getMaxAge();

        if (minAge != null && age < minAge) {
            throw new BusinessLogicException("Возраст ученика (" + age + ") меньше минимального для предмета (" + minAge + ")");
        }
        if (maxAge != null && age > maxAge) {
            throw new BusinessLogicException("Возраст ученика (" + age + ") больше максимального для предмета (" + maxAge + ")");
        }

        return course;
    }
}
