package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TBL_DISPONIBILIDAD")
public class Disponibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dis_id")
    private int id;

    @Column(name = "dis_dia")
    private String dia;

    @Column(name = "dis_hora_inicio")
    private String horaInicio; 

    @Column(name = "dis_hora_fin")
    private String horaFin;
    
    // ASOCIACIÓN MUCHOS A UNO (El horario pertenece a una Persona)
    @ManyToOne
    @JoinColumn(name = "per_cedula_fk")
    private Persona persona;

    public Disponibilidad() {}

    public Disponibilidad(String dia, String horaInicio, String horaFin, Persona persona) {
        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.persona = persona;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDia() {
		return dia;
	}

	public void setDia(String dia) {
		this.dia = dia;
	}

	public String getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}

	public String getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

    
    
}