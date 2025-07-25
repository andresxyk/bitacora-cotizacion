
package mx.com.gda.bitacora.cotizacion.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.com.gda.bitacora.cotizacion.entity.OrdenExamenSucursalCotizacion;

public interface OrdenExamenSucursalCotizacionRepository extends JpaRepository<OrdenExamenSucursalCotizacion, Long> {
	List<OrdenExamenSucursalCotizacion> findByDregistroBetween(Date start, Date end);
	List<OrdenExamenSucursalCotizacion> findByKordenexamensucursalcotizacion(Long kordenexamensucursalcotizacion);
}
