package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_CATEGORIA")
public class Categoria {

    @Id
    @Column(name = "cat_id")
    private int id;

    @Column(name = "cat_nombre", length = 50)
    private String nombre;

    // Constructor vacío (Obligatorio para JPA)
    public Categoria() {}

    // Constructor con datos
    public Categoria(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        
        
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
    
    @Override
    public String toString() {
        return "Categoria [id=" + id + ", nombre=" + nombre + "]";
    }
}