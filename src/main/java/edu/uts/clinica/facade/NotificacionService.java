package edu.uts.clinica.facade;
import jakarta.enterprise.context.ApplicationScoped; import java.time.*;
@ApplicationScoped
public class NotificacionService {
    public void enviarConfirmacion(String email, LocalDate fecha, LocalTime hora, double total){
        System.out.printf("[MockEmail] A %s: Cita %s %s. Total: %.0f%n", email, fecha, hora, total);
    }
}