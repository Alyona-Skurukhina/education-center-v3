package ru.education.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParentResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String patronymic;
    private String phone;
    private List<String> studentNames;
}
