package edu.uts.clinica.model;
import java.io.Serializable;
public class Medico implements Serializable {
    private String id;
    private String nombre;
    private Especialidad especialidad;
    public boolean esEspecialista(){ return especialidad == Especialidad.ESPECIALISTA; }
    public String getEtiqueta(){ return nombre + " — " + especialidad; }
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public Especialidad getEspecialidad(){ return especialidad; }
    public void setEspecialidad(Especialidad especialidad){ this.especialidad = especialidad; }
}