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

import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;
import mx.com.gda.bitacora.cotizacion.entity.AuditaBitCotizacion;
import mx.com.gda.bitacora.cotizacion.repository.AuditaBitCotizacionRepository;
import mx.com.gda.bitacora.cotizacion.service.BitacoraCotizacionJdbcService;
import mx.com.gda.bitacora.cotizacion.service.BitacoraCotizacionService;

@Service
public class BitacoraCotizacionServiceImpl implements BitacoraCotizacionService {

	@Autowired
	BitacoraCotizacionJdbcService jdbcService;
	
	@Autowired
	AuditaBitCotizacionRepository repository;
	
	String fechaBusqueda;

	private static final Map<String, String> CAMPO_NOMBRE_MAP = Map.ofEntries(
			Map.entry("kordensucursalcotizacion","cotizacion"), 
			Map.entry("kordensucursal","consecutivo"), 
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
			Map.entry("sestadoregistroHist","Estado"), 
			Map.entry("dregistrohist","Fecha Registro"), 
			Map.entry("sobservacionhist","Observacion"), 
			Map.entry("cconveniohist","Convenio"), 
			Map.entry("user_id_changehist","user_idhist"), 
			Map.entry("csucursaldestinohist","Sucursal Destino"), 
			Map.entry("smensajesantanderhist","Mensaje Santander"), 
			Map.entry("dregistrobitacorahist","Fecha Registro Bitacora"), 
			Map.entry("estatus","Estatus"),
			Map.entry("userIdChange","ID Usuario"),
			Map.entry("spaciente","Paciente"),
			Map.entry("cmarca", "Id Marca"));

	@Override
	public List<BitacoraCotizacionDTO> obtenerPaginaCotizaciones(String fecha, Integer cmarca, Long cotizacion, String userid, String accion, String nombre) throws ParseException {
		// Definir rangos de fecha
		if(!fecha.equals("null")) {
			Date fechaIni = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(fecha + " 00:00:00");
			Date fechaFin = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(fecha + " 23:59:59");
			this.fechaBusqueda = fecha;
			return jdbcService.obtenerBitacoraCotizaciones(fechaIni, fechaFin, cmarca, cotizacion, nombre);
		} else 
			return jdbcService.obtenerBitacoraCotizaciones(null, null, cmarca, cotizacion, nombre);
		
	}

	@Override
	public List<String[]> generarBitacoraPorFecha(List<BitacoraCotizacionDTO> pagina, Integer cmarca, Long cotizacion, String userid, String accion, String nombre) {
		List<String[]> rows = new ArrayList<>();
		SimpleDateFormat dfFecha = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat dfHora = new SimpleDateFormat("HH:mm");
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		List<String> camposExcluidos = List.of(
			    "userId", 
			    "estatus", 
			    "snombre", 
			    "sapellidopaterno", 
			    "sapellidomaterno",
			    "userIdChange"
			);

		for (BitacoraCotizacionDTO antiguo : pagina) {
			

				for (Field field : BitacoraCotizacionDTO.class.getDeclaredFields()) {
					try {
						field.setAccessible(true);
						if (!camposExcluidos.contains(field.getName()) && !field.getName().contains("Hist")) {
							Object valActual = field.get(antiguo);
	
							Field fieldHist = BitacoraCotizacionDTO.class.getDeclaredField(field.getName() + "Hist");
		                    fieldHist.setAccessible(true);
		                    Object valAntiguo = fieldHist.get(antiguo);

							
							String fechaCap = antiguo.getDregistro() != null ? dfFecha.format(antiguo.getDregistro()) : "";
							String horaCap = antiguo.getDregistro() != null ? dfHora.format(antiguo.getDregistro()) : "";
							String fechaMod = antiguo.getDregistrobitacoraHist() != null ? dfFecha.format(antiguo.getDregistrobitacoraHist()) : "";
							String horaMod = antiguo.getDregistrobitacoraHist() != null ? dfHora.format(antiguo.getDregistrobitacoraHist()) : "";

							if(field.getName().contains("dregistro") && (valAntiguo instanceof Date || valActual instanceof Date)) {
								if(valAntiguo != null)
									valAntiguo = formato.format((Date)valAntiguo);
								if(valActual != null)
									valActual = formato.format((Date)valActual);
							}
							if(!valActual.equals(valAntiguo)) {
								String campoLegible = CAMPO_NOMBRE_MAP.getOrDefault(field.getName(), field.getName());
								rows.add(new String[] { 
										String.valueOf(antiguo.getKordensucursalcotizacion()),
										obtenerNombreMarca(cmarca), 
										fechaCap, 
										horaCap,
										String.valueOf(antiguo.getUserIdChange() != null ? antiguo.getUserIdChange() : ""), 
										String.valueOf(antiguo.getSname()),
										fechaMod, 
										horaMod,
										String.valueOf(antiguo.getUserIdChangeHist()),
										String.valueOf(antiguo.getSnameHist()),
										campoLegible,
										valActual != null ? valActual.toString() : "",
										valAntiguo != null ? valAntiguo.toString() : "" ,
										antiguo.getSpaciente(),
										antiguo.getEstatus()
										});
							}
							
						}

					} catch (Exception e) {
						rows.add(new String[] { String.valueOf(antiguo.getKordensucursalcotizacion()),
								"Marca " + cmarca, "", "", "", "", "", "", "", "", field.getName(), "ERROR", "ERROR" });
					}
				}
			}
		
		AuditaBitCotizacion auditaBitCotizacion = new AuditaBitCotizacion();
		auditaBitCotizacion.setDregistro(new Date());
		auditaBitCotizacion.setSfiltros("{\"fecha\": \"" + fechaBusqueda + ",\"cmarca\":\"" + cmarca + ",\"nombre\":\""+nombre+"\",\"cotizacion\":\""+cotizacion+"\",\"accion\":\""+accion+"\"}");
		auditaBitCotizacion.setSreporteejecutado("orden-sucursal-cotizacion");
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
