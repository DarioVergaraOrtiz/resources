package org.examen03.customers.db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "purchaseorder")
@Getter
@Setter
@ToString
public class PurchaseOrder extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    @JsonbTransient
    private Customer customer;

    private Integer status;

    private Integer total;

    @Column(name = "placedon")
    private LocalDateTime placedon;

    @Column(name = "deliveredon")
    private LocalDateTime deliveredon;

    private Integer version;

    @OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<LineItem> lineItems = new ArrayList<>();
}
