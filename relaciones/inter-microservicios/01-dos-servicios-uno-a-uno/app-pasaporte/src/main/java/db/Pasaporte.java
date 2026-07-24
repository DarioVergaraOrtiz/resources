package db;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "pasaportes")
@Getter
@Setter
@ToString
public class Pasaporte extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "numero_pasaporte", nullable = false, unique = true)
    private String numeroPasaporte;

    @Column(name = "usuario_id", nullable = false, unique = true)
    private Integer usuarioId;
}
