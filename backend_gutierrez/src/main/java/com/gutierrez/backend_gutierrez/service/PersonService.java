package com.gutierrez.backend_gutierrez.service;

import com.gutierrez.backend_gutierrez.dto.PersonDto;
import com.gutierrez.backend_gutierrez.exception.ResourceNotFoundException;
import com.gutierrez.backend_gutierrez.mapper.PersonMapper;
import com.gutierrez.backend_gutierrez.model.Person;
import com.gutierrez.backend_gutierrez.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;
    private final PersonMapper personMapper;

    public List<PersonDto> findAll() {
        return personMapper.toDtoList(personRepository.findAll());
    }

    public PersonDto findById(Integer id) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada con id: " + id));
        return personMapper.toDto(person);
    }

    public PersonDto save(PersonDto personDto) {
        Person person = personMapper.toEntity(personDto);
        Person saved = personRepository.save(person);
        return personMapper.toDto(saved);
    }

    public PersonDto update(Integer id, PersonDto personDto) {
        Person existing = personRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Persona no encontrada con id: " + id));
        personMapper.updateEntityFromDto(personDto, existing);
        existing.setId(id);
        Person updated = personRepository.save(existing);
        return personMapper.toDto(updated);
    }

    public void deleteById(Integer id) {
        if (!personRepository.existsById(id)) {
            throw new ResourceNotFoundException("Persona no encontrada con id: " + id);
        }
        personRepository.deleteById(id);
    }
}
