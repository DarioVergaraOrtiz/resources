package org.examen01.prestamos.db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prestamos")
@Getter
@Setter
@ToString
public class Prestamo extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "monto_total")
    private BigDecimal montoTotal;

    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;

    @Column(name = "cliente_id")
    private Integer clienteId;

    @OneToMany(mappedBy = "prestamo", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Pago> pagos = new ArrayList<>();
}
