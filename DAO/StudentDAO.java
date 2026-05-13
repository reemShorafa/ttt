package DAO;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Student;

public class StudentDAO {

    public List<Student> getAllStudents() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
          
            return em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Integer> getAllStudentsids() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
          
            return em.createQuery("SELECT s.studentId FROM Student s", Integer.class).getResultList();
        } finally {
            em.close();
        }
    }
}