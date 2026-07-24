package org.examen01.clientes.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientePrestamosResumenDto {
    private Integer clienteId;
    private String cedula;
    private String email;
    private BigDecimal montoTotalPrestamos;
    private List<PrestamoDto> prestamos;
}
