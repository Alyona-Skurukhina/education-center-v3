package ru.education.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.education.dto.request.ParentRequestDto;
import ru.education.dto.response.ParentResponseDto;
import ru.education.model.Parent;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    Parent toEntity(ParentRequestDto dto);

    @Mapping(target = "studentId", source = "student.id")
    ParentResponseDto toDto(Parent parent);

    List<ParentResponseDto> toDtoList(List<Parent> parents);
}
