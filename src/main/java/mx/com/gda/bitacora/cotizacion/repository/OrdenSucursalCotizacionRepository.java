package mx.com.gda.bitacora.cotizacion.repository;


import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.com.gda.bitacora.cotizacion.entity.OrdenSucursalCotizacion;

public interface OrdenSucursalCotizacionRepository extends JpaRepository<OrdenSucursalCotizacion, Long> {
    List<OrdenSucursalCotizacion> findByCmarcaAndDregistroBetween(Integer cmarca, Date start, Date end);
}
