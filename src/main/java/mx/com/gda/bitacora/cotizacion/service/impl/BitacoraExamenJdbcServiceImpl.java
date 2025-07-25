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

import mx.com.gda.bitacora.cotizacion.dto.BitacoraExamenDTO;
import mx.com.gda.bitacora.cotizacion.mapper.BitacoraExamenRowMapper;
import mx.com.gda.bitacora.cotizacion.service.BitacoraExamenJdbcService;

/**
 * 
 */
@Service
public class BitacoraExamenJdbcServiceImpl implements BitacoraExamenJdbcService {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<BitacoraExamenDTO> obtenerBitacoraExamen(String nombre, Date desde, Date hasta, Integer cmarca, Long cotizacion) {
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String sql = """
				         SELECT 
						  act.kordenexamensucursalcotizacion,
						  act.kordensucursalcotizacion,
						  act.cexamen,
						  act.sexamen,
						  act.msubtotal,
						  act.mdescuentopromocion,
						  act.mdescuentoempresa,
						  act.mdescuentomedico,
						  act.mfacturaempresa,
						  act.mpagopaciente,
						  act.miva,
						  act.mtotal,
						  tosc.user_id_change AS user_id,
						  tu.first_name,
						  tu.last_name,
						  act.cestadoregistro,
						  act.dregistro,
						  act.cconvenio,
						  act.smotivocancelacion,
						  act.cperfil,
						  act.uvolumenexamen,
						  hist.akordenexamensucursalcotizacion AS akordenexamensucursalcotizacionhist,
						  hist.kordenexamensucursalcotizacion AS kordenexamensucursalcotizacionhist,
						  hist.kordensucursalcotizacion AS kordensucursalcotizacionhist,
						  hist.cexamen AS cexamenhist,
						  hist.sexamen AS sexamenhist,
						  hist.msubtotal AS msubtotalhist,
						  hist.mdescuentopromocion AS mdescuentopromocionhist,
						  hist.mdescuentoempresa AS mdescuentoempresahist,
						  hist.mdescuentomedico AS mdescuentomedicohist,
						  hist.mfacturaempresa AS mfacturaempresahist,
						  hist.mpagopaciente AS mpagopacientehist,
						  hist.miva AS mivahist,
						  hist.mtotal AS mtotalhist,
						  toschist.user_id_change AS user_idhist,
						  tuhist.first_name AS first_namehist,
						  tuhist.last_name AS last_namehist,
						  hist.cestadoregistro AS cestadoregistrohist,
						  hist.dregistro AS dregistrohist,
						  hist.cconvenio AS cconveniohist,
						  hist.smotivocancelacion AS smotivocancelacionhist,
						  hist.cperfil AS cperfilhist,
						  hist.uvolumenexamen AS uvolumenexamenhist,
						  hist.dregistrobitacora AS dregistrobitacorahist,
						  tp.snombre, tp.sapellidopaterno , tp.sapellidomaterno,
						  tosc.cmarca,
						  toschist.cmarca as cmarcahist,
						  cm.smarcabi,
						  cm.smarcabi as smarcabihist,
						  cer.sestadoregistro,
						  cerhist.sestadoregistro as sestadoregistrohist,
						  'MODIFICACIÓN' AS estatus
						FROM t_orden_examen_sucursal_cotizacion act
						JOIN a_t_orden_examen_sucursal_cotizacion hist 
						  ON act.kordensucursalcotizacion = hist.kordensucursalcotizacion
						  AND act.cexamen IS NOT DISTINCT FROM hist.cexamen
						INNER JOIN a_t_orden_sucursal_cotizacion tosc ON tosc.kordensucursalcotizacion = act.kordensucursalcotizacion
						INNER JOIN a_t_orden_sucursal_cotizacion toschist ON toschist.kordensucursalcotizacion = hist.kordensucursalcotizacion
						INNER JOIN t_paciente tp ON tp.kpaciente = tosc.kpaciente
						INNER JOIN t_paciente tphist ON tphist.kpaciente = toschist.kpaciente
						INNER JOIN turbine_user tu ON tu.user_id = tosc.user_id_change
						INNER JOIN turbine_user tuhist ON tuhist.user_id = toschist.user_id_change
						INNER JOIN c_marca cm ON cm.cmarca = tosc.cmarca
						INNER JOIN c_marca cmhist ON cmhist.cmarca = toschist.cmarca
						INNER JOIN c_estado_registro cer ON cer.cestadoregistro = act.cestadoregistro
						INNER JOIN c_estado_registro cerhist ON cerhist.cestadoregistro = hist.cestadoregistro
						WHERE 1=1
						%s
						UNION ALL
						-- 2. Solo en HIST
						SELECT 
						    act.kordenexamensucursalcotizacion,
						  act.kordensucursalcotizacion,
						  act.cexamen,
						  act.sexamen,
						  act.msubtotal,
						  act.mdescuentopromocion,
						  act.mdescuentoempresa,
						  act.mdescuentomedico,
						  act.mfacturaempresa,
						  act.mpagopaciente,
						  act.miva,
						  act.mtotal,
						  toschist.user_id_change AS user_id,
						  tuhist.first_name,
						  tuhist.last_name,
						  act.cestadoregistro,
						  act.dregistro,
						  act.cconvenio,
						  act.smotivocancelacion,
						  act.cperfil,
						  act.uvolumenexamen,
						  hist.akordenexamensucursalcotizacion AS akordenexamensucursalcotizacionhist,
						  hist.kordenexamensucursalcotizacion AS kordenexamensucursalcotizacionhist,
						  hist.kordensucursalcotizacion AS kordensucursalcotizacionhist,
						  hist.cexamen AS cexamenhist,
						  hist.sexamen AS sexamenhist,
						  hist.msubtotal AS msubtotalhist,
						  hist.mdescuentopromocion AS mdescuentopromocionhist,
						  hist.mdescuentoempresa AS mdescuentoempresahist,
						  hist.mdescuentomedico AS mdescuentomedicohist,
						  hist.mfacturaempresa AS mfacturaempresahist,
						  hist.mpagopaciente AS mpagopacientehist,
						  hist.miva AS mivahist,
						  hist.mtotal AS mtotalhist,
						  toschist.user_id_change AS user_idhist,
						  tuhist.first_name AS first_namehist,
						  tuhist.last_name AS last_namehist,
						  hist.cestadoregistro AS cestadoregistrohist,
						  hist.dregistro AS dregistrohist,
						  hist.cconvenio AS cconveniohist,
						  hist.smotivocancelacion AS smotivocancelacionhist,
						  hist.cperfil AS cperfilhist,
						  hist.uvolumenexamen AS uvolumenexamenhist,
						  hist.dregistrobitacora AS dregistrobitacorahist,
						  tp.snombre, tp.sapellidopaterno , tp.sapellidomaterno,
						  NULL, toschist.cmarca as cmarcahist,
						  NULL, cmhist.smarcabi as smarcabihist,
						  NULL, cerhist.sestadoregistro as sestadoregistrohist,
						  'ELIMINACIÓN' AS origen
						FROM a_t_orden_examen_sucursal_cotizacion hist
						LEFT JOIN t_orden_examen_sucursal_cotizacion act 
						  ON act.kordensucursalcotizacion = hist.kordensucursalcotizacion
						  AND act.cexamen IS NOT DISTINCT FROM hist.cexamen
						INNER JOIN a_t_orden_sucursal_cotizacion toschist ON toschist.kordensucursalcotizacion = hist.kordensucursalcotizacion
						INNER JOIN t_paciente tp ON tp.kpaciente = toschist.kpaciente
						INNER JOIN turbine_user tuhist ON tuhist.user_id = toschist.user_id_change
						INNER JOIN c_marca cmhist ON cmhist.cmarca = toschist.cmarca
						INNER JOIN c_estado_registro cerhist ON cerhist.cestadoregistro = hist.cestadoregistro
						WHERE 1=1
						%s
						union 
						-- 3. Solo en ACT
						SELECT 
						  act.kordenexamensucursalcotizacion,
						  act.kordensucursalcotizacion,
						  act.cexamen,
						  act.sexamen,
						  act.msubtotal,
						  act.mdescuentopromocion,
						  act.mdescuentoempresa,
						  act.mdescuentomedico,
						  act.mfacturaempresa,
						  act.mpagopaciente,
						  act.miva,
						  act.mtotal,
						  tosc.user_id_change AS user_id,
						  tu.first_name,
						  tu.last_name,
						  act.cestadoregistro,
						  act.dregistro,
						  act.cconvenio,
						  act.smotivocancelacion,
						  act.cperfil,
						  act.uvolumenexamen,
						  hist.akordenexamensucursalcotizacion AS akordenexamensucursalcotizacionhist,
						  hist.kordenexamensucursalcotizacion AS kordenexamensucursalcotizacionhist,
						  hist.kordensucursalcotizacion AS kordensucursalcotizacionhist,
						  hist.cexamen AS cexamenhist,
						  hist.sexamen AS sexamenhist,
						  hist.msubtotal AS msubtotalhist,
						  hist.mdescuentopromocion AS mdescuentopromocionhist,
						  hist.mdescuentoempresa AS mdescuentoempresahist,
						  hist.mdescuentomedico AS mdescuentomedicohist,
						  hist.mfacturaempresa AS mfacturaempresahist,
						  hist.mpagopaciente AS mpagopacientehist,
						  hist.miva AS mivahist,
						  hist.mtotal AS mtotalhist,
						  tosc.user_id_change AS user_idhist,
						  tu.first_name AS first_namehist,
						  tu.last_name AS last_namehist,
						  hist.cestadoregistro AS cestadoregistrohist,
						  hist.dregistro AS dregistrohist,
						  hist.cconvenio AS cconveniohist,
						  hist.smotivocancelacion AS smotivocancelacionhist,
						  hist.cperfil AS cperfilhist,
						  hist.uvolumenexamen AS uvolumenexamenhist,
						  hist.dregistrobitacora AS dregistrobitacorahist,
						  tp.snombre, tp.sapellidopaterno , tp.sapellidomaterno,
						  tosc.cmarca, NULL,
						  cm.smarcabi, NULL,
						  cer.sestadoregistro, NULL,
						  'CREACIÓN' AS origen
						FROM t_orden_examen_sucursal_cotizacion act
						LEFT JOIN a_t_orden_examen_sucursal_cotizacion hist 
						  ON act.kordensucursalcotizacion = hist.kordensucursalcotizacion
						  AND act.cexamen IS NOT DISTINCT FROM hist.cexamen
						INNER JOIN a_t_orden_sucursal_cotizacion tosc ON tosc.kordensucursalcotizacion = act.kordensucursalcotizacion
						INNER JOIN t_paciente tp ON tp.kpaciente = tosc.kpaciente
						INNER JOIN turbine_user tu ON tu.user_id = tosc.user_id_change
						INNER JOIN c_marca cm ON cm.cmarca = tosc.cmarca
						INNER JOIN c_estado_registro cer ON cer.cestadoregistro = act.cestadoregistro
						WHERE 1=1
				            %s
				         
				         """;

