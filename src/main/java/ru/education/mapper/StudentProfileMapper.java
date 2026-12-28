package ru.education.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.education.dto.request.StudentProfileRequestDto;
import ru.education.dto.response.StudentProfileResponseDto;
import ru.education.model.Student;
import ru.education.model.StudentProfile;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentProfileMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    StudentProfile toEntity(StudentProfileRequestDto dto);

    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "studentFullName", expression = "java(buildFullName(profile.getStudent()))")
    StudentProfileResponseDto toDto(StudentProfile profile);

    List<StudentProfileResponseDto> toDtoList(List<StudentProfile> profiles);

    default String buildFullName(Student student) {
        if (student == null) {
            return null;
        }
        return student.getLastName() + " " + student.getFirstName();
    }
}
