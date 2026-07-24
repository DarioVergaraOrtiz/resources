package org.examen03.customers.db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "lineitem")
@Getter
@Setter
@ToString(exclude = "purchaseOrder")
public class LineItem extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @JsonbTransient
    private PurchaseOrder purchaseOrder;

    private Integer idx;

    @Column(name = "book_isbn", nullable = false)
    private String bookIsbn;

    private Integer quantity;
}
