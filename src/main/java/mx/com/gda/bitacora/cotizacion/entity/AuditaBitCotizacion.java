package mx.com.gda.bitacora.cotizacion.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "a_audita_bit_cotizacion", schema = "bitacora")
public class AuditaBitCotizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "kbitcotizacion")
    private Long kbitcotizacion;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "sfiltros")
    private String sfiltros;

    @Column(name = "sreporteejecutado")
    private String sreporteejecutado;

    @Column(name = "dregistro")
    private Date dregistro;
}
