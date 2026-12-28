package ru.education.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.education.dto.request.CourseRequestDto;
import ru.education.dto.response.CourseResponseDto;
import ru.education.model.Course;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subject", ignore = true)
    @Mapping(target = "students", ignore = true)
    Course toEntity(CourseRequestDto dto);

    @Mapping(target = "subjectId", source = "subject.id")
    CourseResponseDto toDto(Course course);

    @Mapping(target = "subjectName", source = "subject.subjectName")
    List<CourseResponseDto> toDtoList(List<Course> courses);
}
