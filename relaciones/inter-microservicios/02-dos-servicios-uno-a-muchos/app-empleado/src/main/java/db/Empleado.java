package db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "empleados")
@Getter
@Setter
@ToString
public class Empleado extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "departamento_id", nullable = false)
    private Integer departamentoId;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private BigDecimal sueldo;
}
