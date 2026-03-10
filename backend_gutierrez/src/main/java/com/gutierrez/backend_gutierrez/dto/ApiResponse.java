package com.gutierrez.backend_gutierrez.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Estructura estandar de respuesta de la API")
public class ApiResponse<T> {

    @Schema(description = "Estado de la operacion", example = "true")
    private boolean status;

    @Schema(description = "Mensaje descriptivo del resultado", example = "Consulta exitosa")
    private String msg;

    @Schema(description = "Datos retornados por la consulta")
    private List<T> data;
}
