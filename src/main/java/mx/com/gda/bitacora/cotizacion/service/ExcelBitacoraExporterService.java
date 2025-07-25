/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.service;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;

/**
 * 
 */
public interface ExcelBitacoraExporterService {
	 public String exportar(HttpServletResponse response, List<String[]> rows, String marca, String fechaFiltro, String[] headers ) throws Exception ;

}
