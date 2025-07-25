
package mx.com.gda.bitacora.cotizacion.service;

import java.text.ParseException;
import java.util.List;

import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;

public interface BitacoraCotizacionService {

	List<BitacoraCotizacionDTO> obtenerPaginaCotizaciones(String fecha, Integer cmarca, Long cotizacion, String userid, String accion, String nombre) throws ParseException;

	List<String[]> generarBitacoraPorFecha(List<BitacoraCotizacionDTO> pagina, Integer cmarca, Long cotizacion, String userid, String accion, String nombre);
	
	String obtenerNombreMarca(int cmarca);
}
