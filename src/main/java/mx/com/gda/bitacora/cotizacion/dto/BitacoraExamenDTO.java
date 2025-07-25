/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.dto;


import java.util.Date;

import lombok.Data;

@Data
public class BitacoraExamenDTO {

    // Actual
    private String kordenexamensucursalcotizacion;
    private String kordensucursalcotizacion;
    private String cexamen;
    private String sexamen;
    private String msubtotal;
    private String mdescuentopromocion;
    private String mdescuentoempresa;
    private String mdescuentomedico;
    private String mfacturaempresa;
    private String mpagopaciente;
    private String miva;
    private String mtotal;
    private String userId;
    private String firstName;
    private String lastName;
    private String cestadoregistro;
    private Date dregistro;
    private String cconvenio;
    private String smotivocancelacion;
    private String cperfil;
    private String uvolumenexamen;

    // Histórico
    private String akordenexamensucursalcotizacionHist;
    private String kordenexamensucursalcotizacionHist;
    private String kordensucursalcotizacionHist;
    private String cexamenHist;
    private String sexamenHist;
    private String msubtotalHist;
    private String mdescuentopromocionHist;
    private String mdescuentoempresaHist;
    private String mdescuentomedicoHist;
    private String mfacturaempresaHist;
    private String mpagopacienteHist;
    private String mivaHist;
    private String mtotalHist;
    private String userIdHist;
    private String firstNameHist;
    private String lastNameHist;
    private String cestadoregistroHist;
    private Date dregistroHist;
    private String cconvenioHist;
    private String smotivocancelacionHist;
    private String cperfilHist;
    private String uvolumenexamenHist;
    private Date dregistrobitacoraHist;

    // Paciente
    private String snombre;
    private String sapellidopaterno;
    private String sapellidomaterno;

    // Marca y estatus
    private String cmarca;
    private String cmarcaHist;
    private String smarcabi;
    private String smarcabiHist;
    private String sestadoregistro;
    private String sestadoregistroHist;
    private String estatus;
}
