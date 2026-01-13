package ec.edu.ups.ppw.gproyectos.bussines;

import ec.edu.ups.ppw.gproyectos.dao.CategoriaDAO;
import ec.edu.ups.ppw.gproyectos.dao.HabilidadDAO;
import ec.edu.ups.ppw.gproyectos.dao.PersonaDAO;
import ec.edu.ups.ppw.gproyectos.model.Asesoria;
import ec.edu.ups.ppw.gproyectos.model.Categoria;
import ec.edu.ups.ppw.gproyectos.model.Disponibilidad;
import ec.edu.ups.ppw.gproyectos.model.Habilidad;
import ec.edu.ups.ppw.gproyectos.model.Persona;
import ec.edu.ups.ppw.gproyectos.model.Proyecto;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;

@Singleton
@Startup
public class Demo {

    @Inject
    private PersonaDAO daoPersona;
    
    @Inject
    private CategoriaDAO daoCategoria;
    
    @Inject
    private HabilidadDAO daoHabilidad;

    @PostConstruct
    public void init() {
        System.out.println(">>> DEMO INICIANDO: Cargando todo el ecosistema del Portafolio...");

       
        // 1. CARGA DE DATOS MAESTROS (Categorías y Skills)
        
        crearCategoriaSiNoExiste(1, "Académico");
        crearCategoriaSiNoExiste(2, "Laboral");
        crearCategoriaSiNoExiste(3, "Personal");

        crearHabilidadSiNoExiste(1, "Java Jakarta EE", "Avanzado");
        crearHabilidadSiNoExiste(2, "Angular 17", "Intermedio");
        crearHabilidadSiNoExiste(3, "SQL / JPA", "Avanzado");

        
        // 2. CREANDO USUARIO 1: DANIEL PACHECO
        
        String cedulaDaniel = "0104567890";
        
        if (daoPersona.read(cedulaDaniel) == null) {
            System.out.println("   -> Creando Usuario Daniel...");
            Persona p = new Persona();
            p.setCedula(cedulaDaniel);
            p.setNombre("Daniel Pacheco");
            p.setDireccion("Gualaceo");
            
            p.addProyecto(new Proyecto(100, "Sistema Portafolio Web", p));
            p.addProyecto(new Proyecto(101, "App Móvil Dúo Trend", p));
            
            p.addDisponibilidad(new Disponibilidad("Lunes", "08:00", "12:00", p));
            p.addDisponibilidad(new Disponibilidad("Miércoles", "14:00", "16:00", p));
            
            p.addAsesoria(new Asesoria("Cliente Juan Perez", "Pendiente", p));
            p.addAsesoria(new Asesoria("Empresa XYZ", "Aprobada", p));
            
            daoPersona.insert(p);
            System.out.println("   -> ¡Usuario Daniel guardado con éxito!");
        }

        
        // 3. CREANDO USUARIO 2: GABRIEL CORDOVA (mine)
       
        String cedulaGabriel = "0107869687"; 

        if (daoPersona.read(cedulaGabriel) == null) {
            System.out.println("   -> Creando Usuario Gabriel...");

            Persona gabriel = new Persona();
            gabriel.setCedula(cedulaGabriel);
            gabriel.setNombre("Gabriel Cordova");
            gabriel.setDireccion("Cuenca - Centro");

            // A. Sus Proyectos
            gabriel.addProyecto(new Proyecto(200, "E-commerce Dúo Trend", gabriel));
            gabriel.addProyecto(new Proyecto(201, "Sistema de Facturación", gabriel));

            // B. Su Disponibilidad
            gabriel.addDisponibilidad(new Disponibilidad("Viernes", "15:00", "19:00", gabriel));

            // C. Sus Citas
            gabriel.addAsesoria(new Asesoria("Cliente Maria Lopez", "Aprobada", gabriel));

            // GUARDAR TODO
            daoPersona.insert(gabriel);
            System.out.println("   -> ¡Usuario Gabriel insertado correctamente!");
        }

        // =========================================
        // 4. REPORTES EN CONSOLA
        // =========================================
        System.out.println("\n=== REPORTE FINAL DE DATOS ===");
        
        imprimirReporte(cedulaDaniel);
        System.out.println("-------------------------------------------------");
        imprimirReporte(cedulaGabriel); // <--- Ahora imprimimos también a Gabriel
        
        System.out.println(">>> DEMO FINALIZADO CORRECTAMENTE\n");
    }

    // Método auxiliar para imprimir los datos de cualquier usuario
    private void imprimirReporte(String cedula) {
        Persona p = daoPersona.read(cedula);
        if (p != null) {
            System.out.println("USUARIO: " + p.getNombre() + " (" + p.getCedula() + ")");
            
            System.out.println("  [+] Proyectos:");
            for (Proyecto pro : p.getProyectos()) {
                System.out.println("      - " + pro.getNombre());
            }

            System.out.println("  [+] Disponibilidad:");
            for (Disponibilidad dis : p.getDisponibilidades()) {
                System.out.println("      - " + dis.getDia() + ": " + dis.getHoraInicio() + " - " + dis.getHoraFin());
            }
            
            System.out.println("  [+] Asesorías:");
            for (Asesoria ase : p.getAsesorias()) {
                System.out.println("      - " + ase.getNombreCliente() + " [" + ase.getEstado() + "]");
            }
        }
    }

    // Métodos auxiliares de carga
    private void crearCategoriaSiNoExiste(int id, String nombre) {
        if (daoCategoria.read(id) == null) {
            daoCategoria.insert(new Categoria(id, nombre));
        }
    }

    private void crearHabilidadSiNoExiste(int id, String nombre, String nivel) {
        if (daoHabilidad.read(id) == null) {
            daoHabilidad.insert(new Habilidad(id, nombre, nivel));
        }
    }
}