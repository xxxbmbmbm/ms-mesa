package com.pub.mesa.dto;

import jakarta.validation.constraints.*;
import lombok.*;

public class MesaDTO {

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Request {

        @NotNull(message = "El número de mesa es obligatorio")
        @Min(value = 1, message = "El número de mesa debe ser mayor a 0")
        private Integer numeroMesa;

        @NotNull(message = "La capacidad es obligatoria")
        @Min(value = 1, message = "La capacidad debe ser al menos 1")
        private Integer capacidad;

        @NotBlank(message = "El estado es obligatorio")
        @Pattern(regexp = "DISPONIBLE|OCUPADA|RESERVADA|MANTENIMIENTO",
                 message = "Estado debe ser: DISPONIBLE, OCUPADA, RESERVADA o MANTENIMIENTO")
        private String estado;

        private String ubicacion;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private Long idMesa;
        private Integer numeroMesa;
        private Integer capacidad;
        private String estado;
        private String ubicacion;
    }
}
