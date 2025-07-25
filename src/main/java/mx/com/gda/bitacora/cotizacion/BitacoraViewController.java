package mx.com.gda.bitacora.cotizacion;

import java.util.Collections;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/bitacora")
public class BitacoraViewController {

    @GetMapping("/{tipo}")
    public String cargarVistaBitacora(@PathVariable String tipo, 
    		@RequestParam(defaultValue = "0") int page,
		    @RequestParam(defaultValue = "1000") int size,
    		@RequestParam(required = true) String userid,
    		Model model) throws Exception {
    	if(userid.equals(""))
    		throw new Exception("'userid' no puede ser vacio");
    	
        String fragmentPath = switch (tipo) {
            case "cotizacion" -> "bitacora";
            case "cambios" -> "bitacora-examen";
            default -> "bitacora";
        };
        model.addAttribute("vistaFragment", fragmentPath);
        model.addAttribute("userid", userid);
        model.addAttribute("userid", userid);
        model.addAttribute("pagina", Page.empty());
        model.addAttribute("tipo", tipo);
        model.addAttribute("size", size);
        model.addAttribute("totalPages", 1);
        model.addAttribute("currentPage", 0);
        model.addAttribute("rows", Collections.emptyList());
        model.addAttribute("diferencias", Collections.emptyList());
        return "master";
    }
}
