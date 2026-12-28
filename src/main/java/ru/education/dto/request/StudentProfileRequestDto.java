package ru.education.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentProfileRequestDto {

    @NotBlank(message = "Номер договора не должен быть пустым")
    @Size(max = 20, message = "Номер договора не должен превышать 20 символов")
    private String contractNumber;

    @Size(max = 100, message = "Медицинские примечания не должны превышать 100 символов")
    private String medicalNotes;

    @NotNull(message = "Процент скидки должен быть указан")
    @Min(value = 0, message = "Скидка не может быть меньше 0%")
    @Max(value = 100, message = "Скидка не может превышать 100%")
    private Integer discountPercent;

    @NotNull(message = "ID ученика должен быть указан")
    private Long studentId;
}
