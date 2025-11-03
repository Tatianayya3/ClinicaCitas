package edu.uts.clinica.dao;
import edu.uts.clinica.model.*; import jakarta.annotation.Resource; import jakarta.enterprise.context.ApplicationScoped; import javax.sql.DataSource; import java.sql.*; import java.util.*;
@ApplicationScoped
public class MedicoDAO {
    @Resource(lookup="jdbc/ClinicaDS") private DataSource ds;
    public Medico obtenerPorId(String id){
        String sql = "SELECT id, nombre, especialidad FROM medicos WHERE id=?";
        try(Connection con = ds.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    Medico m = new Medico();
                    m.setId(rs.getString("id"));
                    m.setNombre(rs.getString("nombre"));
                    m.setEspecialidad(Especialidad.valueOf(rs.getString("especialidad")));
                    return m;
                }
                return null;
            }
        }catch(SQLException e){ throw new RuntimeException("Error consultando medico", e); }
    }
    public List<Medico> listarTodos(){
        String sql = "SELECT id, nombre, especialidad FROM medicos ORDER BY nombre";
        List<Medico> list = new ArrayList<>();
        try(Connection con = ds.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Medico m = new Medico();
                m.setId(rs.getString("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecialidad(Especialidad.valueOf(rs.getString("especialidad")));
                list.add(m);
            }
        }catch(SQLException e){ throw new RuntimeException("Error listando medicos", e); }
        return list;
    }
}