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
public class PrestamoDto {
    private Integer id;
    private BigDecimal montoTotal;
    private BigDecimal tasaInteres;
    private Integer clienteId;
    private List<PagoDto> pagos;
}
