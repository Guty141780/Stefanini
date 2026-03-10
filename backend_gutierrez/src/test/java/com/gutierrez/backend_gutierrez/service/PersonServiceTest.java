package com.gutierrez.backend_gutierrez.service;

import com.gutierrez.backend_gutierrez.dto.PersonDto;
import com.gutierrez.backend_gutierrez.exception.ResourceNotFoundException;
import com.gutierrez.backend_gutierrez.mapper.PersonMapper;
import com.gutierrez.backend_gutierrez.model.Person;
import com.gutierrez.backend_gutierrez.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @Mock
    private PersonMapper personMapper;

    @InjectMocks
    private PersonService personService;

    private Person person;
    private PersonDto personDto;

    @BeforeEach
    void setUp() {
        person = new Person(1, "Juan", "Perez", LocalDate.of(1990, 5, 15), "Desarrollador", 25000.00);
        personDto = new PersonDto(1, "Juan", "Perez", LocalDate.of(1990, 5, 15), "Desarrollador", 25000.00);
    }

    @Test
    void findAll_debeRetornarListaPersonDto() {
        Person person2 = new Person(2, "Maria", "Lopez", LocalDate.of(1985, 8, 22), "Analista", 30000.00);
        PersonDto personDto2 = new PersonDto(2, "Maria", "Lopez", LocalDate.of(1985, 8, 22), "Analista", 30000.00);
        List<Person> persons = Arrays.asList(person, person2);
        List<PersonDto> personDtos = Arrays.asList(personDto, personDto2);

        when(personRepository.findAll()).thenReturn(persons);
        when(personMapper.toDtoList(persons)).thenReturn(personDtos);

        List<PersonDto> resultado = personService.findAll();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombre());
        assertEquals("Maria", resultado.get(1).getNombre());
        verify(personRepository, times(1)).findAll();
        verify(personMapper, times(1)).toDtoList(persons);
    }

    @Test
    void findAll_debeRetornarListaVacia() {
        when(personRepository.findAll()).thenReturn(List.of());
        when(personMapper.toDtoList(List.of())).thenReturn(List.of());

        List<PersonDto> resultado = personService.findAll();

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(personRepository, times(1)).findAll();
    }

    @Test
    void findById_debeRetornarPersonDto() {
        when(personRepository.findById(1)).thenReturn(Optional.of(person));
        when(personMapper.toDto(person)).thenReturn(personDto);

        PersonDto resultado = personService.findById(1);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals("Juan", resultado.getNombre());
        assertEquals("Perez", resultado.getApellido());
        verify(personRepository, times(1)).findById(1);
        verify(personMapper, times(1)).toDto(person);
    }

    @Test
    void findById_debeLanzarExcepcion() {
        when(personRepository.findById(99)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> personService.findById(99)
        );

        assertEquals("Persona no encontrada con id: 99", exception.getMessage());
        verify(personRepository, times(1)).findById(99);
        verify(personMapper, never()).toDto(any());
    }

    @Test
    void save_debeGuardarYRetornarPersonDto() {
        PersonDto inputDto = new PersonDto(null, "Carlos", "Garcia", LocalDate.of(1992, 12, 1), "Tester", 20000.00);
        Person entitySinId = new Person(null, "Carlos", "Garcia", LocalDate.of(1992, 12, 1), "Tester", 20000.00);
        Person entityGuardada = new Person(3, "Carlos", "Garcia", LocalDate.of(1992, 12, 1), "Tester", 20000.00);
        PersonDto outputDto = new PersonDto(3, "Carlos", "Garcia", LocalDate.of(1992, 12, 1), "Tester", 20000.00);

        when(personMapper.toEntity(inputDto)).thenReturn(entitySinId);
        when(personRepository.save(entitySinId)).thenReturn(entityGuardada);
        when(personMapper.toDto(entityGuardada)).thenReturn(outputDto);

        PersonDto resultado = personService.save(inputDto);

        assertNotNull(resultado);
        assertEquals(3, resultado.getId());
        assertEquals("Carlos", resultado.getNombre());
        verify(personMapper, times(1)).toEntity(inputDto);
        verify(personRepository, times(1)).save(entitySinId);
        verify(personMapper, times(1)).toDto(entityGuardada);
    }

    @Test
    void update_debeActualizarYRetornarPersonDto() {
        PersonDto updateDto = new PersonDto(null, "Juan Carlos", "Perez", LocalDate.of(1990, 5, 15), "Senior Dev", 35000.00);
        Person updatedEntity = new Person(1, "Juan Carlos", "Perez", LocalDate.of(1990, 5, 15), "Senior Dev", 35000.00);
        PersonDto outputDto = new PersonDto(1, "Juan Carlos", "Perez", LocalDate.of(1990, 5, 15), "Senior Dev", 35000.00);

        when(personRepository.findById(1)).thenReturn(Optional.of(person));
        doNothing().when(personMapper).updateEntityFromDto(updateDto, person);
        when(personRepository.save(person)).thenReturn(updatedEntity);
        when(personMapper.toDto(updatedEntity)).thenReturn(outputDto);

        PersonDto resultado = personService.update(1, updateDto);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId());
        assertEquals("Juan Carlos", resultado.getNombre());
        assertEquals("Senior Dev", resultado.getPuesto());
        verify(personRepository, times(1)).findById(1);
        verify(personMapper, times(1)).updateEntityFromDto(updateDto, person);
        verify(personRepository, times(1)).save(person);
    }

    @Test
    void update_debeLanzarExcepcion() {
        PersonDto updateDto = new PersonDto(null, "Test", "Test", LocalDate.now(), "Test", 10000.00);

        when(personRepository.findById(99)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> personService.update(99, updateDto)
        );

        assertEquals("Persona no encontrada con id: 99", exception.getMessage());
        verify(personRepository, times(1)).findById(99);
        verify(personRepository, never()).save(any());
    }

    @Test
    void deleteById_debeEliminar() {
        when(personRepository.existsById(1)).thenReturn(true);
        doNothing().when(personRepository).deleteById(1);

        assertDoesNotThrow(() -> personService.deleteById(1));

        verify(personRepository, times(1)).existsById(1);
        verify(personRepository, times(1)).deleteById(1);
    }

    @Test
    void deleteById_debeLanzarExcepcion() {
        when(personRepository.existsById(99)).thenReturn(false);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> personService.deleteById(99)
        );

        assertEquals("Persona no encontrada con id: 99", exception.getMessage());
        verify(personRepository, times(1)).existsById(99);
        verify(personRepository, never()).deleteById(anyInt());
    }
}
