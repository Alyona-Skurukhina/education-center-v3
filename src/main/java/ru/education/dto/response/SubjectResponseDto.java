package ru.education.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectResponseDto {
    private Long id;
    private String subjectName;
    private String description;
    private String examType;
    private Boolean isActive;
    private Integer minAge;
    private Integer maxAge;
}
