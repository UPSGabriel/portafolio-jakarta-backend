package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "TBL_ASESORIA")
public class Asesoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ase_id")
    private int id;

    @Column(name = "ase_cliente")
    private String nombreCliente;

    @Column(name = "ase_estado")
    private String estado; // Pendiente, Aprobada

    // ASOCIACIÓN MUCHOS A UNO (La cita es con una Persona)
    @ManyToOne
    @JoinColumn(name = "per_cedula_fk")
    private Persona persona;

    public Asesoria() {}

    public Asesoria(String nombreCliente, String estado, Persona persona) {
        this.nombreCliente = nombreCliente;
        this.estado = estado;
        this.persona = persona;
    }
    
    //getters y setters 

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

   
    
}