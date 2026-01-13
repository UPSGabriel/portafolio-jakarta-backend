package ec.edu.ups.ppw.gproyectos.dao;

import ec.edu.ups.ppw.gproyectos.model.Habilidad;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

@Stateless
public class HabilidadDAO {

    @PersistenceContext
    private EntityManager em;

    public void insert(Habilidad habilidad) {
        em.persist(habilidad);
    }

    public void update(Habilidad habilidad) {
        em.merge(habilidad);
    }

    public Habilidad read(int id) {
        return em.find(Habilidad.class, id);
    }

    public void delete(int id) {
        Habilidad h = em.find(Habilidad.class, id);
        if (h != null) {
            em.remove(h);
        }
    }

    public List<Habilidad> getAll() {
        String jpql = "SELECT h FROM Habilidad h";
        Query q = em.createQuery(jpql, Habilidad.class);
        return q.getResultList();
    }
}