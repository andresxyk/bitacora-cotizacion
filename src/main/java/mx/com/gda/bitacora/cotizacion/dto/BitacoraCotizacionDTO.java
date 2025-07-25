package mx.com.gda.bitacora.cotizacion.dto;

import java.util.Date;

import lombok.Data;

@Data
public class BitacoraCotizacionDTO {

    private String kordensucursalcotizacion;
    private String kordensucursal;
    private String cmarca;
    private String smarcabi;
    private String ssucursal;
    private String csucursal;
    private String snombresucursal;
    private String kpaciente;
    private String cmedico;
    private String smedico;
    private String msubtotal;
    private String mdescuentopromocion;
    private String mdescuentoempresa;
    private String mdescuentomedico;
    private String mfacturaempresa;
    private String mpagopaciente;
    private String miva;
    private String piva;
    private String mtotal;
    private String userId;
    private String sname;
    private String cestadoregistro;
    private String sestadoregistro;
    private Date dregistro;
    private String sobservacion;
    private String cconvenio;
    private String userIdChange;
    private String csucursaldestino;
    private String smensajesantander;

    // Histórico
    private String akordensucursalcotizacionHist;
    private String kordensucursalcotizacionHist;
    private String kordensucursalHist;
    private String cmarcaHist;
    private String smarcabiHist;
    private String ssucursalHist;
    private String snombresucursalHist;
    private String csucursalHist;
    private String kpacienteHist;
    private String cmedicoHist;
    private String smedicoHist;
    private String msubtotalHist;
    private String mdescuentopromocionHist;
    private String mdescuentoempresaHist;
    private String mdescuentomedicoHist;
    private String mfacturaempresaHist;
    private String mpagopacienteHist;
    private String mivaHist;
    private String pivaHist;
    private String mtotalHist;
    private String userIdHist;
    private String snameHist;
    private String cestadoregistroHist;
    private String sestadoregistroHist;
    private Date dregistroHist;
    private String sobservacionHist;
    private String cconvenioHist;
    private String userIdChangeHist;
    private String csucursaldestinoHist;
    private String smensajesantanderHist;
    private Date dregistrobitacoraHist;

    // Otros
    private String estatus;
    private String spaciente;
    private String spacienteHist;
}
