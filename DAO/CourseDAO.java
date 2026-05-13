package DAO;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Course;

public class CourseDAO {

    public List<Course> getAllCourses() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Course c", Course.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Integer> getAllCoursesids() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c.courseId FROM Course c", Integer.class).getResultList();
        } finally {
            em.close();
        }
    }
}