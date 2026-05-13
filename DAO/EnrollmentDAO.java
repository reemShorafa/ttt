package DAO;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import models.Enrollment;

public class EnrollmentDAO {

    public List<Enrollment> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
         
            return em.createQuery("SELECT e FROM Enrollment e", Enrollment.class).getResultList();
        } finally {
            em.close();
        }
    }

    public boolean insertOne(Enrollment e) {
       
        if (isDuplicate(e.getStudent().getStudentId(), e.getCourse().getCourseId())) {
            return false;
        }

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(e);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            ex.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    public boolean updateOne(Enrollment e) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(e);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            return false;
        } finally {
            em.close();
        }
    }

    public boolean deleteOne(Enrollment e) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
           
            Enrollment toDelete = em.find(Enrollment.class, e.getEnrollmentId());
            if (toDelete != null) {
                em.remove(toDelete);
            }
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            return false;
        } finally {
            em.close();
        }
    }

    public boolean isDuplicate(int sId, int cId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            
            Long count = em.createQuery(
                "SELECT COUNT(e) FROM Enrollment e WHERE e.student.studentId = :sId AND e.course.courseId = :cId", Long.class)
                .setParameter("sId", sId)
                .setParameter("cId", cId)
                .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }
}