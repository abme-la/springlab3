package hu.bme.aut.jpa.jpa_lab.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public abstract class AbstractDao<T> {
    @PersistenceContext
    protected EntityManager em;

    protected abstract Class<T> getManagedClass();

    @Transactional
    public T create(T t) {
        em.persist(t);
        return t;
    }

    @Transactional
    public T update(T t) { return em.merge(t);}

    @Transactional
    public T findById(Long id) { return em.find(getManagedClass(), id);}

    @Transactional
    public void deleteById(Long id) {
        em.remove(findById(id));
    }

    public List<T> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(getManagedClass());
        Root<T> root = cq.from(getManagedClass());
        cq.select(root);
        return em.createQuery(cq).getResultList();
    }
}
