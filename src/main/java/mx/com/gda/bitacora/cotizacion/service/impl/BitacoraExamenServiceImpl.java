package mx.com.gda.bitacora.cotizacion.service.impl;

import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.gda.bitacora.cotizacion.dto.BitacoraExamenDTO;
import mx.com.gda.bitacora.cotizacion.entity.AuditaBitCotizacion;
import mx.com.gda.bitacora.cotizacion.repository.AuditaBitCotizacionRepository;
import mx.com.gda.bitacora.cotizacion.service.BitacoraExamenJdbcService;
import mx.com.gda.bitacora.cotizacion.service.BitacoraExamenService;

@Service
public class BitacoraExamenServiceImpl implements BitacoraExamenService {

	@Autowired
	BitacoraExamenJdbcService jdbcService;
	
	@Autowired
	AuditaBitCotizacionRepository repository;

	private static final Map<String, String> CAMPO_NOMBRE_MAP = Map.ofEntries(Map.entry("sexamen", "Nombre Examen"),
			Map.entry("kordenexamensucursalcotizacion","Cotizacion Examen"), 
			Map.entry("kordensucursalcotizacion","Cotizacion"), 
			Map.entry("cperfil","Perfil"), 
			Map.entry("kordensucursal","Consecutivo"), 
			Map.entry("smarcabi","Marca"), 
			Map.entry("ssucursal","Id Sucursal"), 
			Map.entry("csucursal","Sucursal"), 
			Map.entry("snombresucursal","Nombre Sucursal"), 
			Map.entry("kpaciente","Id Paciente"), 
			Map.entry("cmedico","Id Medico"), 
			Map.entry("smedico","Nombre Medico"), 
			Map.entry("msubtotal","Subtotal"), 
			Map.entry("mdescuentopromocion","Descuento Promocion"), 
			Map.entry("mdescuentoempresa","Descuento Empresa"), 
			Map.entry("mdescuentomedico","Descuento Medico"), 
			Map.entry("mfacturaempresa","Factura Empresa"), 
			Map.entry("mpagopaciente","Pago Paciente"), 
			Map.entry("miva","IVA"), 
			Map.entry("piva","Porcentaje IVA"), 
			Map.entry("mtotal","Total"), 
			Map.entry("user_id","Id Usuario"), 
			Map.entry("sname","Nombre Usuario"), 
			Map.entry("cestadoregistro","Id Estado"), 
			Map.entry("sestadoregistro","Estado"), 
			Map.entry("dregistro","Fecha Registro"), 
			Map.entry("sobservacion","Observacion"), 
			Map.entry("cconvenio","Convenio"), 
			Map.entry("user_id_change","user_id_change"), 
			Map.entry("csucursaldestino","Sucursal Destino"), 
			Map.entry("smensajesantander","Mensaje Santander"), 
			Map.entry("akordensucursalcotizacionhist","consecutivo historico"), 
			Map.entry("kordensucursalcotizacionhist","cotizacion"), 
			Map.entry("kordensucursalhist","consecutivo"), 
			Map.entry("cmarcahist","Id Marca"), 
			Map.entry("smarcabihist","Marca"), 
			Map.entry("ssucursalhist","Sucursal"), 
			Map.entry("snombresucursalhist","Nombre Sucursal"), 
			Map.entry("csucursalhist","Id Sucursal"), 
			Map.entry("kpacientehist","Id Paciente"), 
			Map.entry("cmedicohist","Id Medico"), 
			Map.entry("smedicohist","Medico"), 
			Map.entry("msubtotalhist","Subtotal"), 
			Map.entry("mdescuentopromocionhist","Descuento Promocion"), 
			Map.entry("mdescuentoempresahist","Descuento Empresa"), 
			Map.entry("mdescuentomedicohist","Descuento Medico"), 
			Map.entry("mfacturaempresahist","Factura Empresa"), 
			Map.entry("mpagopacientehist","Pago Paciente"), 
			Map.entry("mivahist","IVA"), 
			Map.entry("pivahist","Porcentaje IVA"), 
			Map.entry("mtotalhist","Total"), 
			Map.entry("user_idhist","user_idhist"), 
			Map.entry("snamehist","Nombre Usuario"), 
			Map.entry("cestadoregistrohist","Id Estado"), 
			Map.entry("sestadoregistrohist","Estado"), 
			Map.entry("dregistrohist","Fecha Registro"), 
			Map.entry("sobservacionhist","Observacion"), 
			Map.entry("cconveniohist","Convenio"), 
			Map.entry("user_id_changehist","user_idhist"), 
			Map.entry("csucursaldestinohist","Sucursal Destino"), 
			Map.entry("smensajesantanderhist","Mensaje Santander"), 
			Map.entry("dregistrobitacorahist","Fecha Registro Bitacora"), 
			Map.entry("estatus","Estatus"), 
			Map.entry("cexamen","Id Examen"), 
			Map.entry("smotivocancelacion","Motivo Cancelación"), 
			Map.entry("uvolumenexamen","Volumen Examen"), 
			Map.entry("cmarca", "Id Marca"));

