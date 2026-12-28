package ru.education.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ParentRequestDto {
    @NotBlank(message = "Имя не должно быть пустым")
    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    private String firstName;

    @NotBlank(message = "Фамилия не должна быть пустой")
    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    private String lastName;

    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    private String patronymic;

    @Pattern(regexp = "^\\+?[0-9]{10,12}$", message = "Некорректный формат номера телефона")
    @NotBlank(message = "Телефон не должен быть пустым")
    private String phone;
}
