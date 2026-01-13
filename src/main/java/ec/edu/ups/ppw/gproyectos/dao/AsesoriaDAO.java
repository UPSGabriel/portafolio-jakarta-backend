package ec.edu.ups.ppw.gproyectos.dao;

import ec.edu.ups.ppw.gproyectos.model.Asesoria;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class AsesoriaDAO {
    @PersistenceContext
    private EntityManager em;

    public void insert(Asesoria a) { em.persist(a); }
    public Asesoria read(int id) { return em.find(Asesoria.class, id); }
    public List<Asesoria> getAll() {
        return em.createQuery("SELECT a FROM Asesoria a", Asesoria.class).getResultList();
    }
}