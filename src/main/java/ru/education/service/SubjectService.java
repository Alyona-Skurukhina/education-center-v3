package ru.education.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.education.dto.request.SubjectRequestDto;
import ru.education.dto.response.SubjectResponseDto;
import ru.education.exception.BusinessLogicException;
import ru.education.exception.ResourceNotFoundException;
import ru.education.mapper.SubjectMapper;
import ru.education.model.Subject;
import ru.education.repository.SubjectRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    public List<SubjectResponseDto> getAllSubjects() {
        return subjectMapper.toDtoList(subjectRepository.findAll());
    }

    public List<SubjectResponseDto> getActiveSubjects() {
        return subjectMapper.toDtoList(subjectRepository.findByIsActiveTrue());
    }

    public SubjectResponseDto getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Предмет с id=" + id + " не найден"));
        return subjectMapper.toDto(subject);
    }

    public SubjectResponseDto getSubjectByName(String subjectName) {
        Subject subject = subjectRepository.findBySubjectName(subjectName)
                .orElseThrow(() -> new ResourceNotFoundException("Предмет с названием '" + subjectName + "' не найден"));
        return subjectMapper.toDto(subject);
    }

    @Transactional
    public SubjectResponseDto createSubject(SubjectRequestDto dto) {
        if (subjectRepository.existsBySubjectName(dto.getSubjectName())) {
            throw new BusinessLogicException("Предмет с названием '" + dto.getSubjectName() + "' уже существует");
        }
        validateAgeRange(dto.getMinAge(), dto.getMaxAge());

        Subject subject = subjectMapper.toEntity(dto);
        Subject savedSubject = subjectRepository.save(subject);
        return subjectMapper.toDto(savedSubject);
    }

    @Transactional
    public SubjectResponseDto updateSubject(Long id, SubjectRequestDto dto) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Предмет с id=" + id + " не найден"));

        if (!subject.getSubjectName().equals(dto.getSubjectName())
                && subjectRepository.existsBySubjectName(dto.getSubjectName())) {
            throw new BusinessLogicException("Предмет с названием '" + dto.getSubjectName() + "' уже существует");
        }
        validateAgeRange(dto.getMinAge(), dto.getMaxAge());

        subject.setSubjectName(dto.getSubjectName());
        subject.setDescription(dto.getDescription());
        subject.setExamType(dto.getExamType());
        subject.setIsActive(dto.getIsActive());
        subject.setMinAge(dto.getMinAge());
        subject.setMaxAge(dto.getMaxAge());

        Subject updatedSubject = subjectRepository.save(subject);
        return subjectMapper.toDto(updatedSubject);
    }

    @Transactional
    public void deleteSubject(Long id) {
        if (!subjectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Предмет с id=" + id + " не найден");
        }
        subjectRepository.deleteById(id);
    }

    private void validateAgeRange(Integer minAge, Integer maxAge) {
        if (minAge != null && maxAge != null && minAge > maxAge) {
            throw new BusinessLogicException("Минимальный возраст не может быть больше максимального");
        }
    }
}
