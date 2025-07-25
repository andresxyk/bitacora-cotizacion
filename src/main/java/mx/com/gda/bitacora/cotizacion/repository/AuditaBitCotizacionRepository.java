package mx.com.gda.bitacora.cotizacion.repository;

import mx.com.gda.bitacora.cotizacion.entity.AuditaBitCotizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditaBitCotizacionRepository extends JpaRepository<AuditaBitCotizacion, Long> {
}
