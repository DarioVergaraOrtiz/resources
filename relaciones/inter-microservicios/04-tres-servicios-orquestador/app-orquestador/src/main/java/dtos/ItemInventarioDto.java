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
public class ItemInventarioDto {
    private Integer id;
    private String codigoProducto;
    private Integer proveedorId;
    private Integer stock;
    private BigDecimal precio;
}
