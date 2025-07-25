package mx.com.gda.bitacora.cotizacion;

import org.springframework.ui.Model;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public String handleMissingParams(MissingServletRequestParameterException ex, Model model) {
        model.addAttribute("status", "400");
        model.addAttribute("error", "Parámetro requerido faltante");
        model.addAttribute("message", ex.getMessage());
        return "error"; // Usa error.html
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneralError(Exception ex, Model model) {
        model.addAttribute("status", "500");
        model.addAttribute("error", "Error interno del servidor");
        model.addAttribute("message", ex.getMessage());
        return "error";
    }
}
