package org.plantilla.serviciob.db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

// INSTRUCCIONES:
// 1. Cambiar nombre de clase y tabla
// 2. Agregar los campos que pida el enunciado

@Entity
@Table(name = "entidad_b")  // CAMBIAR
@Getter
@Setter
@ToString
public class EntidadB extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // FK lógica hacia entidad del otro microservicio
    @Column(name = "entidad_a_id", nullable = false)
    private Integer entidadAId;

    @Column(nullable = false)
    private String descripcion;

    @Column(nullable = false)
    private BigDecimal monto;

    // Relación 1:N con entidad hija del MISMO micro
    @OneToMany(mappedBy = "entidadB", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<EntidadBDetalle> detalles;
}
