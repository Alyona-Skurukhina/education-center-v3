package ru.education.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentProfileResponseDto {

    private Long id;
    private String contractNumber;
    private String medicalNotes;
    private Integer discountPercent;
    private Long studentId;
    private String studentFullName;
}