	@Override
	public List<String[]> generarBitacoraExamenPorFecha(String fecha, String nombre, Integer cmarca, Long cotizacion, String userid, String accion) throws ParseException {
		List<String[]> rows = new ArrayList<>();
		List<BitacoraExamenDTO> historicos = new ArrayList<>();
		
		if(!fecha.equals("") && !fecha.equals("null")) {
		// Definir rangos de fecha
			Date fechaIni = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(fecha + " 00:00:00");
			Date fechaFin = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(fecha + " 23:59:59");
			historicos = jdbcService.obtenerBitacoraExamen(nombre, fechaIni, fechaFin, cmarca, cotizacion);
		} else
			historicos = jdbcService.obtenerBitacoraExamen(nombre, null, null, cmarca, cotizacion);
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");


		SimpleDateFormat dfFecha = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat dfHora = new SimpleDateFormat("HH:mm:ss");
		
		List<String> camposExcluidos = List.of(
			    "userId", 
			    "estatus", 
			    "snombre", 
			    "sapellidopaterno", 
			    "sapellidomaterno",
			    "kordenexamensucursalcotizacion",
			    "firstName",
			    "lastName"
			);

		for (BitacoraExamenDTO historico : historicos) {
			String fechaCap = historico.getDregistro() != null ? dfFecha.format(historico.getDregistro()) : "";
			String horaCap = historico.getDregistro() != null ? dfHora.format(historico.getDregistro()) : "";
			String fechaMod = historico.getDregistrobitacoraHist() != null ? dfFecha.format(historico.getDregistrobitacoraHist()) : "";
			String horaMod = historico.getDregistrobitacoraHist() != null ? dfHora.format(historico.getDregistrobitacoraHist()) : "";
			Integer cnt = 0;
			for (Field field : BitacoraExamenDTO.class.getDeclaredFields()) {
                try {
	                    field.setAccessible(true);
	                    if (!camposExcluidos.contains(field.getName()) && !field.getName().contains("Hist")) {
		                    Object valActual = field.get(historico);
		                    if(valActual == null)
		                    	valActual = "";
		                    Field fieldHist = BitacoraExamenDTO.class.getDeclaredField(field.getName() + "Hist");
		                    fieldHist.setAccessible(true);
		                    Object valAntiguo = fieldHist.get(historico);
		                    if(valAntiguo == null)
		                    	valAntiguo = "";
		                    
		                    if(field.getName().contains("dregistro") && (valAntiguo instanceof Date || valActual instanceof Date)) {
								if(valAntiguo != null && !valAntiguo.equals(""))
									valAntiguo = formato.format((Date)valAntiguo);
								if(valActual != null && !valActual.equals(""))
									valActual = formato.format((Date)valActual);
							}
		                    String status= historico.getEstatus();
		                    
		                    if( !valActual.equals(valAntiguo)) {
		                    	if(valActual != null && !valActual.equals("") && valAntiguo != null && !valAntiguo.equals("") )
		                    		status = "MODIFICACIÓN";
		                    	if(cnt < 1 && field.getName().contains("dregistro"))
		                    		status = "CONSULTA";
		                    	
								String campoLegible = CAMPO_NOMBRE_MAP.getOrDefault(field.getName(), field.getName());
								rows.add(new String[] { 
									String.valueOf(historico.getKordensucursalcotizacion() != null ? historico.getKordensucursalcotizacion() : historico.getKordensucursalcotizacionHist()), // Cotización
									obtenerNombreMarca(cmarca), // Marca
									historico.getSexamen() != null ? historico.getSexamen() : historico.getSexamenHist(),
									!fechaCap.equals("")  ? fechaCap : fechaMod, 
									!horaCap.equals("") ? horaCap : horaMod, // Fecha/Hora Modificación
									String.valueOf(!historico.getUserId().equals("0") ? historico.getUserId() :  historico.getUserIdHist()), 
									String.valueOf(!historico.getFirstName().equals("") ? historico.getFirstName() + " " + historico.getLastName() : historico.getFirstNameHist() + " " + historico.getLastNameHist() ), // Usuario/Nom Modificador
									campoLegible, 
									valActual != null ? valActual.toString() : "", 
									valAntiguo != null ? valAntiguo.toString() : "", // Campo, Nuevo, Anterior (sin comparación)
									(historico.getSnombre()+" "+ historico.getSapellidopaterno() +" " + historico.getSapellidomaterno()),
									status//historico.getEstatus()
								});
								cnt++;
		                    }
	                    }
                } catch (Exception e) {
                    rows.add(new String[]{
                        String.valueOf(historico.getKordensucursalcotizacion()),
                        " " ,
                        "", "", "", "", "", "", "", "",
                        field.getName(), "ERROR", e.getMessage()
                    });
                }
			}
                
		}

		AuditaBitCotizacion auditaBitCotizacion = new AuditaBitCotizacion();
		auditaBitCotizacion.setDregistro(new Date());
		auditaBitCotizacion.setSfiltros("{\"fecha\": \"" + fecha + ",\"cmarca\":\"" + cmarca + ",\"cotizacion\":\""+cotizacion+",\"nombre\":\""+nombre+"\",\"accion\":\""+accion+"\"}");
		auditaBitCotizacion.setSreporteejecutado("orden_examen_sucursal_cotizacion");
		auditaBitCotizacion.setUserId(Long.valueOf(userid));
		repository.save(auditaBitCotizacion);
		return rows;
	}
	
	@Override
	 public String obtenerNombreMarca(int cmarca) {
	        return switch (cmarca) {
	            case 1 -> "Olab";
	            case 4 -> "Azteca";
	            case 5 -> "SwissLab";
	            case 7 -> "Jenner Prado";
	            case 8 -> "Jenner Lean";
	            case 9 -> "Jenner Azteca";
	            case 15 -> "Liacsa";
	            case 17 -> "Diagnostix";
	            case 19 -> "FamilyLabs Norte";
	            case 21 -> "Asesores del Sur";
	            case 20 -> "Exakta";
	            case 16 -> "Moreira";
	            case 22 -> "Polab";
	            case 25 -> "Biomedica de Referencia";
	            case 26 -> "Promedic";
	            default -> "Desconocida";
	        };
	    }

}