		String ANDUNION1 = "";
		String ANDUNION2 = "";
		String ANDUNION3 = "";
		if(desde != null && hasta != null) {
			ANDUNION1 +=  " AND ( "
					+ "    (act.dregistro BETWEEN  '"+ format.format(desde) +"' and '"+ format.format(hasta) +"') OR "
					+ "    (hist.dregistro BETWEEN '"+ format.format(desde) +"' and '"+ format.format(hasta) +"') "
					+ "  ) ";
			ANDUNION2 +=  " AND ( "
					+ "    (act.dregistro BETWEEN  '"+ format.format(desde) +"' and '"+ format.format(hasta) +"') OR "
					+ "    (hist.dregistro BETWEEN '"+ format.format(desde) +"' and '"+ format.format(hasta) +"') "
					+ "  ) ";
			ANDUNION3 +=  " AND ( "
					+ "    (act.dregistro BETWEEN  '"+ format.format(desde) +"' and '"+ format.format(hasta) +"') OR "
					+ "    (hist.dregistro BETWEEN '"+ format.format(desde) +"' and '"+ format.format(hasta) +"') "
					+ "  ) ";
		}
		if(nombre != null && !nombre.equals("")) {
			ANDUNION1 += "AND (\r\n"
					+ "  translate(replace(tp.snombre || tp.sapellidopaterno || tp.sapellidomaterno, ' ', ''), \r\n"
					+ "            'áéíóúÁÉÍÓÚüÜñÑ', \r\n"
					+ "            'aeiouaeiouuuññ'\r\n"
					+ "  ) ILIKE '%"+nombre.toLowerCase().replace(" ", "%")+"%') AND tp.cmarca = " + cmarca;
			ANDUNION2 += "AND (\r\n"
					+ "  translate(replace(tp.snombre || tp.sapellidopaterno || tp.sapellidomaterno, ' ', ''), \r\n"
					+ "            'áéíóúÁÉÍÓÚüÜñÑ', \r\n"
					+ "            'aeiouaeiouuuññ'\r\n"
					+ "  ) ILIKE '%"+nombre.toLowerCase().replace(" ", "%")+"%') AND tp.cmarca = " + cmarca;
			ANDUNION3 += "AND (\r\n"
					+ "  translate(replace(tp.snombre || tp.sapellidopaterno || tp.sapellidomaterno, ' ', ''), \r\n"
					+ "            'áéíóúÁÉÍÓÚüÜñÑ', \r\n"
					+ "            'aeiouaeiouuuññ'\r\n"
					+ "  ) ILIKE '%"+nombre.toLowerCase().replace(" ", "%")+"%') AND tp.cmarca = " + cmarca;
		}
		if(cmarca != null) {
			ANDUNION1 += " and (tosc.cmarca = "+ cmarca +" and toschist.cmarca = "+ cmarca+" )"
					+ " and (tp.cmarca = "+ cmarca+" and tphist.cmarca = "+ cmarca+")"
					+ " and cm.cmarca = " + cmarca + " and cmhist.cmarca = " + cmarca;
			ANDUNION2 += " AND toschist.cmarca = " + cmarca
					+ "  AND tp.cmarca = " + cmarca
					+ "  AND cmhist.cmarca = " + cmarca;
			ANDUNION3 += " AND tosc.cmarca = " + cmarca
					+ "  AND tp.cmarca = " + cmarca
					+ "  AND cm.cmarca = " + cmarca;
		}
		if(cotizacion != null) {
			ANDUNION1 += " AND (act.kordensucursalcotizacion = " + cotizacion +" OR hist.kordensucursalcotizacion = " + cotizacion + ")";
			ANDUNION2 += " AND (act.kordensucursalcotizacion IS NULL AND hist.kordensucursalcotizacion = " + cotizacion + ")";
			ANDUNION3 += " AND (hist.kordensucursalcotizacion IS NULL AND act.kordensucursalcotizacion = " + cotizacion + ")";
		}
		sql = String.format(sql, ANDUNION1, ANDUNION2, ANDUNION3);
		return jdbcTemplate.query(sql, new BitacoraExamenRowMapper());
		
	}

}
