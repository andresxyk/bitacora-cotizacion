package mx.com.gda.bitacora.cotizacion.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "c_examen", schema = "web2lablis")
@Data
public class Examen {

    @Id
    @Column(name = "cexamen")
    private Long id;

    @Column(name = "sexamen")
    private String sexamen;

}
