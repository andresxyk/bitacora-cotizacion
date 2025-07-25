/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.service;

import java.util.Date;
import java.util.List;

import mx.com.gda.bitacora.cotizacion.dto.BitacoraExamenDTO;

/**
 * 
 */
public interface BitacoraExamenJdbcService {
	
	 public List<BitacoraExamenDTO> obtenerBitacoraExamen(String nombre, Date desde, Date hasta, Integer cmarca, Long cotizacion) ;

}
