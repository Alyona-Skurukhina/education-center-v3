package ru.education.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponseDto {
    private Long id;
    private String courseName;
    private LocalDate startDate;
    private Integer maxStudents;
    private String status;

    private Long subjectId;
    private String subjectName;
}
