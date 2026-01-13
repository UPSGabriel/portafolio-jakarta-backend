package ec.edu.ups.ppw.gproyectos.dao;

import ec.edu.ups.ppw.gproyectos.model.Categoria;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

@Stateless
public class CategoriaDAO {

    @PersistenceContext
    private EntityManager em;

    public void insert(Categoria categoria) {
        em.persist(categoria);
    }

    public void update(Categoria categoria) {
        em.merge(categoria);
    }

    public Categoria read(int id) {
        return em.find(Categoria.class, id);
    }

    public void delete(int id) {
        Categoria c = em.find(Categoria.class, id);
        if (c != null) {
            em.remove(c);
        }
    }

    // LISTAR LOS DATOS (Lo que pidió el profe)
    public List<Categoria> getAll() {
        String jpql = "SELECT c FROM Categoria c";
        Query q = em.createQuery(jpql, Categoria.class);
        return q.getResultList();
    }
}