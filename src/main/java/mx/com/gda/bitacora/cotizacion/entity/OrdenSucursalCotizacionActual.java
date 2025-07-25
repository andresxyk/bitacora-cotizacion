
package mx.com.gda.bitacora.cotizacion.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "t_orden_sucursal_cotizacion")
@Data
public class OrdenSucursalCotizacionActual {

    @Id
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
    private Long user_id;
    private Integer cestadoregistro;
    private Date dregistro;
    private String sobservacion;
    private Integer cconvenio;
}
