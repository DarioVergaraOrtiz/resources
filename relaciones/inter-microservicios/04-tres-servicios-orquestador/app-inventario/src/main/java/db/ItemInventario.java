package db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "items_inventario")
@Getter
@Setter
@ToString
public class ItemInventario extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_producto", nullable = false)
    private String codigoProducto;

    @Column(name = "proveedor_id", nullable = false)
    private Integer proveedorId;

    private Integer stock;
    private BigDecimal precio;
}
