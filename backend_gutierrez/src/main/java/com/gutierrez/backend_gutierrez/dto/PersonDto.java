package com.gutierrez.backend_gutierrez.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO de persona")
public class PersonDto {

    @Schema(description = "ID unico de la persona", example = "1")
    private Integer id;

    @Schema(description = "Nombre de la persona", example = "Juan")
    private String nombre;

    @Schema(description = "Apellido de la persona", example = "Perez")
    private String apellido;

    @Schema(description = "Fecha de nacimiento", example = "1990-05-15")
    private LocalDate fechaNacimiento;

    @Schema(description = "Puesto de trabajo", example = "Desarrollador")
    private String puesto;

    @Schema(description = "Sueldo mensual", example = "25000.00")
    private Double sueldo;
}
