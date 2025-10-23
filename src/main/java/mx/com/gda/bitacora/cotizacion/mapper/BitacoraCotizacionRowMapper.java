/**
 * 
 */
package mx.com.gda.bitacora.cotizacion.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.gda.bitacora.cotizacion.dto.BitacoraCotizacionDTO;

public class BitacoraCotizacionRowMapper implements RowMapper<BitacoraCotizacionDTO> {

    @Override
    public BitacoraCotizacionDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        BitacoraCotizacionDTO dto = new BitacoraCotizacionDTO();

        dto.setKordensucursalcotizacion(rs.getString("kordensucursalcotizacion"));
        dto.setKordensucursal(rs.getString("kordensucursal"));
        dto.setCmarca(rs.getString("cmarca"));
        dto.setSmarcabi(rs.getString("smarcabi"));
        dto.setSsucursal(rs.getString("ssucursal"));
        dto.setCsucursal(rs.getString("csucursal"));
        dto.setSnombresucursal(rs.getString("snombresucursal"));
        dto.setKpaciente(rs.getString("kpaciente"));
        dto.setCmedico(rs.getString("cmedico"));
        dto.setSmedico(rs.getString("smedico"));
        dto.setMsubtotal(rs.getString("msubtotal"));
        dto.setMdescuentopromocion(rs.getString("mdescuentopromocion"));
        dto.setMdescuentoempresa(rs.getString("mdescuentoempresa"));
        dto.setMdescuentomedico(rs.getString("mdescuentomedico"));
        dto.setMfacturaempresa(rs.getString("mfacturaempresa"));
        dto.setMpagopaciente(rs.getString("mpagopaciente"));
        dto.setMiva(rs.getString("miva"));
        dto.setPiva(rs.getString("piva"));
        dto.setMtotal(rs.getString("mtotal"));
        dto.setUserId(rs.getString("user_id"));
        dto.setSname(rs.getString("sname"));
        dto.setCestadoregistro(rs.getString("cestadoregistro"));
        dto.setSestadoregistro(rs.getString("sestadoregistro"));
        dto.setDregistro(rs.getTimestamp("dregistro"));
        dto.setSobservacion(rs.getString("sobservacion"));
        dto.setCconvenio(rs.getString("cconvenio"));
        dto.setUserIdChange(rs.getString("user_id_change"));
        dto.setCsucursaldestino(rs.getString("csucursaldestino"));
        dto.setSmensajesantander(rs.getString("smensajesantander"));

       /* dto.setAkordensucursalcotizacionHist(rs.getString("akordensucursalcotizacionHist"));
        dto.setKordensucursalcotizacionHist(rs.getString("kordensucursalcotizacionHist"));
        dto.setKordensucursalHist(rs.getString("kordensucursalHist"));
        dto.setCmarcaHist(rs.getString("cmarcaHist"));
        dto.setSmarcabiHist(rs.getString("smarcabiHist"));
        dto.setSsucursalHist(rs.getString("ssucursalHist"));
        dto.setSnombresucursalHist(rs.getString("snombresucursalHist"));
        dto.setCsucursalHist(rs.getString("csucursalHist"));
        dto.setKpacienteHist(rs.getString("kpacienteHist"));
        dto.setCmedicoHist(rs.getString("cmedicoHist"));
        dto.setSmedicoHist(rs.getString("smedicoHist"));
        dto.setMsubtotalHist(rs.getString("msubtotalHist"));
        dto.setMdescuentopromocionHist(rs.getString("mdescuentopromocionHist"));
        dto.setMdescuentoempresaHist(rs.getString("mdescuentoempresaHist"));
        dto.setMdescuentomedicoHist(rs.getString("mdescuentomedicoHist"));
        dto.setMfacturaempresaHist(rs.getString("mfacturaempresaHist"));
        dto.setMpagopacienteHist(rs.getString("mpagopacienteHist"));
        dto.setMivaHist(rs.getString("mivaHist"));
        dto.setPivaHist(rs.getString("pivaHist"));
        dto.setMtotalHist(rs.getString("mtotalHist"));
        dto.setUserIdHist(rs.getString("user_idHist"));*/
        dto.setSnameHist(rs.getString("snameHist"));
       /* dto.setCestadoregistroHist(rs.getString("cestadoregistroHist"));
        dto.setSestadoregistroHist(rs.getString("sestadoRegistroHist"));
        dto.setDregistroHist(rs.getTimestamp("dregistroHist"));
        dto.setSobservacionHist(rs.getString("sobservacionHist"));
        dto.setCconvenioHist(rs.getString("cconvenioHist"));
        dto.setUserIdChangeHist(rs.getString("user_id_changeHist"));
        dto.setCsucursaldestinoHist(rs.getString("csucursaldestinoHist"));
        dto.setSmensajesantanderHist(rs.getString("smensajesantanderHist"));
        dto.setDregistrobitacoraHist(rs.getTimestamp("dregistrobitacoraHist"));*/

        dto.setEstatus(rs.getString("estatus"));
        dto.setSpaciente(rs.getString("spaciente"));
        /*dto.setSpacienteHist(rs.getString("spacientehist"));*/

        return dto;
    }
}
