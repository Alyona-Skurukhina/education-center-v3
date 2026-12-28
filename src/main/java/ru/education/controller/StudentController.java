package ru.education.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.education.dto.request.StudentRequestDto;
import ru.education.dto.response.StudentResponseDto;
import ru.education.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Ученики", description = "Управление учениками, привязкой к родителям и записью на курсы")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    @Operation(summary = "Получить список всех учеников")
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Найти ученика по ID")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping("/by-phone")
    @Operation(summary = "Найти ученика по номеру телефона (поиск по неключевому полю)")
    public ResponseEntity<StudentResponseDto> getStudentByPhone(@RequestParam String phone) {
        return ResponseEntity.ok(studentService.getStudentByPhone(phone));
    }

    @GetMapping("/by-last-name")
    @Operation(summary = "Найти учеников по фамилии (поиск по неключевому полю)")
    public ResponseEntity<List<StudentResponseDto>> getStudentsByLastName(@RequestParam String lastName) {
        return ResponseEntity.ok(studentService.getStudentsByLastName(lastName));
    }

    @GetMapping("/by-parent/{parentId}")
    @Operation(summary = "Получить всех детей конкретного родителя (связь 1:N)")
    public ResponseEntity<List<StudentResponseDto>> getStudentsByParentId(@PathVariable Long parentId) {
        return ResponseEntity.ok(studentService.getStudentsByParentId(parentId));
    }

    @PostMapping
    @Operation(summary = "Зарегистрировать нового ученика")
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @RequestBody StudentRequestDto dto) {
        StudentResponseDto created = studentService.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные ученика по ID")
    public ResponseEntity<StudentResponseDto> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDto dto) {
        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    @Operation(summary = "Записать ученика на курс (связь M:N)")
    public ResponseEntity<StudentResponseDto> enrollInCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.enrollInCourse(studentId, courseId));
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    @Operation(summary = "Отчислить ученика с курса (связь M:N)")
    public ResponseEntity<StudentResponseDto> withdrawFromCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.withdrawFromCourse(studentId, courseId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить ученика по ID")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
