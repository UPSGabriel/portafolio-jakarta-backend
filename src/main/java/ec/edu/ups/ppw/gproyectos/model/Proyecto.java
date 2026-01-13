package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;



@Entity
@Table(name = "TBL_PROYECTO")
public class Proyecto {

    @Id
    @Column(name = "pro_id")
    private int id;

    @Column(name = "pro_nombre")
    private String nombre;

    // RELACIÓN MUCHOS A UNO
    @ManyToOne
    @JoinColumn(name = "per_cedula_fk")
    private Persona persona;

    // Constructores
    public Proyecto() {}

    public Proyecto(int id, String nombre, Persona persona) {
        this.id = id;
        this.nombre = nombre;
        this.persona = persona;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public Persona getPersona() { return persona; }
    public void setPersona(Persona persona) { this.persona = persona; }

    @Override
    public String toString() {
        return "Proyecto [id=" + id + ", nombre=" + nombre + "]";
    }
}