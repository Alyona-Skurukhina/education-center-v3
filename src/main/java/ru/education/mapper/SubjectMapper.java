package ru.education.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.education.dto.request.SubjectRequestDto;
import ru.education.dto.response.SubjectResponseDto;
import ru.education.model.Subject;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SubjectMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Subject toEntity(SubjectRequestDto dto);


    SubjectResponseDto toDto(Subject subject);
    List<SubjectResponseDto> toDtoList(List<Subject> subjects);
}
