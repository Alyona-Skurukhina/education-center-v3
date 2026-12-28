package ru.education.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.education.dto.request.CourseRequestDto;
import ru.education.dto.response.CourseResponseDto;
import ru.education.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name = "Курсы", description = "Управление учебными курсами и группами")
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    @Operation(summary = "Получить список всех курсов")
    public ResponseEntity<List<CourseResponseDto>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Найти курс по ID")
    public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping("/by-name")
    @Operation(summary = "Найти курс по названию (поиск по неключевому полю)")
    public ResponseEntity<CourseResponseDto> getCourseByName(@RequestParam String name) {
        return ResponseEntity.ok(courseService.getCourseByName(name));
    }

    @GetMapping("/by-subject/{subjectId}")
    @Operation(summary = "Получить все курсы по ID предмета (связь 1:N)")
    public ResponseEntity<List<CourseResponseDto>> getCoursesBySubjectId(@PathVariable Long subjectId) {
        return ResponseEntity.ok(courseService.getCoursesBySubjectId(subjectId));
    }

    @PostMapping
    @Operation(summary = "Создать новый курс")
    public ResponseEntity<CourseResponseDto> createCourse(@Valid @RequestBody CourseRequestDto dto) {
        CourseResponseDto created = courseService.createCourse(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные курса по ID")
    public ResponseEntity<CourseResponseDto> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDto dto) {
        return ResponseEntity.ok(courseService.updateCourse(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить курс по ID")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}
