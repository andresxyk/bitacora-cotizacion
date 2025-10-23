/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;
import mx.com.gda.bitacora.cotizacion.mapper.BitacoraCotizacionRowMapper;
import mx.com.gda.bitacora.cotizacion.service.BitacoraCotizacionJdbcService;

/**
 * 
 */
@Service
@RequiredArgsConstructor
public class BitacoraCotizacionJdbcServiceImpl implements BitacoraCotizacionJdbcService {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<BitacoraCotizacionDTO> obtenerBitacoraCotizaciones(Date fechaInicio, Date fechaFin, Integer cmarca,
			Long cotizacion, String nombre) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String sql = """
				select distinct act.kordensucursalcotizacion,
					    act.kordensucursal,
					    act.cmarca,
					    cm.smarcabi,
					    act.ssucursal,
					    act.csucursal,
					    cs.snombresucursal,
					    act.kpaciente,
					    act.cmedico,
					    act.smedico,
					    act.msubtotal,
					    act.mdescuentopromocion,
					    act.mdescuentoempresa,
					    act.mdescuentomedico,
					    act.mfacturaempresa,
					    act.mpagopaciente,
					    act.miva,
					    act.piva,
					    act.mtotal,
					    COALESCE(act.user_id, 0) AS user_id,
					    CASE WHEN act.user_id IS NULL THEN '' ELSE tu.first_name || ' ' || tu.last_name END AS sname,
					    act.cestadoregistro,
					    cer.sestadoregistro,
					    act.dregistro,
					    act.sobservacion,
					    act.cconvenio,
					    act.user_id_change,
					    CASE WHEN act.user_id IS NULL THEN '' ELSE tuhist.first_name || ' ' || tuhist.last_name END AS snameHist,
					    act.csucursaldestino,
					    act.smensajesantander,
					    CASE 
					        WHEN act.user_id IS NOT NULL AND act.user_id_change IS NULL THEN 'CREACION'
					        WHEN act.user_id IS NOT NULL AND act.user_id_change IS NOT NULL THEN 'MODIFICACION'
					        WHEN act.user_id IS NULL AND act.user_id_change IS NOT NULL THEN 'ELIMINACION'
					    END AS estatus,
					    tp.snombre || ' ' || tp.sapellidopaterno || ' ' || tp.sapellidomaterno as spaciente
					    from a_t_orden_sucursal_cotizacion act 
					INNER JOIN turbine_user tu ON tu.user_id = act.user_id
					INNER JOIN turbine_user tuhist ON tuhist.user_id = act.user_id_change 
					INNER JOIN c_estado_registro cer ON cer.cestadoregistro = act.cestadoregistro 
					INNER JOIN c_sucursal cs ON cs.csucursal = act.csucursal 
					INNER JOIN c_marca cm ON cm.cmarca = act.cmarca 
					INNER join t_paciente tp on tp.kpaciente = act.kpaciente
					where 1=1
					%s
union all
select distinct  act.kordensucursalcotizacion,
					    act.kordensucursal,
					    act.cmarca,
					    cm.smarcabi,
					    act.ssucursal,
					    act.csucursal,
					    cs.snombresucursal,
					    act.kpaciente,
					    act.cmedico,
					    act.smedico,
					    act.msubtotal,
					    act.mdescuentopromocion,
					    act.mdescuentoempresa,
					    act.mdescuentomedico,
					    act.mfacturaempresa,
					    act.mpagopaciente,
					    act.miva,
					    act.piva,
					    act.mtotal,
					    COALESCE(act.user_id, 0) AS user_id,
					    CASE WHEN act.user_id IS NULL THEN '' ELSE tu.first_name || ' ' || tu.last_name END AS sname,
					    act.cestadoregistro,
					    cer.sestadoregistro,
					    act.dregistro,
					    act.sobservacion,
					    act.cconvenio,
					    act.user_id_change,
					    CASE WHEN act.user_id IS NULL THEN '' ELSE tuhist.first_name || ' ' || tuhist.last_name END AS snameHist,
					    act.csucursaldestino,
					    act.smensajesantander,
					    CASE 
					        WHEN act.user_id IS NOT NULL AND act.user_id_change IS NULL THEN 'CREACION'
					        WHEN act.user_id IS NOT NULL AND act.user_id_change IS NOT NULL THEN 'MODIFICACION'
					        WHEN act.user_id IS NULL AND act.user_id_change IS NOT NULL THEN 'ELIMINACION'
					    END AS estatus,
					    tp.snombre || ' ' || tp.sapellidopaterno || ' ' || tp.sapellidomaterno as spaciente
					    from t_orden_sucursal_cotizacion act
					    INNER JOIN turbine_user tu ON tu.user_id = act.user_id
					    INNER JOIN turbine_user tuhist ON tuhist.user_id = act.user_id_change 
						INNER JOIN c_estado_registro cer ON cer.cestadoregistro = act.cestadoregistro 
						INNER JOIN c_sucursal cs ON cs.csucursal = act.csucursal 
						INNER JOIN c_marca cm ON cm.cmarca = act.cmarca 
						INNER join t_paciente tp on tp.kpaciente = act.kpaciente
						where 1=1
					
					%s
				
				"""
				;
		
