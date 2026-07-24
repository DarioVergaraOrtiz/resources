package dtos;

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
public class DepartamentoResumenDto {
    private Integer departamentoId;
    private String nombre;
    private BigDecimal totalSueldos;
    private List<EmpleadoDto> empleados;
}
