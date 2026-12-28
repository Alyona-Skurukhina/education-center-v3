package ru.education.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CourseRequestDto {
    @Size(max = 50, message = "Длина не должна превышать 50 символов")
    @NotBlank(message = "Название курса не должно быть пустым")
    private String courseName;

    @NotNull(message = "Дата начала не должна быть пустой")
    private LocalDate startDate;

    @Min(value = 1, message = "Количество студентов не может быть меньше 1")
    @NotNull(message = "Максимальное кол-во не должно быть пустым")
    private Integer maxStudents;

    @Size(max = 30, message = "Длина не должна превышать 30 символов")
    @NotBlank(message = "Статус не должен быть пустым")
    private String status;

    @NotNull(message = "ID предмета не должен быть пустым")
    private Long subjectId;
}
