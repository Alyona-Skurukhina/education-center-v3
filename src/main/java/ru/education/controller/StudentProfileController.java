package ru.education.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.education.dto.request.StudentProfileRequestDto;
import ru.education.dto.response.StudentProfileResponseDto;
import ru.education.service.StudentProfileService;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
@Tag(name = "Профили учеников", description = "Управление личными картами и договорами учеников (связь 1:1)")
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    @GetMapping
    @Operation(summary = "Получить список всех профилей учеников")
    public ResponseEntity<List<StudentProfileResponseDto>> getAllProfiles() {
        return ResponseEntity.ok(studentProfileService.getAllProfiles());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Найти профиль по ID")
    public ResponseEntity<StudentProfileResponseDto> getProfileById(@PathVariable Long id) {
        return ResponseEntity.ok(studentProfileService.getProfileById(id));
    }

    @GetMapping("/by-contract")
    @Operation(summary = "Найти профиль по номеру договора (поиск по неключевому полю)")
    public ResponseEntity<StudentProfileResponseDto> getProfileByContractNumber(@RequestParam String contractNumber) {
        return ResponseEntity.ok(studentProfileService.getProfileByContractNumber(contractNumber));
    }

    @GetMapping("/by-student/{studentId}")
    @Operation(summary = "Получить профиль по ID ученика (связь 1:1)")
    public ResponseEntity<StudentProfileResponseDto> getProfileByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(studentProfileService.getProfileByStudentId(studentId));
    }

    @PostMapping
    @Operation(summary = "Создать профиль/договор для ученика")
    public ResponseEntity<StudentProfileResponseDto> createProfile(@Valid @RequestBody StudentProfileRequestDto dto) {
        StudentProfileResponseDto created = studentProfileService.createProfile(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить профиль ученика по ID")
    public ResponseEntity<StudentProfileResponseDto> updateProfile(
            @PathVariable Long id,
            @Valid @RequestBody StudentProfileRequestDto dto) {
        return ResponseEntity.ok(studentProfileService.updateProfile(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить профиль ученика по ID")
    public ResponseEntity<Void> deleteProfile(@PathVariable Long id) {
        studentProfileService.deleteProfile(id);
        return ResponseEntity.noContent().build();
    }
}
