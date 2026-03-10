package hu.bme.aut.jpa.jpa_lab.dao;

import hu.bme.aut.jpa.jpa_lab.model.Company;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CompanyDao {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Company create(Company Company) {
        em.persist(Company);
        return  Company;
    }

    @Transactional
    public Company update(Company Company) {
        return em.merge(Company);
    }

    public Company findById(Long id) {
        return em.find(Company.class, id);
    }

    @Transactional
    public void deleteById(Long id) {
        em.remove(findById(id));
        //em.createQuery("DELETE FROM Company e WHERE e.id = :id").setParameter("id", id).executeUpdate();
        //em.createNamedQuery("Company.deleteById").setParameter("id",id).executeUpdate();
    }

    public List<Company> findAll() {
        return em.createQuery("SELECT c FROM Company c", Company.class).getResultList();
        //CriteriaBuilder cb = em.getCriteriaBuilder();
        //CriteriaBuilder<Company> cq = cb.createQuery(Company.class);
    }

    public List<Company> findAllWithEmployees() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Company> cq = cb.createQuery(Company.class);
        Root<Company> root = cq.from(Company.class);
        cq.select(root);
        root.fetch("employees", JoinType.LEFT);
        return em.createQuery(cq).getResultList();
    }
}
