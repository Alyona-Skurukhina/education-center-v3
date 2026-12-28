package ru.education.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.education.dto.request.ParentRequestDto;
import ru.education.dto.response.ParentResponseDto;
import ru.education.exception.BusinessLogicException;
import ru.education.exception.ResourceNotFoundException;
import ru.education.mapper.ParentMapper;
import ru.education.model.Parent;
import ru.education.repository.ParentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ParentService {

    private final ParentRepository parentRepository;
    private final ParentMapper parentMapper;

    public List<ParentResponseDto> getAllParents() {
        return parentMapper.toDtoList(parentRepository.findAll());
    }

    public ParentResponseDto getParentById(Long id) {
        Parent parent = parentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Родитель с id=" + id + " не найден"));
        return parentMapper.toDto(parent);
    }

    public ParentResponseDto getParentByPhone(String phone) {
        Parent parent = parentRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Родитель с телефоном '" + phone + "' не найден"));
        return parentMapper.toDto(parent);
    }

    public List<ParentResponseDto> getParentsByLastName(String lastName) {
        return parentMapper.toDtoList(parentRepository.findByLastNameIgnoreCase(lastName));
    }

    @Transactional
    public ParentResponseDto createParent(ParentRequestDto dto) {
        if (parentRepository.existsByPhone(dto.getPhone())) {
            throw new BusinessLogicException("Родитель с телефоном '" + dto.getPhone() + "' уже зарегистрирован");
        }

        Parent parent = parentMapper.toEntity(dto);
        Parent savedParent = parentRepository.save(parent);
        return parentMapper.toDto(savedParent);
    }

    @Transactional
    public ParentResponseDto updateParent(Long id, ParentRequestDto dto) {
        Parent parent = parentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Родитель с id=" + id + " не найден"));

        if (!parent.getPhone().equals(dto.getPhone())
                && parentRepository.existsByPhone(dto.getPhone())) {
            throw new BusinessLogicException("Родитель с телефоном '" + dto.getPhone() + "' уже зарегистрирован");
        }

        parent.setFirstName(dto.getFirstName());
        parent.setLastName(dto.getLastName());
        parent.setPatronymic(dto.getPatronymic());
        parent.setPhone(dto.getPhone());

        Parent updatedParent = parentRepository.save(parent);
        return parentMapper.toDto(updatedParent);
    }

    @Transactional
    public void deleteParent(Long id) {
        Parent parent = parentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Родитель с id=" + id + " не найден"));

        if (!parent.getStudents().isEmpty()) {
            throw new BusinessLogicException("Нельзя удалить родителя, пока к нему привязаны ученики");
        }
        parentRepository.delete(parent);
    }
}
