package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_HABILIDAD")
public class Habilidad {

    @Id
    @Column(name = "hab_id")
    private int id;

    @Column(name = "hab_nombre", length = 50)
    private String nombre;
    
    @Column(name = "hab_nivel", length = 50)
    private String nivel; // Ej: Básico, Avanzado

    public Habilidad() {}

    public Habilidad(int id, String nombre, String nivel) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
    }

    // Getters y Setters
    public int getId() { 
    	return id; 
    }
    public void setId(int id) { 
    	this.id = id; 
    }
    public String getNombre() { 
    	return nombre; 
    }
    public void setNombre(String nombre) { 
    	this.nombre = nombre; 
    }
    public String getNivel() { 
    	return nivel; 
    }
    public void setNivel(String nivel) { 
    	this.nivel = nivel; 
    }
    
    @Override
    public String toString() {
        return "Habilidad [id=" + id + ", nombre=" + nombre + ", nivel=" + nivel + "]";
    }
}