		String AND = "";
		if(fechaInicio != null && fechaFin != null)
			AND +=  " AND ( "
					+ "    (act.dregistro BETWEEN  '"+ format.format(fechaInicio) +"' and '"+ format.format(fechaFin) +"')  "
				//	+ "    (hist.dregistro BETWEEN '"+ format.format(fechaInicio) +"' and '"+ format.format(fechaFin) +"') "
					+ "  ) ";
		if(nombre != null && !nombre.equals("")) {
			AND += "AND (\r\n"
					+ "  translate(replace(tp.snombre || tp.sapellidopaterno || tp.sapellidomaterno, ' ', ''), \r\n"
					+ "            'áéíóúÁÉÍÓÚüÜñÑ', \r\n"
					+ "            'aeiouaeiouuuññ'\r\n"
					+ "  ) ILIKE '%"+nombre.toLowerCase().replace(" ", "%")+"%') AND tp.cmarca = " + cmarca;
		}
		if(cmarca != null)
			AND += " AND (act.cmarca = " + cmarca + ")";
			//AND += " AND (act.cmarca = " + cmarca + " OR hist.cmarca = " + cmarca + ")";
		if(cotizacion != null)
			AND += " AND (act.kordensucursalcotizacion = " + cotizacion + ")";
		    //AND += " AND (act.kordensucursalcotizacion = " + cotizacion +" OR hist.kordensucursalcotizacion = " + cotizacion + ")";
		sql = String.format(sql, AND, AND);
		return jdbcTemplate.query(sql, new BitacoraCotizacionRowMapper());
	}
	
	
	/*public List<BitacoraCotizacionDTO> obtenerBitacoraCotizaciones(Date fechaInicio, Date fechaFin, Integer cmarca,
			Long cotizacion, String nombre) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String sql = """
				SELECT 
					    -- ACTUAL
					    act.kordensucursalcotizacion,
					    act.kordensucursal,
					    act.cmarca,
					    cmhist.smarcabi,
					    act.ssucursal,
					    act.csucursal,
					    cs.snombresucursal,
					    act.kpaciente,
					    act.cmedico,
					    act.smedico,
					    act.msubtotal,
					    act.mdescuentopromocion,
					    act.mdescuentoempresa,
					    act.mdescuentomedico,
					    act.mfacturaempresa,
					    act.mpagopaciente,
					    act.miva,
					    act.piva,
					    act.mtotal,
					    COALESCE(act.user_id, 0) AS user_id,
					    CASE WHEN act.user_id IS NULL THEN '' ELSE tu.first_name || ' ' || tu.last_name END AS sname,
					    act.cestadoregistro,
					    cer.sestadoregistro,
					    act.dregistro,
					    act.sobservacion,
					    act.cconvenio,
					    act.user_id_change,
					    act.csucursaldestino,
					    act.smensajesantander,
					    -- HISTÓRICO
					    hist.akordensucursalcotizacion AS akordensucursalcotizacionHist,
					    hist.kordensucursalcotizacion AS kordensucursalcotizacionHist,
					    hist.kordensucursal AS kordensucursalHist,
					    hist.cmarca AS cmarcaHist,
					    cmhist.smarcabi as smarcabiHist,
					    hist.ssucursal AS ssucursalHist,
					    cshist.snombresucursal AS snombresucursalHist,
					    hist.csucursal AS csucursalHist,
					    hist.kpaciente AS kpacienteHist,
					    hist.cmedico AS cmedicoHist,
					    hist.smedico AS smedicoHist,
					    hist.msubtotal AS msubtotalHist,
					    hist.mdescuentopromocion AS mdescuentopromocionHist,
					    hist.mdescuentoempresa AS mdescuentoempresaHist,
					    hist.mdescuentomedico AS mdescuentomedicoHist,
					    hist.mfacturaempresa AS mfacturaempresaHist,
					    hist.mpagopaciente AS mpagopacienteHist,
					    hist.miva AS mivaHist,
					    hist.piva AS pivaHist,
					    hist.mtotal AS mtotalHist,
					    COALESCE(hist.user_id, 0) AS user_idHist,
					    CASE WHEN hist.user_id IS NULL THEN '' ELSE tuhist.first_name || ' ' || tuhist.last_name END AS snameHist,
					    hist.cestadoregistro AS cestadoregistroHist,
					    cerhist.sestadoregistro as sestadoRegistroHist,
					    hist.dregistro AS dregistroHist,
					    hist.sobservacion AS sobservacionHist,
					    hist.cconvenio AS cconvenioHist,
					    hist.user_id_change AS user_id_changeHist,
					    hist.csucursaldestino AS csucursaldestinoHist,
					    hist.smensajesantander AS smensajesantanderHist,
					    hist.dregistrobitacora AS dregistrobitacoraHist,
					    -- Estatus
					    CASE 
					        WHEN act.kordensucursalcotizacion IS NOT NULL AND hist.kordensucursalcotizacion IS NULL THEN 'CREACION'
					        WHEN act.kordensucursalcotizacion IS NOT NULL AND hist.kordensucursalcotizacion IS NOT NULL THEN 'MODIFICACION'
					        WHEN act.kordensucursalcotizacion IS NULL AND hist.kordensucursalcotizacion IS NOT NULL THEN 'ELIMINACION'
					    END AS estatus,
					    hist.cmarca,
					    tp.snombre || ' ' || tp.sapellidopaterno || ' ' || tp.sapellidomaterno as spaciente,
					    tphist.snombre || ' ' || tphist.sapellidopaterno || ' ' || tphist.sapellidomaterno as spacientehist
					FROM t_orden_sucursal_cotizacion act
					INNER JOIN a_t_orden_sucursal_cotizacion hist
					    ON act.kordensucursalcotizacion = hist.kordensucursalcotizacion
					INNER JOIN turbine_user tu ON tu.user_id = act.user_id
					INNER JOIN turbine_user tuhist ON tuhist.user_id = act.user_id_change
					INNER JOIN c_estado_registro cer ON cer.cestadoregistro = act.cestadoregistro 
					INNER JOIN c_estado_registro cerhist  ON cerhist.cestadoregistro = hist.cestadoregistro 
					INNER JOIN c_sucursal cs ON cs.csucursal = act.csucursal 
					INNER JOIN c_sucursal cshist ON cshist.csucursal = hist.csucursal 
					INNER JOIN c_marca cm ON cm.cmarca = act.cmarca 
					INNER JOIN c_marca cmhist ON cmhist.cmarca = hist.cmarca 
					INNER join t_paciente tp on tp.kpaciente = act.kpaciente
					INNER join t_paciente tphist on tphist.kpaciente = hist.kpaciente
					WHERE 1=1
					
					%s
				
				"""
				;
		
		String AND = "";
		if(fechaInicio != null && fechaFin != null)
			AND +=  " AND ( "
					+ "    (act.dregistro BETWEEN  '"+ format.format(fechaInicio) +"' and '"+ format.format(fechaFin) +"') OR "
					+ "    (hist.dregistro BETWEEN '"+ format.format(fechaInicio) +"' and '"+ format.format(fechaFin) +"') "
					+ "  ) ";
		if(nombre != null && !nombre.equals("")) {
			AND += "AND (\r\n"
					+ "  translate(replace(tp.snombre || tp.sapellidopaterno || tp.sapellidomaterno, ' ', ''), \r\n"
					+ "            'áéíóúÁÉÍÓÚüÜñÑ', \r\n"
					+ "            'aeiouaeiouuuññ'\r\n"
					+ "  ) ILIKE '%"+nombre.toLowerCase().replace(" ", "%")+"%') AND tp.cmarca = " + cmarca;
		}
		if(cmarca != null)
			AND += " AND (act.cmarca = " + cmarca + " OR hist.cmarca = " + cmarca + ")";
		if(cotizacion != null)
			AND += " AND (act.kordensucursalcotizacion = " + cotizacion +" OR hist.kordensucursalcotizacion = " + cotizacion + ")";
		sql = String.format(sql, AND);
		return jdbcTemplate.query(sql, new BitacoraCotizacionRowMapper());
	}*/

}
