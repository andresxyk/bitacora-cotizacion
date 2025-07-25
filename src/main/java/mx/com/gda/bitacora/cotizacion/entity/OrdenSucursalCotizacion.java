package mx.com.gda.bitacora.cotizacion.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "a_t_orden_sucursal_cotizacion")
@Data
public class OrdenSucursalCotizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long akordensucursalcotizacion;

    private Long kordensucursalcotizacion;
    private Long kordensucursal;
    private Integer cmarca;
    private String ssucursal;
    private Long csucursal;
    private Long kpaciente;
    private Long cmedico;
    private String smedico;

    private BigDecimal msubtotal;
    private BigDecimal mdescuentopromocion;
    private BigDecimal mdescuentoempresa;
    private BigDecimal mdescuentomedico;
    private BigDecimal mfacturaempresa;
    private BigDecimal mpagopaciente;
    private BigDecimal miva;
    private Integer piva;
    private BigDecimal mtotal;

    private Integer cestadoregistro;
    private Date dregistro;

    private String sobservacion;
    private Integer cconvenio;
    private Integer csucursaldestino;

    @Column(name = "smensajesantander")
    private String smensajesantander;

    private Date dregistrobitacora;

    // Relaciones con TurbineUser
    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private TurbineUser usuarioRegistro;

    @ManyToOne
    @JoinColumn(name = "user_id_change", referencedColumnName = "user_id", insertable = false, updatable = false)
    private TurbineUser usuarioCambio;
}
