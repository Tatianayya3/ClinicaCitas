package edu.uts.clinica.controller;

import edu.uts.clinica.dao.MedicoDAO;
import edu.uts.clinica.model.Medico;
import edu.uts.clinica.service.CitaService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Named
@RequestScoped
public class CitaController implements Serializable {

    @Inject
    private CitaService citaService;

    @Inject
    private MedicoDAO medicoDAO;

    private String cedula;
    private String idMedico;
    private String fecha;
    private String hora;
    private String mensaje;

    // 🔹 Lista de médicos para el <select>
    public List<Medico> getMedicos() {
        return medicoDAO.listarTodos();
    }

    // 🔹 Acción del botón "Confirmar reserva"
    public String procesarReserva() {
        try {
            double total = citaService.reservarCita(
                cedula,
                idMedico,
                LocalDate.parse(fecha),
                LocalTime.parse(hora)
            );

            mensaje = "Cita reservada correctamente.";
            // Envía mensaje y total como parámetros para confirmacion.xhtml
            return "confirmacion.xhtml?faces-redirect=true&msg=" 
                    + URLEncoder.encode(mensaje, StandardCharsets.UTF_8)
                    + "&total=" + (int) total;

        } catch (Exception e) {
            mensaje = "Error: " + e.getMessage();
            return null; // vuelve al mismo formulario mostrando el error
        }
    }

    // 🔹 Fecha mínima del calendario (hoy)
    public String getHoy() {
        return LocalDate.now().toString();
    }

    // 🔹 Getters y Setters
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getIdMedico() { return idMedico; }
    public void setIdMedico(String idMedico) { this.idMedico = idMedico; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
