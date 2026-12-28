package ru.education.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.education.dto.request.ParentRequestDto;
import ru.education.dto.response.ParentResponseDto;
import ru.education.model.Parent;
import ru.education.model.Student;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    Parent toEntity(ParentRequestDto dto);

    @Mapping(target = "studentNames", source = "students")
    ParentResponseDto toDto(Parent parent);

    List<ParentResponseDto> toDtoList(List<Parent> parents);

    default String mapStudentToName(Student student) {
        if (student == null) {
            return null;
        }
        return student.getLastName() + " " + student.getFirstName();
    }
}
