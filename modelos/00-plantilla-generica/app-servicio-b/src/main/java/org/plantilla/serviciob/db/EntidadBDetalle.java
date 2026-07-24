package org.plantilla.serviciob.db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

// Entidad hija (detalle) que pertenece a EntidadB via @ManyToOne

@Entity
@Table(name = "entidad_b_detalles")
@Getter
@Setter
@ToString
public class EntidadBDetalle extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "entidad_b_id", nullable = false)
    @ToString.Exclude
    private EntidadB entidadB;

    @Column(nullable = false)
    private String detalle;

    private BigDecimal valor;
}
