/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.service;

import java.util.Date;
import java.util.List;

import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;

/**
 * 
 */
public interface BitacoraCotizacionJdbcService {

	List<BitacoraCotizacionDTO> obtenerBitacoraCotizaciones(Date fechaInicio, Date fechaFin, Integer cmarca, Long cotizacion, String nombre);
	
}
