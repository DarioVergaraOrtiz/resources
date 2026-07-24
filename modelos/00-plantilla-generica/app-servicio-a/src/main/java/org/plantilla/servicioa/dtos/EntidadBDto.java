package org.plantilla.servicioa.dtos;

import lombok.*;

import java.math.BigDecimal;

// DTO que representa lo que devuelve el OTRO microservicio
// CAMBIAR: los campos según lo que devuelva el otro servicio

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntidadBDto {
    private Integer id;
    private Integer entidadAId;
    private String descripcion;
    private BigDecimal monto;
}
