package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TBL_PERSONA")
public class Persona {

    @Id
    @Column(name = "per_cedula", length = 10)
    private String cedula;

    @Column(name = "per_nombre", length = 60)
    private String nombre;

    @Column(name = "per_direccion")
    private String direccion;

    // === ASOCIACIÓN 1: PROYECTOS ===
    // Un usuario tiene muchos proyectos.
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "persona")
    private List<Proyecto> proyectos;

    // === ASOCIACIÓN 2: DISPONIBILIDAD (Horarios) ===
    // Un usuario tiene muchos horarios definidos.
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "persona")
    private List<Disponibilidad> disponibilidades;

    // === ASOCIACIÓN 3: ASESORÍAS (Citas) ===
    // Un usuario (programador) atiende muchas asesorías.
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "persona")
    private List<Asesoria> asesorias;

    // Constructor vacío
    public Persona() {}

    // Getters y Setters Básicos
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    // Getters y Setters de las Listas
    public List<Proyecto> getProyectos() { return proyectos; }
    public void setProyectos(List<Proyecto> proyectos) { this.proyectos = proyectos; }

    public List<Disponibilidad> getDisponibilidades() { return disponibilidades; }
    public void setDisponibilidades(List<Disponibilidad> disponibilidades) { this.disponibilidades = disponibilidades; }

    public List<Asesoria> getAsesorias() { return asesorias; }
    public void setAsesorias(List<Asesoria> asesorias) { this.asesorias = asesorias; }

    // === MÉTODOS UTILITARIOS (Helpers) ===
    // Estos son clave para agregar datos fácilmente en el Demo sin crear listas manuales
    
    public void addProyecto(Proyecto p) {
        if (this.proyectos == null) {
            this.proyectos = new ArrayList<>();
        }
        this.proyectos.add(p);
        p.setPersona(this); // Vincula el proyecto a esta persona
    }

    public void addDisponibilidad(Disponibilidad d) {
        if (this.disponibilidades == null) {
            this.disponibilidades = new ArrayList<>();
        }
        this.disponibilidades.add(d);
        d.setPersona(this); // Vincula el horario a esta persona
    }

    public void addAsesoria(Asesoria a) {
        if (this.asesorias == null) {
            this.asesorias = new ArrayList<>();
        }
        this.asesorias.add(a);
        a.setPersona(this); // Vincula la cita a esta persona
    }

    @Override
    public String toString() {
        return "Persona [cedula=" + cedula + ", nombre=" + nombre + "]";
    }
}