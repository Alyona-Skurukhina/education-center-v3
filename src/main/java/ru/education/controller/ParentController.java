package ru.education.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.education.dto.request.ParentRequestDto;
import ru.education.dto.response.ParentResponseDto;
import ru.education.service.ParentService;

import java.util.List;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
@Tag(name = "Родители", description = "Управление данными родителей (законных представителей)")
public class ParentController {

    private final ParentService parentService;

    @GetMapping
    @Operation(summary = "Получить список всех родителей")
    public ResponseEntity<List<ParentResponseDto>> getAllParents() {
        return ResponseEntity.ok(parentService.getAllParents());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Найти родителя по ID")
    public ResponseEntity<ParentResponseDto> getParentById(@PathVariable Long id) {
        return ResponseEntity.ok(parentService.getParentById(id));
    }

    @GetMapping("/by-phone")
    @Operation(summary = "Найти родителя по номеру телефона (поиск по неключевому полю)")
    public ResponseEntity<ParentResponseDto> getParentByPhone(@RequestParam String phone) {
        return ResponseEntity.ok(parentService.getParentByPhone(phone));
    }

    @GetMapping("/by-last-name")
    @Operation(summary = "Найти родителей по фамилии (поиск по неключевому полю)")
    public ResponseEntity<List<ParentResponseDto>> getParentsByLastName(@RequestParam String lastName) {
        return ResponseEntity.ok(parentService.getParentsByLastName(lastName));
    }

    @PostMapping
    @Operation(summary = "Зарегистрировать нового родителя")
    public ResponseEntity<ParentResponseDto> createParent(@Valid @RequestBody ParentRequestDto dto) {
        ParentResponseDto created = parentService.createParent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные родителя по ID")
    public ResponseEntity<ParentResponseDto> updateParent(
            @PathVariable Long id,
            @Valid @RequestBody ParentRequestDto dto) {
        return ResponseEntity.ok(parentService.updateParent(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить родителя по ID")
    public ResponseEntity<Void> deleteParent(@PathVariable Long id) {
        parentService.deleteParent(id);
        return ResponseEntity.noContent().build();
    }
}
