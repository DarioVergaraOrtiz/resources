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
public class ReporteProveedorDto {
    private Integer proveedorId;
    private String ruc;
    private String nombreEmpresa;
    private Integer totalItems;
    private BigDecimal valorTotalInventario;
    private List<ItemInventarioDto> items;
}
