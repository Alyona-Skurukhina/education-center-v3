package ru.education.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.education.dto.request.StudentRequestDto;
import ru.education.dto.response.StudentResponseDto;
import ru.education.model.Course;
import ru.education.model.Student;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "profile", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Student toEntity(StudentRequestDto dto);

    @Mapping(target = "parentId", source = "parent.id")
    @Mapping(target = "contractNumber", source = "profile.contractNumber")
    @Mapping(target = "courseNames", source = "courses")
    StudentResponseDto toDto(Student student);

    List<StudentResponseDto> toDtoList(List<Student> students);

    default String mapCourseToName(Course course) {
        return course != null ? course.getCourseName() : null;
    }
}
