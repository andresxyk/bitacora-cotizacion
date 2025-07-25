
package mx.com.gda.bitacora.cotizacion.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "t_orden_examen_sucursal_cotizacion")
@Data
public class OrdenExamenSucursalCotizacionActual {

    @Id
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
    private Long user_id;
    private Integer cestadoregistro;
    private Date dregistro;
    private Integer cconvenio;
    private String smotivocancelacion;
    private Integer cperfil;
    private Integer uvolumenexamen;
}
