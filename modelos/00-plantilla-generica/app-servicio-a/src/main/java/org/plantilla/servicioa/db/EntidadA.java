package org.plantilla.servicioa.db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

// INSTRUCCIONES:
// 1. Cambiar nombre de clase y tabla
// 2. Agregar los campos que pida el enunciado
// 3. Si tiene relación con entidad del MISMO micro → usar @OneToMany/@ManyToOne
// 4. Si tiene relación con entidad de OTRO micro → solo guardar el ID (Integer otroId)

@Entity
@Table(name = "entidad_a")  // CAMBIAR: nombre de la tabla
@Getter
@Setter
@ToString
public class EntidadA extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String campo1;  // CAMBIAR: campos según enunciado

    @Column(nullable = false)
    private String campo2;

    // Si tiene relación 1:N con otra entidad del MISMO microservicio:
    // @OneToMany(mappedBy = "entidadA", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    // @ToString.Exclude
    // private List<EntidadHija> hijos;

    // Si tiene relación con entidad de OTRO microservicio:
    // @Column(name = "otro_id")
    // private Integer otroId;  // Solo el ID, NO @ManyToOne
}
