
package mx.com.gda.bitacora.cotizacion.service;

import java.text.ParseException;
import java.util.List;

public interface BitacoraExamenService {
    List<String[]> generarBitacoraExamenPorFecha(String fecha, String nombre, Integer cmarca, Long cotizacion, String userid, String accion)throws ParseException;
    String obtenerNombreMarca(int cmarca);
}
