package ec.edu.ups.ppw.gproyectos.services;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes; 
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;     
import jakarta.ws.rs.PUT;      // <--- IMPORT NUEVO PARA ACTUALIZAR
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context; // <--- IMPORT NUEVO DEL PROFE
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo; // <--- IMPORT NUEVO DEL PROFE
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

    // --- GET: LISTAR TODOS ---
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Persona> getListaPersonas() {
        List<Persona> lista = gp.getPersonas();
        for(Persona p : lista) romperBucle(p);
        return lista;
    }

    // --- GET: BUSCAR POR CÉDULA ---
    @GET
    @Path("{cedula}") 
    @Produces(MediaType.APPLICATION_JSON)
    public Response leer(@PathParam("cedula") String cedula) {
        try {
            Persona p = gp.getPersona(cedula);
            if(p == null) {
                ErrorMessage error = new ErrorMessage(404, "No Encontrado", "Cédula no existe");
                return Response.status(Response.Status.NOT_FOUND).entity(error).build();
            }
            romperBucle(p); 
            return Response.ok(p).build();
        } catch (Exception e) {
            ErrorMessage error = new ErrorMessage(500, "Error Validación", e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
        }
    }

    // --- POST: GUARDAR (CREAR) ---
    @POST
    @Produces(MediaType.APPLICATION_JSON) 
    @Consumes(MediaType.APPLICATION_JSON) 
    public Response crear(Persona persona) {
        try {
            gp.createPersona(persona);
            return Response.ok(persona).build();
        } catch (Exception e) {
            ErrorMessage error = new ErrorMessage(99, e.getMessage(), "Error al guardar");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(error).build();
        }
    }

    // --- PUT: ACTUALIZAR (LO NUEVO DEL PROFE) ---
    @PUT
    @Path("{id}") 
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updatePersona(@PathParam("id") String id, Persona persona, @Context UriInfo uriInfo) {
        try {
            // Aseguramos que la cédula del objeto coincida con la URL
            persona.setCedula(id);
            
            // Llamamos al negocio para actualizar
            gp.updatePersona(persona);
            
            // Limpiamos el objeto de retorno por si acaso
            romperBucle(persona);
            
            return Response.ok(persona).build();
            
        } catch (Exception e) {
            // Si no existe o hay error, devolvemos 404 o 500
            ErrorMessage error = new ErrorMessage(99, e.getMessage(), "Error al actualizar");
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(error).build();
        }
    }

    // --- MÉTODO AUXILIAR (ROMPE BUCLES INFINITOS) ---
    private void romperBucle(Persona p) {
        if(p.getProyectos() != null) for(Proyecto pro : p.getProyectos()) pro.setPersona(null);
        if(p.getAsesorias() != null) for(Asesoria ase : p.getAsesorias()) ase.setPersona(null);
        if(p.getDisponibilidades() != null) for(Disponibilidad dis : p.getDisponibilidades()) dis.setPersona(null);
    }
}