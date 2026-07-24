package dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmpleadoDto {
    private Integer id;
    private Integer departamentoId;
    private String nombre;
    private BigDecimal sueldo;
}
