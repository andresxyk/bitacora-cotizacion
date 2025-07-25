package mx.com.gda.bitacora.cotizacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletResponse;
import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;
import mx.com.gda.bitacora.cotizacion.service.BitacoraCotizacionService;
import mx.com.gda.bitacora.cotizacion.service.ExcelBitacoraExporterService;

@Controller
public class BitacoraCotizacionController {

	@Autowired
	private BitacoraCotizacionService service;

	@Autowired
	private ExcelBitacoraExporterService excelBitacoraExporterService;

	@GetMapping("/bitacora")
	public String bitacora(
			@RequestParam(defaultValue = "0") int page,
		    @RequestParam(defaultValue = "1000") int size,
			@RequestParam String tipo,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
			@RequestParam(required = false) String nombre, @RequestParam(required = false) Integer cmarca,
			@RequestParam(required = false) Long cotizacion,
			@RequestParam(required = true) String userid, Model model) throws Exception {

		String fragmentPath = switch (tipo) {
		case "cotizacion" -> "bitacora";
		case "cambios" -> "bitacora-examen";
		default -> "bitacora";
		};
		model.addAttribute("vistaFragment", fragmentPath);
		model.addAttribute("tipo", tipo);

		if (userid.equals(""))
			throw new Exception("'userid' no puede ser vacio");

		if (cmarca != null && !userid.equals("")) {
			if (nombre != null && !nombre.equals("") && nombre.length() < 8) {
				model.addAttribute("fecha", fecha);
				model.addAttribute("nombre", nombre);
				model.addAttribute("cmarca", cmarca);
				model.addAttribute("userid", userid);
				model.addAttribute("cotizacion", cotizacion);
				model.addAttribute("pagina", Page.empty());
				model.addAttribute("diferencias", Page.empty());
				model.addAttribute("msj", "El nombre debe ser mayor a 8 caracteres ");
				return "master";
			}
			Date start = null;
			if (fecha != null)
				start = java.sql.Date.valueOf(fecha);

			List<BitacoraCotizacionDTO> rows = service.obtenerPaginaCotizaciones(String.valueOf(start), cmarca,
					cotizacion, userid, "search", nombre);
			List<String[]> diferencias = service.generarBitacoraPorFecha(rows, cmarca, cotizacion, userid, "search",
					nombre);
			
			
			int fromIndex = page * size;
			int toIndex = Math.min(fromIndex + size, diferencias.size());
			
			List<String[]> pagina = new ArrayList<>();
			if (fromIndex < diferencias.size()) {
			    pagina = diferencias.subList(fromIndex, toIndex);
			}
	
			model.addAttribute("size", size);
			model.addAttribute("currentPage", page);
		    model.addAttribute("totalPages", (int) Math.ceil((double) diferencias.size() / size));
			model.addAttribute("diferencias", pagina);
			model.addAttribute("fecha", fecha);
			model.addAttribute("nombre", nombre);
			model.addAttribute("cmarca", cmarca);
			model.addAttribute("userid", userid);
			model.addAttribute("cotizacion", cotizacion);
		} else {
			model.addAttribute("userid", userid);
			model.addAttribute("pagina", Page.empty());
			model.addAttribute("diferencias", Page.empty());
		}

		return "master";
	}

	@GetMapping("/bitacora/export")
	public String exportarBitacora(
			@RequestParam("fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
			@RequestParam(required = false) String nombre, @RequestParam("cmarca") Integer cmarca,
			@RequestParam(required = false) Long cotizacion, @RequestParam(required = true) String userid,
			HttpServletResponse response, Model model) throws Exception {

		if (userid.equals(""))
			throw new Exception("'userid' no puede ser vacio");

		Date start = java.sql.Date.valueOf(fecha);
		List<BitacoraCotizacionDTO> pagina = service.obtenerPaginaCotizaciones(String.valueOf(start), cmarca,
				cotizacion, userid, "export", nombre);

		List<String[]> diferencias = service.generarBitacoraPorFecha(pagina, cmarca, cotizacion, userid, "export",
				nombre);
		// Segunda fila: encabezados
		String[] headers = { "# COTIZACIÓN", "MARCA", "FECHA CAPTURA", "HORA CAPTURA", "USUARIO CAPTURA",
				"NOMBRE USUARIO CAPTURA", "FECHA MODIFICACION", "HORA MODIFICACION", "MODIFICADO POR",
				"NOMBRE MODIFICADO POR", "NOMBRE DEL CAMPO", "VALOR NUEVO", "VALOR ANTERIOR", "ESTATUS" };
		String b64 = excelBitacoraExporterService.exportar(response, diferencias, service.obtenerNombreMarca(cmarca),
				String.valueOf(fecha), headers);
		model.addAttribute("pagina", pagina);
		model.addAttribute("diferencias", diferencias);
		model.addAttribute("fecha", fecha);
		model.addAttribute("cmarca", cmarca);
		model.addAttribute("userid", userid);
		model.addAttribute("nombre", nombre);
		model.addAttribute("cotizacion", cotizacion);
		model.addAttribute("b64", b64);
		return "master";
	}
}
