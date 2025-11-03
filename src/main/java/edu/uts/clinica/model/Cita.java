package edu.uts.clinica.model;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
public class Cita implements Serializable {
    private Long id;
    private String cedulaPaciente;
    private String idMedico;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
    public String resumen(){ return idMedico + " @ " + fecha + " " + hora; }
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getCedulaPaciente(){ return cedulaPaciente; }
    public void setCedulaPaciente(String cedulaPaciente){ this.cedulaPaciente = cedulaPaciente; }
    public String getIdMedico(){ return idMedico; }
    public void setIdMedico(String idMedico){ this.idMedico = idMedico; }
    public java.time.LocalDate getFecha(){ return fecha; }
    public void setFecha(java.time.LocalDate fecha){ this.fecha = fecha; }
    public java.time.LocalTime getHora(){ return hora; }
    public void setHora(java.time.LocalTime hora){ this.hora = hora; }
    public String getEstado(){ return estado; }
    public void setEstado(String estado){ this.estado = estado; }
}