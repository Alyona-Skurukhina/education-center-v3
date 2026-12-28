package ru.education.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CourseRequestDto {
    @NotBlank(message = "Название курса не должно быть пустым")
    private String courseName;

    @NotNull(message = "Дата начала не должна быть пустой")
    private LocalDate startDate;

    @Min(value = 1, message = "Количество студентов не может быть меньше 1")
    @NotNull(message = "Максимальное кол-во не должно быть пустым")
    private Integer maxStudents;

    @NotBlank(message = "Статус не должен быть пустым")
    private String status;

    @NotNull(message = "ID предмета не должен быть пустым")
    private Long subjectId;
}
