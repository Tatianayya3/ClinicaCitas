package edu.uts.clinica.service;
import edu.uts.clinica.dao.*; import edu.uts.clinica.model.*; import jakarta.annotation.Resource; import jakarta.enterprise.context.ApplicationScoped; import jakarta.inject.Inject; import jakarta.transaction.UserTransaction; import javax.sql.DataSource; import java.sql.Connection; import java.time.*;
@ApplicationScoped
public class CitaService {
    @Inject private CitaDAO citaDAO; @Inject private MedicoDAO medicoDAO;
    @Resource private UserTransaction utx; @Resource(lookup="jdbc/ClinicaDS") private DataSource ds;
    public double reservarCita(String cedula, String idMedico, LocalDate fecha, LocalTime hora) throws Exception {
        Medico m = medicoDAO.obtenerPorId(idMedico);
        if(m == null) throw new IllegalArgumentException("Médico no existe: " + idMedico);
        if(!citaDAO.verificarDisponibilidad(idMedico, fecha, hora)) throw new IllegalStateException("Horario no disponible");
        try{
            utx.begin();
            try(Connection con = ds.getConnection()){
                con.setAutoCommit(false);
                Cita c = new Cita();
                c.setCedulaPaciente(cedula); c.setIdMedico(idMedico); c.setFecha(fecha); c.setHora(hora); c.setEstado("RESERVADA");
                citaDAO.guardar(c, con);
                con.commit();
            }
            utx.commit();
            return calcularPrecio(m.getEspecialidad());
        }catch(Exception e){ try{ utx.rollback(); }catch(Exception ignore){} throw e; }
    }
    public double calcularPrecio(Especialidad esp){ return esp == Especialidad.GENERAL ? 50000.0 : 80000.0; }
}