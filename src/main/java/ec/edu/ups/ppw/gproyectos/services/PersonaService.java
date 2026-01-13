package ec.edu.ups.ppw.gproyectos.services;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

import ec.edu.ups.ppw.gproyectos.bussines.GestionPersonas;
import ec.edu.ups.ppw.gproyectos.model.Persona;
import ec.edu.ups.ppw.gproyectos.model.Proyecto;
import ec.edu.ups.ppw.gproyectos.model.Asesoria;
import ec.edu.ups.ppw.gproyectos.model.Disponibilidad;

@Path("persona")
public class PersonaService {

    @Inject
    private GestionPersonas gp;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Persona> getListaPersonas() {
        
        // 1. Traemos la lista de la Base de Datos
        List<Persona> lista = gp.getPersonas();
        
        // 2. ROMPEMOS EL BUCLE INFINITO MANUALMENTE
        // Recorremos cada persona para "desconectar" sus hijos momentáneamente
        for(Persona p : lista) {
            
            // A. Romper lazo en Proyectos
            if(p.getProyectos() != null) {
                for(Proyecto pro : p.getProyectos()) {
                    pro.setPersona(null); // Esto evita que el proyecto vuelva a llamar a la persona
                }
            }

            // B. Romper lazo en Asesorías (Donde te dio el error)
            if(p.getAsesorias() != null) {
                for(Asesoria ase : p.getAsesorias()) {
                    ase.setPersona(null);
                }
            }

            // C. Romper lazo en Disponibilidad
            if(p.getDisponibilidades() != null) {
                for(Disponibilidad dis : p.getDisponibilidades()) {
                    dis.setPersona(null);
                }
            }
        }
        
        // 3. Entregamos la lista "limpia"
        return lista;
    }
}