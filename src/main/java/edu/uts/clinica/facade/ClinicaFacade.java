package edu.uts.clinica.facade;
import edu.uts.clinica.service.CitaService; import jakarta.enterprise.context.ApplicationScoped; import jakarta.inject.Inject; import java.time.*;
@ApplicationScoped
public class ClinicaFacade {
    @Inject private CitaService citaService; @Inject private NotificacionService notificacionService;
    public double reservarYNotificar(String ced, String idM, LocalDate f, LocalTime h, String email) throws Exception {
        double total = citaService.reservarCita(ced, idM, f, h);
        notificacionService.enviarConfirmacion(email, f, h, total);
        return total;
    }
}