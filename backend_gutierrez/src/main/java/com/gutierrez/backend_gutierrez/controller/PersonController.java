package com.gutierrez.backend_gutierrez.controller;

import com.gutierrez.backend_gutierrez.dto.ApiResponse;
import com.gutierrez.backend_gutierrez.dto.PersonDto;
import com.gutierrez.backend_gutierrez.service.PersonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Personas", description = "CRUD de personas")
public class PersonController {

    private final PersonService personService;

    @GetMapping
    @Operation(summary = "Listar todas las personas")
    public ResponseEntity<ApiResponse<PersonDto>> getAll() {
        List<PersonDto> persons = personService.findAll();
        return ResponseEntity.ok(new ApiResponse<>(true, "Consulta exitosa", persons));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener persona por ID")
    public ResponseEntity<ApiResponse<PersonDto>> getById(@PathVariable Integer id) {
        PersonDto person = personService.findById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Persona encontrada", Collections.singletonList(person)));
    }

    @PostMapping
    @Operation(summary = "Crear persona")
    public ResponseEntity<ApiResponse<PersonDto>> create(@RequestBody PersonDto personDto) {
        PersonDto saved = personService.save(personDto);
        return ResponseEntity.ok(new ApiResponse<>(true, "Persona creada exitosamente", Collections.singletonList(saved)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar persona")
    public ResponseEntity<ApiResponse<PersonDto>> update(@PathVariable Integer id, @RequestBody PersonDto personDto) {
        PersonDto updated = personService.update(id, personDto);
        return ResponseEntity.ok(new ApiResponse<>(true, "Persona actualizada exitosamente", Collections.singletonList(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar persona")
    public ResponseEntity<ApiResponse<PersonDto>> delete(@PathVariable Integer id) {
        personService.deleteById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Persona eliminada exitosamente", null));
    }
}
