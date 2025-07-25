
package mx.com.gda.bitacora.cotizacion.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "a_t_orden_examen_sucursal_cotizacion")
@Data
public class OrdenExamenSucursalCotizacion {

    @Id
    private Long akordenexamensucursalcotizacion;
    private Long kordenexamensucursalcotizacion;
    private Long kordensucursalcotizacion;
    private Integer cexamen;
    private String sexamen;
    private BigDecimal msubtotal;
    private BigDecimal mdescuentopromocion;
    private BigDecimal mdescuentoempresa;
    private BigDecimal mdescuentomedico;
    private BigDecimal mfacturaempresa;
    private BigDecimal mpagopaciente;
    private BigDecimal miva;
    private BigDecimal mtotal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private TurbineUser usuario;
    private Integer cestadoregistro;
    private Date dregistro;
    private Integer cconvenio;
    private String smotivocancelacion;
    private Integer cperfil;
    private Integer uvolumenexamen;
    private Date dregistrobitacora;
}
