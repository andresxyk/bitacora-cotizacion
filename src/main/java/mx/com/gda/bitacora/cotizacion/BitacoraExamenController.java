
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
import mx.com.gda.bitacora.cotizacion.service.BitacoraExamenService;
import mx.com.gda.bitacora.cotizacion.service.ExcelBitacoraExporterService;

@Controller
public class BitacoraExamenController {

	@Autowired
	BitacoraExamenService examenService;

	@Autowired
	ExcelBitacoraExporterService excelBitacoraExporterService;

	public BitacoraExamenController(BitacoraExamenService examenService) {
		this.examenService = examenService;
	}

	@GetMapping("/bitacora-examen")
	public String mostrarBitacoraExamen(
			@RequestParam(defaultValue = "0") int page,
		    @RequestParam(defaultValue = "1000") int size,
			@RequestParam String tipo,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDate fecha,
			@RequestParam(required = false) String nombre, @RequestParam(required = false) Integer cmarca,
			@RequestParam(required = false) Long cotizacion, @RequestParam(required = true) String userid, Model model)
			throws Exception {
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
				model.addAttribute("rows", Page.empty());
				model.addAttribute("msj", "El nombre debe ser mayor a 8 caracteres ");
				return "master";
			}
			Date start = null;
			if (fecha != null)
				start = java.sql.Date.valueOf(fecha);

			List<String[]> rows = examenService.generarBitacoraExamenPorFecha(String.valueOf(start), nombre, cmarca,
					cotizacion, userid, "search");
			
			int fromIndex = page * size;
			int toIndex = Math.min(fromIndex + size, rows.size());
			
			List<String[]> pagina = new ArrayList<>();
			if (fromIndex < rows.size()) {
			    pagina = rows.subList(fromIndex, toIndex);
			}
			model.addAttribute("rows", pagina);
			model.addAttribute("fecha", fecha);
			model.addAttribute("nombre", nombre);
			model.addAttribute("cmarca", cmarca);
			model.addAttribute("userid", userid);
			model.addAttribute("cotizacion", cotizacion);
			model.addAttribute("size", size);
			model.addAttribute("currentPage", page);
		    model.addAttribute("totalPages", (int) Math.ceil((double) rows.size() / size));
		} else {
			model.addAttribute("userid", userid);
			model.addAttribute("pagina", Page.empty());
			model.addAttribute("rows", Page.empty());
		}

		return "master";

	}

	@GetMapping("/bitacora/examen/export")
	public void exportarBitacoraExamen(@RequestParam("fecha") String fecha, @RequestParam("nombre") String nombre,
			@RequestParam("cmarca") Integer cmarca, @RequestParam(required = false) Long cotizacion,
			@RequestParam(required = true) String userid, HttpServletResponse response) throws Exception {

		if (userid.equals(""))
			throw new Exception("'userid' no puede ser vacio");

		List<String[]> rows = examenService.generarBitacoraExamenPorFecha(String.valueOf(fecha), nombre, cmarca,
				cotizacion, userid, "export");
		// Segunda fila: encabezados
		String[] headers = { "# COTIZACIÓN", "MARCA", "FECHA MODIFICACION", "HORA MODIFICACION", "MODIFICADO POR",
				"NOMBRE MODIFICADO POR", "NOMBRE DEL CAMPO", "VALOR NUEVO", "VALOR ANTERIOR", "ESTATUS" };
		excelBitacoraExporterService.exportar(response, rows, examenService.obtenerNombreMarca(cmarca), fecha, headers);
	}
}
