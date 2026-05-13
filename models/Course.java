package models;

import java.util.List;
import javax.persistence.*;

@Entity
@NamedQueries({

    @NamedQuery(
        name = "Course.findAll",
        query = "SELECT c FROM Course c"
    ),

    @NamedQuery(
        name = "Course.findById",
        query = "SELECT c FROM Course c WHERE c.course_id = :id"
    ),

    @NamedQuery(
        name = "Course.findAllIds",
        query = "SELECT c.course_id FROM Course c"
    )

})
//0597063010
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseId;

    private String courseName;

    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;

    public Course() {
    }

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}