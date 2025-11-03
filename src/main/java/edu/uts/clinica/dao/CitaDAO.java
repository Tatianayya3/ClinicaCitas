package edu.uts.clinica.dao;
import edu.uts.clinica.model.*; import jakarta.annotation.Resource; import jakarta.enterprise.context.ApplicationScoped; import javax.sql.DataSource; import java.sql.*; import java.time.*;
@ApplicationScoped
public class CitaDAO {
    @Resource(lookup="jdbc/ClinicaDS") private DataSource ds;
    public boolean verificarDisponibilidad(String idMedico, LocalDate fecha, LocalTime hora){
        String sql = "SELECT COUNT(*) FROM citas WHERE id_medico=? AND fecha=? AND hora=?";
        try(Connection con = ds.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, idMedico);
            ps.setDate(2, Date.valueOf(fecha));
            ps.setTime(3, Time.valueOf(hora));
            try(ResultSet rs = ps.executeQuery()){
                rs.next(); return rs.getInt(1) == 0;
            }
        }catch(SQLException e){ throw new RuntimeException("Error verificando disponibilidad", e); }
    }
    public void guardar(Cita c, Connection con) throws SQLException {
        String sql = "INSERT INTO citas (cedula_paciente, id_medico, fecha, hora, estado) VALUES (?,?,?,?,?)";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, c.getCedulaPaciente());
            ps.setString(2, c.getIdMedico());
            ps.setDate(3, Date.valueOf(c.getFecha()));
            ps.setTime(4, Time.valueOf(c.getHora()));
            ps.setString(5, c.getEstado());
            ps.executeUpdate();
        }
    }
}