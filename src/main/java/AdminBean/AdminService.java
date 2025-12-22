/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package AdminBean;

import entity.Admin;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 *
 * @author DELL
 */
@Stateless
public class AdminService implements AdminServiceLocal {

    @PersistenceContext(unitName = "myMovie")
    private EntityManager em;

    // CREATE
    @Override
    public void addadmin(Admin admin) {
        em.persist(admin);
    }

    // READ
    @Override
    public Admin findByEmail(String email) {
        try {
            TypedQuery<Admin> q = em.createQuery("SELECT a FROM Admin a WHERE a.email = :email", Admin.class);
            q.setParameter("email", email);
            return q.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public List<Admin> findAll() {
        TypedQuery<Admin> q = em.createQuery("SELECT a FROM Admin a", Admin.class);
        return q.getResultList();
    }

    @Override
    public Admin findById(Long id) {
        return em.find(Admin.class, id);
    }

    // DELETE
    @Override
    public void deleteAdmin(Admin admin) {
        Admin managed = em.find(Admin.class, admin.getAdminId());
        if (managed != null) {
            em.remove(managed);
            em.flush();  
        }
    }

    @Override
    public Admin updateAdmin(Admin admin) {
        return em.merge(admin); // Return merged entity to ensure freshness
    }
}
