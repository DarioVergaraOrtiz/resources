package org.plantilla.servicioa.dtos;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

// DTO de respuesta ENRIQUECIDA: combina datos del micro actual + datos del otro micro
// CAMBIAR: campos según lo que necesites devolver al frontend

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntidadAResumenDto {
    private Integer entidadAId;
    private String campo1;
    private String campo2;
    private BigDecimal totalCalculado;         // Algún cálculo con datos del otro micro
    private List<EntidadBDto> entidadesB;      // Lista de datos del otro micro
}
