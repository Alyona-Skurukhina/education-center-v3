package ru.education.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;
import java.util.Set;

@Data
public class StudentRequestDto {
    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    @NotBlank(message = "Имя не должно быть пустым")
    private String firstName;

    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    @NotBlank(message = "Фамилия не должна быть пустой")
    private String lastName;

    @NotBlank(message = "Телефон не должен быть пустым")
    @Pattern(regexp = "^\\+?[0-9]{10,12}$", message = "Некорректный формат номера телефона")
    private String phone;

    @NotNull(message = "Дата рождения не должна быть пустой")
    private LocalDate dateOfBirth;

    @Size(max = 50, message = "Длина не должна превышать 50 символов")
    private String school;

    @Size(max = 50, message = "Длина не должна превышать 50 символов")
    private String notes;

    private Long parentId;
    private Set<Long> courseIds;
}
