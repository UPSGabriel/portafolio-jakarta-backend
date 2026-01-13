package ec.edu.ups.ppw.gproyectos.bussines;

import ec.edu.ups.ppw.gproyectos.dao.PersonaDAO;
import ec.edu.ups.ppw.gproyectos.model.Persona;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;

@Stateless 
public class GestionPersonas {
	
	@Inject
	private PersonaDAO daoPersona;
	
	public List<Persona> getPersonas(){
		
		return daoPersona.getAll();
	}
	
}
