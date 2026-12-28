package ru.education.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.education.dto.request.SubjectRequestDto;
import ru.education.dto.response.SubjectResponseDto;
import ru.education.service.SubjectService;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
@Tag(name = "Предметы", description = "Управление учебными предметами (справочник дисциплин)")
public class SubjectController {

    private final SubjectService subjectService;

    @GetMapping
    @Operation(summary = "Получить список всех предметов")
    public ResponseEntity<List<SubjectResponseDto>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @GetMapping("/active")
    @Operation(summary = "Получить список только активных предметов")
    public ResponseEntity<List<SubjectResponseDto>> getActiveSubjects() {
        return ResponseEntity.ok(subjectService.getActiveSubjects());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Найти предмет по ID")
    public ResponseEntity<SubjectResponseDto> getSubjectById(@PathVariable Long id) {
        return ResponseEntity.ok(subjectService.getSubjectById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Найти предмет по точному названию (поиск по неключевому полю)")
    public ResponseEntity<SubjectResponseDto> getSubjectByName(@RequestParam String name) {
        return ResponseEntity.ok(subjectService.getSubjectByName(name));
    }

    @PostMapping
    @Operation(summary = "Создать новый предмет")
    public ResponseEntity<SubjectResponseDto> createSubject(@Valid @RequestBody SubjectRequestDto dto) {
        SubjectResponseDto created = subjectService.createSubject(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные предмета по ID")
    public ResponseEntity<SubjectResponseDto> updateSubject(
            @PathVariable Long id,
            @Valid @RequestBody SubjectRequestDto dto) {
        return ResponseEntity.ok(subjectService.updateSubject(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить предмет по ID")
    public ResponseEntity<Void> deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return ResponseEntity.noContent().build();
    }
}
