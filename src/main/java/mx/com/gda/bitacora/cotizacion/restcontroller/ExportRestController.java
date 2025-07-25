/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.restcontroller;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;
import mx.com.gda.bitacora.cotizacion.service.BitacoraCotizacionService;
import mx.com.gda.bitacora.cotizacion.service.BitacoraExamenService;
import mx.com.gda.bitacora.cotizacion.service.ExcelBitacoraExporterService;

/**
 * 
 */
@RestController
public class ExportRestController {
	
	@Autowired
	private BitacoraCotizacionService service;

	@Autowired
	private ExcelBitacoraExporterService excelBitacoraExporterService;
	
	@Autowired
    BitacoraExamenService examenService;
	
	@GetMapping("/bitacora/exportbit")
	public String exportarBitacora(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
			@RequestParam(required = false) String nombre,
			@RequestParam("cmarca") Integer cmarca, @RequestParam(required = false ) Long cotizacion,
			@RequestParam(required = true) String userid, HttpServletResponse response) throws Exception {

		if (userid.equals(""))
			throw new Exception("'userid' no puede ser vacio");
		Date start =  null;
		if(fecha != null)
			start = java.sql.Date.valueOf(fecha);
		List<BitacoraCotizacionDTO> pagina = service.obtenerPaginaCotizaciones(String.valueOf(start), cmarca,
				cotizacion, userid, "export", nombre);

		List<String[]> diferencias = service.generarBitacoraPorFecha(pagina, cmarca, cotizacion, userid, "export", nombre);
		// Segunda fila: encabezados
		String[] headers = { "# COTIZACIÓN", "MARCA", "FECHA CAPTURA", "HORA CAPTURA", "USUARIO CAPTURA",
				"NOMBRE USUARIO CAPTURA", "FECHA MODIFICACION", "HORA MODIFICACION", "MODIFICADO POR",
				"NOMBRE MODIFICADO POR", "NOMBRE DEL CAMPO", "VALOR NUEVO", "VALOR ANTERIOR", "PACIENTE", "ESTATUS" };
		String b64 = excelBitacoraExporterService.exportar(response, diferencias, service.obtenerNombreMarca(cmarca),
				String.valueOf(fecha), headers);
		
		return b64;
	}
	
	@GetMapping("/bitacora/exportbit-ex")
    public String exportarBitacoraExamen(@RequestParam(required = false) String fecha,
                                       @RequestParam("nombre") String nombre,
                                       @RequestParam("cmarca") Integer cmarca,
                                       @RequestParam(required = false) Long cotizacion,
                                       @RequestParam(required = true) String userid,
                                       HttpServletResponse response) throws Exception {

    	if(userid.equals(""))
    		throw new Exception("'userid' no puede ser vacio");
    	
        List<String[]> rows = examenService.generarBitacoraExamenPorFecha(String.valueOf(fecha), nombre, cmarca, cotizacion, userid, "export");
     // Segunda fila: encabezados
        String[] headers = {
            "# COTIZACIÓN", "MARCA", "EXAMEN", "FECHA MODIFICACION", "HORA MODIFICACION",
            "MODIFICADO POR", "NOMBRE MODIFICADO POR", "NOMBRE DEL CAMPO",
            "VALOR NUEVO", "VALOR ANTERIOR", "PACIENTE", "ESTATUS"
        };
        return excelBitacoraExporterService.exportar(response, rows, examenService.obtenerNombreMarca(cmarca) , fecha, headers);
    }

}
