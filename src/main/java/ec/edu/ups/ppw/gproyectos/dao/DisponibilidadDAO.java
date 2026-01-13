package ec.edu.ups.ppw.gproyectos.dao;

import ec.edu.ups.ppw.gproyectos.model.Disponibilidad;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class DisponibilidadDAO {
    @PersistenceContext
    private EntityManager em;

    public void insert(Disponibilidad d) { em.persist(d); }
    public Disponibilidad read(int id) { return em.find(Disponibilidad.class, id); }
    public List<Disponibilidad> getAll() {
        return em.createQuery("SELECT d FROM Disponibilidad d", Disponibilidad.class).getResultList();
    }
}