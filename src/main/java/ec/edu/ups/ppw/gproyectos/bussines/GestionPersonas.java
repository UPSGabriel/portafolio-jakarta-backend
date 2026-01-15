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
    
    // 1. Listar
    public List<Persona> getPersonas(){
        return daoPersona.getAll();
    }
    
    // 2. Buscar por ID (con validación)
    public Persona getPersona(String cedula) throws Exception {
        if (cedula.length() != 10) {
            throw new Exception("La cédula debe tener 10 dígitos exactos.");
        }
        return daoPersona.read(cedula);
    }

    // 3. Crear (Guardar)
    public void createPersona(Persona p) throws Exception {
        if (p.getCedula().length() != 10) {
            throw new Exception("La cédula debe tener 10 dígitos.");
        }
        // Verificamos si ya existe para no duplicar
        Persona existente = daoPersona.read(p.getCedula());
        if (existente != null) {
            throw new Exception("Ya existe una persona con la cédula " + p.getCedula());
        }
        daoPersona.insert(p);
    }

    // 4. ACTUALIZAR (MÉTODO NUEVO)
    public void updatePersona(Persona p) throws Exception {
        // Validamos longitud
        if (p.getCedula().length() != 10) {
            throw new Exception("La cédula debe tener 10 dígitos.");
        }
        
        // Validamos que exista antes de actualizar
        Persona prev = daoPersona.read(p.getCedula());
        if (prev == null) {
            throw new Exception("No existe una persona con la cédula " + p.getCedula());
        }

        // Si existe, actualizamos
        daoPersona.update(p);
    }
}