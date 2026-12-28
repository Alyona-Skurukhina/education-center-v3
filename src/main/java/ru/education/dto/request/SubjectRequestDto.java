package ru.education.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SubjectRequestDto {
    @NotBlank(message = "Название предмета не должно быть пустым")
    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    private String subjectName;

    @Size(max = 50, message = "Длина не должна превышать 50 символов")
    private String description;

    @NotBlank(message = "Тип экзамена не должен быть пустым")
    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    private String examType;

    @NotNull(message = "Статус активности должен быть указан")
    private Boolean isActive;

    @Min(value = 1, message = "Возраст должен быть не меньше 1 года")
    private Integer minAge;

    @Min(value = 1, message = "Возраст должен быть не меньше 1 года")
    private Integer maxAge;
}
