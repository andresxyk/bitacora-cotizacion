package mx.com.gda.bitacora.cotizacion.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import mx.com.gda.bitacora.cotizacion.dto.BitacoraExamenDTO;

public class BitacoraExamenRowMapper implements RowMapper<BitacoraExamenDTO> {
    @Override
    public BitacoraExamenDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        BitacoraExamenDTO dto = new BitacoraExamenDTO();

        // Actual
        dto.setKordenexamensucursalcotizacion(rs.getString("kordenexamensucursalcotizacion"));
        dto.setKordensucursalcotizacion(rs.getString("kordensucursalcotizacion"));
        dto.setCexamen(rs.getString("cexamen"));
        dto.setSexamen(rs.getString("sexamen"));
        dto.setMsubtotal(rs.getString("msubtotal"));
        dto.setMdescuentopromocion(rs.getString("mdescuentopromocion"));
        dto.setMdescuentoempresa(rs.getString("mdescuentoempresa"));
        dto.setMdescuentomedico(rs.getString("mdescuentomedico"));
        dto.setMfacturaempresa(rs.getString("mfacturaempresa"));
        dto.setMpagopaciente(rs.getString("mpagopaciente"));
        dto.setMiva(rs.getString("miva"));
        dto.setMtotal(rs.getString("mtotal"));
        dto.setUserId(rs.getString("user_id"));
        dto.setFirstName(rs.getString("first_name"));
        dto.setLastName(rs.getString("last_name"));
        dto.setCestadoregistro(rs.getString("cestadoregistro"));
        dto.setDregistro(rs.getTimestamp("dregistro"));
        dto.setCconvenio(rs.getString("cconvenio"));
        dto.setSmotivocancelacion(rs.getString("smotivocancelacion"));
        dto.setCperfil(rs.getString("cperfil"));
        dto.setUvolumenexamen(rs.getString("uvolumenexamen"));

        // Histórico
        dto.setAkordenexamensucursalcotizacionHist(rs.getString("akordenexamensucursalcotizacionhist"));
        dto.setKordenexamensucursalcotizacionHist(rs.getString("kordenexamensucursalcotizacionhist"));
        dto.setKordensucursalcotizacionHist(rs.getString("kordensucursalcotizacionhist"));
        dto.setCexamenHist(rs.getString("cexamenhist"));
        dto.setSexamenHist(rs.getString("sexamenhist"));
        dto.setMsubtotalHist(rs.getString("msubtotalhist"));
        dto.setMdescuentopromocionHist(rs.getString("mdescuentopromocionhist"));
        dto.setMdescuentoempresaHist(rs.getString("mdescuentoempresahist"));
        dto.setMdescuentomedicoHist(rs.getString("mdescuentomedicohist"));
        dto.setMfacturaempresaHist(rs.getString("mfacturaempresahist"));
        dto.setMpagopacienteHist(rs.getString("mpagopacientehist"));
        dto.setMivaHist(rs.getString("mivahist"));
        dto.setMtotalHist(rs.getString("mtotalhist"));
        dto.setUserIdHist(rs.getString("user_idhist"));
        dto.setFirstNameHist(rs.getString("first_namehist"));
        dto.setLastNameHist(rs.getString("last_namehist"));
        dto.setCestadoregistroHist(rs.getString("cestadoregistrohist"));
        dto.setDregistroHist(rs.getTimestamp("dregistrohist"));
        dto.setCconvenioHist(rs.getString("cconveniohist"));
        dto.setSmotivocancelacionHist(rs.getString("smotivocancelacionhist"));
        dto.setCperfilHist(rs.getString("cperfilhist"));
        dto.setUvolumenexamenHist(rs.getString("uvolumenexamenhist"));
        dto.setDregistrobitacoraHist(rs.getTimestamp("dregistrobitacorahist"));

        // Paciente
        dto.setSnombre(rs.getString("snombre"));
        dto.setSapellidopaterno(rs.getString("sapellidopaterno"));
        dto.setSapellidomaterno(rs.getString("sapellidomaterno"));

        // Marca y estatus
        dto.setCmarca(rs.getString("cmarca"));
        dto.setCmarcaHist(rs.getString("cmarcahist"));
        dto.setSmarcabi(rs.getString("smarcabi"));
        dto.setSmarcabiHist(rs.getString("smarcabihist"));
        dto.setSestadoregistro(rs.getString("sestadoregistro"));
        dto.setSestadoregistroHist(rs.getString("sestadoregistrohist"));
        dto.setEstatus(rs.getString("estatus"));

        return dto;
    }
}
