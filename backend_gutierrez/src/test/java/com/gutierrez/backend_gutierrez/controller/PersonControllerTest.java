package com.gutierrez.backend_gutierrez.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.gutierrez.backend_gutierrez.dto.PersonDto;
import com.gutierrez.backend_gutierrez.exception.GlobalExceptionHandler;
import com.gutierrez.backend_gutierrez.exception.ResourceNotFoundException;
import com.gutierrez.backend_gutierrez.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class PersonControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PersonService personService;

    @InjectMocks
    private PersonController personController;

    private ObjectMapper objectMapper;
    private PersonDto personDto1;
    private PersonDto personDto2;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(personController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        personDto1 = new PersonDto(1, "Juan", "Perez", LocalDate.of(1990, 5, 15), "Desarrollador", 25000.00);
        personDto2 = new PersonDto(2, "Maria", "Lopez", LocalDate.of(1985, 8, 22), "Analista", 30000.00);
    }

    @Test
    void getAll_debeRetornarListaPersonas() throws Exception {
        List<PersonDto> personas = Arrays.asList(personDto1, personDto2);
        when(personService.findAll()).thenReturn(personas);

        mockMvc.perform(get("/api/persons"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.msg", is("Consulta exitosa")))
                .andExpect(jsonPath("$.data", hasSize(2)))
                .andExpect(jsonPath("$.data[0].nombre", is("Juan")))
                .andExpect(jsonPath("$.data[1].nombre", is("Maria")));

        verify(personService, times(1)).findAll();
    }

    @Test
    void getAll_debeRetornarListaVacia() throws Exception {
        when(personService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/persons"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.msg", is("Consulta exitosa")))
                .andExpect(jsonPath("$.data", hasSize(0)));

        verify(personService, times(1)).findAll();
    }

    @Test
    void getById_debeRetornarPersona() throws Exception {
        when(personService.findById(1)).thenReturn(personDto1);

        mockMvc.perform(get("/api/persons/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.msg", is("Persona encontrada")))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].id", is(1)))
                .andExpect(jsonPath("$.data[0].nombre", is("Juan")))
                .andExpect(jsonPath("$.data[0].apellido", is("Perez")));

        verify(personService, times(1)).findById(1);
    }

    @Test
    void getById_debeRetornar404() throws Exception {
        when(personService.findById(99)).thenThrow(new ResourceNotFoundException("Persona no encontrada con id: 99"));

        mockMvc.perform(get("/api/persons/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(false)))
                .andExpect(jsonPath("$.msg", is("Persona no encontrada con id: 99")));

        verify(personService, times(1)).findById(99);
    }

    @Test
    void create_debeCrearPersona() throws Exception {
        PersonDto inputDto = new PersonDto(null, "Carlos", "Garcia", LocalDate.of(1992, 12, 1), "Tester", 20000.00);
        PersonDto savedDto = new PersonDto(3, "Carlos", "Garcia", LocalDate.of(1992, 12, 1), "Tester", 20000.00);

        when(personService.save(any(PersonDto.class))).thenReturn(savedDto);

        mockMvc.perform(post("/api/persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.msg", is("Persona creada exitosamente")))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].id", is(3)))
                .andExpect(jsonPath("$.data[0].nombre", is("Carlos")));

        verify(personService, times(1)).save(any(PersonDto.class));
    }

    @Test
    void create_debeRetornar400ConBodyInvalido() throws Exception {
        mockMvc.perform(post("/api/persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ invalid json }"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(false)));

        verify(personService, never()).save(any());
    }

    @Test
    void update_debeActualizarPersona() throws Exception {
        PersonDto updateDto = new PersonDto(null, "Juan Carlos", "Perez", LocalDate.of(1990, 5, 15), "Senior Dev", 35000.00);
        PersonDto updatedDto = new PersonDto(1, "Juan Carlos", "Perez", LocalDate.of(1990, 5, 15), "Senior Dev", 35000.00);

        when(personService.update(eq(1), any(PersonDto.class))).thenReturn(updatedDto);

        mockMvc.perform(put("/api/persons/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.msg", is("Persona actualizada exitosamente")))
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].nombre", is("Juan Carlos")))
                .andExpect(jsonPath("$.data[0].puesto", is("Senior Dev")));

        verify(personService, times(1)).update(eq(1), any(PersonDto.class));
    }

    @Test
    void update_debeRetornar404() throws Exception {
        PersonDto updateDto = new PersonDto(null, "Test", "Test", LocalDate.now(), "Test", 10000.00);

        when(personService.update(eq(99), any(PersonDto.class)))
                .thenThrow(new ResourceNotFoundException("Persona no encontrada con id: 99"));

        mockMvc.perform(put("/api/persons/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(false)))
                .andExpect(jsonPath("$.msg", is("Persona no encontrada con id: 99")));

        verify(personService, times(1)).update(eq(99), any(PersonDto.class));
    }

    @Test
    void delete_debeEliminarPersona() throws Exception {
        doNothing().when(personService).deleteById(1);

        mockMvc.perform(delete("/api/persons/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(true)))
                .andExpect(jsonPath("$.msg", is("Persona eliminada exitosamente")))
                .andExpect(jsonPath("$.data").doesNotExist());

        verify(personService, times(1)).deleteById(1);
    }

    @Test
    void delete_debeRetornar404() throws Exception {
        doThrow(new ResourceNotFoundException("Persona no encontrada con id: 99"))
                .when(personService).deleteById(99);

        mockMvc.perform(delete("/api/persons/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(false)))
                .andExpect(jsonPath("$.msg", is("Persona no encontrada con id: 99")));

        verify(personService, times(1)).deleteById(99);
    }
}
