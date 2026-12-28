package ru.education.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.education.dto.request.StudentProfileRequestDto;
import ru.education.dto.response.StudentProfileResponseDto;
import ru.education.exception.BusinessLogicException;
import ru.education.exception.ResourceNotFoundException;
import ru.education.mapper.StudentProfileMapper;
import ru.education.model.Student;
import ru.education.model.StudentProfile;
import ru.education.repository.StudentProfileRepository;
import ru.education.repository.StudentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final StudentRepository studentRepository;
    private final StudentProfileMapper studentProfileMapper;

    public List<StudentProfileResponseDto> getAllProfiles() {
        return studentProfileMapper.toDtoList(studentProfileRepository.findAll());
    }

    public StudentProfileResponseDto getProfileById(Long id) {
        StudentProfile profile = studentProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Профиль ученика с id=" + id + " не найден"));
        return studentProfileMapper.toDto(profile);
    }

    public StudentProfileResponseDto getProfileByContractNumber(String contractNumber) {
        StudentProfile profile = studentProfileRepository.findByContractNumber(contractNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Профиль с номером договора '" + contractNumber + "' не найден"));
        return studentProfileMapper.toDto(profile);
    }

    public StudentProfileResponseDto getProfileByStudentId(Long studentId) {
        StudentProfile profile = studentProfileRepository.findByStudentId(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Для ученика с id=" + studentId + " профиль не найден"));
        return studentProfileMapper.toDto(profile);
    }

    @Transactional
    public StudentProfileResponseDto createProfile(StudentProfileRequestDto dto) {
        if (studentProfileRepository.existsByContractNumber(dto.getContractNumber())) {
            throw new BusinessLogicException("Договор с номером '" + dto.getContractNumber() + "' уже существует");
        }

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + dto.getStudentId() + " не найден"));

        if (student.getProfile() != null) {
            throw new BusinessLogicException("У ученика с id=" + dto.getStudentId() + " уже есть оформленный профиль");
        }

        StudentProfile profile = studentProfileMapper.toEntity(dto);
        student.setProfile(profile);

        StudentProfile savedProfile = studentProfileRepository.save(profile);
        return studentProfileMapper.toDto(savedProfile);
    }

    @Transactional
    public StudentProfileResponseDto updateProfile(Long id, StudentProfileRequestDto dto) {
        StudentProfile profile = studentProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Профиль ученика с id=" + id + " не найден"));

        if (!profile.getContractNumber().equals(dto.getContractNumber())
                && studentProfileRepository.existsByContractNumber(dto.getContractNumber())) {
            throw new BusinessLogicException("Договор с номером '" + dto.getContractNumber() + "' уже существует");
        }

        if (!profile.getStudent().getId().equals(dto.getStudentId())) {
            Student newStudent = studentRepository.findById(dto.getStudentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Ученик с id=" + dto.getStudentId() + " не найден"));

            if (newStudent.getProfile() != null) {
                throw new BusinessLogicException("У ученика с id=" + dto.getStudentId() + " уже есть оформленный профиль");
            }

            profile.getStudent().setProfile(null);
            newStudent.setProfile(profile);
        }

        profile.setContractNumber(dto.getContractNumber());
        profile.setMedicalNotes(dto.getMedicalNotes());
        profile.setDiscountPercent(dto.getDiscountPercent());

        StudentProfile updatedProfile = studentProfileRepository.save(profile);
        return studentProfileMapper.toDto(updatedProfile);
    }

    @Transactional
    public void deleteProfile(Long id) {
        StudentProfile profile = studentProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Профиль ученика с id=" + id + " не найден"));

        Student student = profile.getStudent();
        if (student != null) {
            student.setProfile(null);
        }
        studentProfileRepository.delete(profile);
    }
}
